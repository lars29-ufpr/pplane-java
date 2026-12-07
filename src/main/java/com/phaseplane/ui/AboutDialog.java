package com.phaseplane.ui;

import com.phaseplane.util.UiScale;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.InputStream;

public class AboutDialog {

    public static void show(Window owner) {
        Stage dialog = new Stage();
        dialog.initOwner(null);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(I18n.get("about.window_title"));
        dialog.setResizable(false);

        try (InputStream is = AboutDialog.class.getResourceAsStream("/icons/pplaneX_icon.png")) {
            if (is != null) {
                Image appIcon = new Image(is);
                if (!appIcon.isError()) dialog.getIcons().add(appIcon);
            }
        } catch (Exception ignored) {}

        double s = UiScale.getScale();
        double basePx = UiScale.getFontPx();
        double titlePx = Math.round(basePx * 1.45 * 10.0) / 10.0;

        StackPane ufprBadge = buildLogoBadge("/images/ufpr_clean.png", 76 * s, 195 * s, s);
        StackPane dmatBadge = buildLogoBadge("/images/dmat_clean.png", 80 * s, 110 * s, s);

        Label lblTitle = new Label("pplaneX");
        lblTitle.setStyle("-fx-font-size: " + titlePx + "px; -fx-font-weight: bold; -fx-text-fill: #e6edf3; -fx-padding: 0 12 0 12;");

        HBox headerBox = new HBox(26 * s);
        headerBox.setAlignment(Pos.CENTER);
        if (ufprBadge != null) {
            HBox.setMargin(ufprBadge, new Insets(0, 8 * s, 0, 0));
            headerBox.getChildren().add(ufprBadge);
        }
        headerBox.getChildren().add(lblTitle);
        if (dmatBadge != null) {
            HBox.setMargin(dmatBadge, new Insets(0, 0, 0, 8 * s));
            headerBox.getChildren().add(dmatBadge);
        }

        Label lblVersion = new Label(I18n.get("about.version"));
        lblVersion.setStyle("-fx-font-size: " + basePx + "px; -fx-text-fill: #8b949e;");

        Label lblAuthor = new Label(I18n.get("about.author"));
        lblAuthor.setStyle("-fx-font-size: " + basePx + "px; -fx-font-weight: bold; -fx-text-fill: #58a6ff; -fx-text-alignment: center;");

        Label lblDesc = new Label(I18n.get("about.description"));
        lblDesc.setStyle("-fx-font-size: " + basePx + "px; -fx-text-fill: #c9d1d9; -fx-line-spacing: 3px; -fx-text-alignment: left;");

        Button btnClose = new Button(I18n.get("btn.close"));
        btnClose.setStyle(
            "-fx-background-color: #28a745; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: " + basePx + "px; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 7 24; " +
            "-fx-background-radius: 6; " +
            "-fx-cursor: hand;"
        );
        btnClose.setOnAction(e -> dialog.close());

        VBox layout = new VBox(12);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20, 28, 20, 28));
        layout.setStyle("-fx-background-color: #0d1117; -fx-border-color: #30363d; -fx-border-width: 1px;");
        layout.getChildren().addAll(
            headerBox,
            lblVersion,
            lblAuthor,
            new Separator(),
            lblDesc,
            new Separator(),
            btnClose
        );

        Scene scene = new Scene(layout);
        UiScale.applyTo(scene);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private static StackPane buildLogoBadge(String resourcePath, double maxH, double maxW, double s) {
        try (InputStream is = AboutDialog.class.getResourceAsStream(resourcePath)) {
            if (is == null) return null;
            Image img = new Image(is);
            if (img.isError()) return null;
            ImageView iv = new ImageView(img);
            iv.setPreserveRatio(true);
            iv.setFitHeight(maxH);
            iv.setFitWidth(maxW);

            StackPane badge = new StackPane(iv);
            badge.setPadding(new Insets(6 * s, 12 * s, 6 * s, 12 * s));
            badge.setStyle(
                "-fx-background-color: #f8fafc; " +
                "-fx-background-radius: 8; " +
                "-fx-border-color: #30363d; " +
                "-fx-border-radius: 8; " +
                "-fx-border-width: 1;"
            );
            return badge;
        } catch (Exception ignored) {
            return null;
        }
    }
}
