package com.example.slideshow;

import javafx.scene.image.Image;
import java.io.File;

public class ImageFile {
    private final File file;
    private final String name;
    private Image cachedImage;

    public ImageFile(File file) {
        this.file = file;
        this.name = file.getName();
    }

    public String getName() { return name; }

    public Image getImage() {
        if (cachedImage == null) {
            cachedImage = new Image(file.toURI().toString(), 600, 500, true, true);
        }
        return cachedImage;
    }

    public String getMetadataString() {
        return "Имя: " + name + "\nРазмер: " + file.length() / 1024 + " KB";
    }

    public File getFile() { return file; }
}
