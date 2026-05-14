package com.example.slideshow;

import javafx.beans.property.*;
import java.io.File;

public class ImageModel {
    private ImageIterator iterator;
    private final ObjectProperty<ImageFile> currentImage = new SimpleObjectProperty<>();
    private final StringProperty positionInfo = new SimpleStringProperty("0 из 0");
    private final StringProperty fileInfo = new SimpleStringProperty("");
    private String currentFilter = "Все";
    private File photosDir;

    public ImageModel() {
        photosDir = new File("photos");
        if (!photosDir.exists()) photosDir.mkdir();
        iterator = new ImageIterator(photosDir);
        updateCurrentImage();
    }

    public void next() { if (iterator.hasNext()) { iterator.next(); updateCurrentImage(); } }
    public void previous() { if (iterator.hasNext()) { iterator.previous(); updateCurrentImage(); } }
    public void first() { iterator.first(); updateCurrentImage(); }
    public void last() { iterator.last(); updateCurrentImage(); }
    public void setFilter(String filter) {
        currentFilter = filter;
        iterator.setFilter(filter);
        updateCurrentImage();
    }

    private void updateCurrentImage() {
        ImageFile img = iterator.getCurrentImage();
        currentImage.set(img);
        positionInfo.set(iterator.getCurrentIndex() + " из " + iterator.getTotalCount());
        if (img != null) {
            fileInfo.set(img.getMetadataString());
        } else {
            fileInfo.set("Нет изображений в папке photos");
        }
    }

    public ObjectProperty<ImageFile> currentImageProperty() { return currentImage; }
    public StringProperty positionInfoProperty() { return positionInfo; }
    public StringProperty fileInfoProperty() { return fileInfo; }
}
