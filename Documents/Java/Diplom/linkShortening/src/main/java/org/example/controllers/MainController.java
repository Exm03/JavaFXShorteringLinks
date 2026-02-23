package org.example.controllers;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import org.example.models.Link;
import org.example.service.LinkService;

import java.awt.*;
import java.net.URI;

public class MainController {

    @FXML private TextField originalField;
    @FXML private TextField shortField;
    @FXML private ListView<Link> linksList;
    @FXML private Label statusLabel;

    private final LinkService service = new LinkService();

    @FXML
    public void initialize() {
        loadLinks();

        linksList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Link item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setGraphic(null);
                } else {

                    Hyperlink link = new Hyperlink(item.getShortLink());
                    link.setOnAction(e -> openInBrowser(item.getOriginal()));


                    Label original = new Label(" → " + item.getOriginal());
                    original.setStyle("-fx-text-fill: gray; -fx-font-size: 12px;");


                    Button deleteButton = new Button("Удалить");
                    deleteButton.setStyle("-fx-background-color: #ff4d4f; -fx-text-fill: white;");
                    deleteButton.setOnAction(e -> {
                        service.deleteLink(item);
                        loadLinks();
                        statusLabel.setText("Link deleted");
                        statusLabel.setStyle("-fx-text-fill: green;");
                    });

                    HBox row = new HBox(10, link, original, deleteButton);
                    setGraphic(row);
                }
            }
        });
    }

    @FXML
    private void addLink() {
        try {
            service.addLink(
                    originalField.getText(),
                    shortField.getText()
            );

            statusLabel.setText("✔ Link added successfully");
            statusLabel.setStyle("-fx-text-fill: green;");

            originalField.clear();
            shortField.clear();
            loadLinks();

        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    private void loadLinks() {
        linksList.setItems(
                FXCollections.observableArrayList(service.getAllLinks())
        );
    }

    private void openInBrowser(String url) {
        try {
            if (!url.startsWith("http")) {
                url = "https://" + url;
            }
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}