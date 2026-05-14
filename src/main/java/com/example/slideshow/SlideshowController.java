package com.example.slideshow;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class SlideshowController {
    @FXML private ImageView imageView;
    @FXML private Label positionLabel;
    @FXML private Label infoLabel;
    @FXML private ToggleButton filterAll, filterJpg, filterPng;

    private ImageModel model;

    @FXML
    public void initialize() {
        model = new ImageModel();
        model.currentImageProperty().addListener((obs, old, img) -> displayImage(img));
        positionLabel.textProperty().bind(model.positionInfoProperty());
        infoLabel.textProperty().bind(model.fileInfoProperty());
    }

    private void displayImage(ImageFile img) {
        if (img != null) {
            ScaleTransition st = new ScaleTransition(Duration.millis(300), imageView);
            st.setFromX(0.8);
            st.setFromY(0.8);
            st.setToX(1.0);
            st.setToY(1.0);

            FadeTransition ft = new FadeTransition(Duration.millis(300), imageView);
            ft.setFromValue(0.5);
            ft.setToValue(1.0);

            imageView.setImage(img.getImage());
            st.play();
            ft.play();
        } else {
            imageView.setImage(null);
        }
    }

    @FXML private void onNext() { model.next(); }
    @FXML private void onPrev() { model.previous(); }
    @FXML private void onFirst() { model.first(); }
    @FXML private void onLast() { model.last(); }

    @FXML private void onFilterAll() { model.setFilter("Все"); }
    @FXML private void onFilterJpg() { model.setFilter("JPG"); }
    @FXML private void onFilterPng() { model.setFilter("PNG"); }
}