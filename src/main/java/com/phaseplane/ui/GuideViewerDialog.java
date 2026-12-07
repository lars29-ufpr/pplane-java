package com.phaseplane.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.InputStream;

public class GuideViewerDialog {

    public static void show(Window owner) {
        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(Modality.NONE);
        stage.setTitle(I18n.get("guide.window_title"));

        try (InputStream is = GuideViewerDialog.class.getResourceAsStream("/icons/pplaneX_icon.png")) {
            if (is != null) {
                Image icon = new Image(is);
                if (!icon.isError()) stage.getIcons().add(icon);
            }
        } catch (Exception ignored) {}

        WebView webView = new WebView();
        final double[] fontScale = {1.0};
        webView.setFontScale(fontScale[0]);
        VBox.setVgrow(webView, Priority.ALWAYS);

        String rawMarkdown = loadGuideContent();
        String htmlContent = buildHtmlWithMathJax(rawMarkdown);
        webView.getEngine().loadContent(htmlContent);

        Label lblScale = new Label("100%");
        lblScale.setStyle("-fx-text-fill: #94a3b8; -fx-font-weight: bold;");

        Button btnSmaller = new Button("A-");
        Button btnReset = new Button("A");
        Button btnLarger = new Button("A+");

        String zoomStyle = "-fx-background-color: #21262d; -fx-text-fill: #e6edf3; -fx-border-color: #30363d; -fx-border-radius: 4; -fx-padding: 3 8; -fx-font-weight: bold; -fx-cursor: hand;";
        btnSmaller.setStyle(zoomStyle);
        btnReset.setStyle(zoomStyle);
        btnLarger.setStyle(zoomStyle);

        Runnable applyScale = () -> {
            webView.setFontScale(fontScale[0]);
            lblScale.setText(Math.round(fontScale[0] * 100) + "%");
        };

        btnSmaller.setOnAction(e -> {
            fontScale[0] = Math.max(0.7, Math.round((fontScale[0] - 0.1) * 10.0) / 10.0);
            applyScale.run();
        });
        btnReset.setOnAction(e -> {
            fontScale[0] = 1.0;
            applyScale.run();
        });
        btnLarger.setOnAction(e -> {
            fontScale[0] = Math.min(2.0, Math.round((fontScale[0] + 0.1) * 10.0) / 10.0);
            applyScale.run();
        });

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);
        HBox topBar = new HBox(6, topSpacer, btnSmaller, btnReset, btnLarger, lblScale);
        topBar.setAlignment(Pos.CENTER_RIGHT);
        topBar.setPadding(new Insets(6, 10, 6, 10));
        topBar.setStyle("-fx-background-color: #161b22; -fx-border-color: #30363d; -fx-border-width: 0 0 1 0;");

        Button btnClose = new Button(I18n.get("btn.close"));
        btnClose.setStyle("-fx-background-color: #21262d; -fx-text-fill: #c9d1d9; -fx-border-color: #30363d; -fx-padding: 6 18; -fx-cursor: hand;");
        btnClose.setOnAction(e -> stage.close());

        HBox bottomBar = new HBox(btnClose);
        bottomBar.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(8, topBar, webView, bottomBar);
        root.setPadding(new Insets(8));
        root.setStyle("-fx-background-color: #0d1117;");

        Scene scene = new Scene(root, 860, 660);
        stage.setScene(scene);
        stage.show();
    }

    private static String buildHtmlWithMathJax(String markdown) {
        StringBuilder html = new StringBuilder();
        String[] lines = markdown.split("\r?\n");

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.startsWith("### ")) {
                html.append("<h3>").append(trimmed.substring(4)).append("</h3>\n");
            } else if (trimmed.startsWith("#### ")) {
                html.append("<h4>").append(trimmed.substring(5)).append("</h4>\n");
            } else if (trimmed.startsWith("# ")) {
                html.append("<h2>").append(trimmed.substring(2)).append("</h2>\n");
            } else if (trimmed.equals("---")) {
                html.append("<hr/>\n");
            } else if (trimmed.startsWith("* ")) {
                String itemContent = trimmed.substring(2).replaceAll("\\*\\*(.*?)\\*\\*", "<strong>$1</strong>");
                html.append("<p class='bullet'>• ").append(itemContent).append("</p>\n");
            } else if (trimmed.startsWith("$$") && trimmed.endsWith("$$")) {
                html.append("<div class='eq-block'>").append(trimmed).append("</div>\n");
            } else if (!trimmed.isEmpty()) {
                String formatted = trimmed.replaceAll("\\*\\*(.*?)\\*\\*", "<strong>$1</strong>");
                html.append("<p>").append(formatted).append("</p>\n");
            }
        }

        return "<!DOCTYPE html><html><head><meta charset='UTF-8'>" +
               "<script>window.MathJax = { tex: { inlineMath: [['$', '$']], displayMath: [['$$', '$$']] }, svg: { fontCache: 'global' } };</script>" +
               "<script src='https://cdn.jsdelivr.net/npm/mathjax@3/es5/tex-svg.js'></script>" +
               "<style>" +
               "body { background-color: #0d1117; color: #c9d1d9; font-family: system-ui, -apple-system, sans-serif; padding: 22px; line-height: 1.7; font-size: 14px; }" +
               "h2 { color: #58a6ff; border-bottom: 1px solid #30363d; padding-bottom: 6px; margin-top: 24px; font-size: 18px; }" +
               "h3 { color: #79c0ff; margin-top: 18px; margin-bottom: 8px; font-size: 16px; }" +
               "h4 { color: #d2a8ff; margin-top: 14px; margin-bottom: 6px; font-size: 14px; }" +
               "hr { border: 0; border-top: 1px solid #30363d; margin: 18px 0; }" +
               "strong { color: #f0f6fc; }" +
               "p { margin: 6px 0; }" +
               ".bullet { margin: 4px 0 4px 18px; color: #c9d1d9; }" +
               ".eq-block { margin: 14px 0; text-align: center; }" +
               "svg { overflow: visible !important; vertical-align: middle; }" +
               "mjx-container { color: #e6edf3 !important; font-size: 115% !important; margin: 6px 0 !important; }" +
               "</style></head><body>" + html + "</body></html>";
    }

    private static String loadGuideContent() {
        String lang = I18n.getLocale().getLanguage();
        String fileName = lang.equals("pt") ? "GUIA_MODELOS.md" : "GUIA_MODELOS_" + lang + ".md";

        try (var is = GuideViewerDialog.class.getResourceAsStream("/docs/" + fileName)) {
            if (is != null) return new String(is.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception ignored) {}

        try (var is = GuideViewerDialog.class.getResourceAsStream("/docs/GUIA_MODELOS_en.md")) {
            if (is != null) return new String(is.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception ignored) {}

        java.io.File file = new java.io.File(fileName);
        if (!file.exists()) file = new java.io.File("GUIA_MODELOS_en.md");
        if (!file.exists()) file = new java.io.File("GUIA_MODELOS.md");

        if (file.exists()) {
            try { return java.nio.file.Files.readString(file.toPath()); }
            catch (java.io.IOException e) { return I18n.get("guide.read_error") + e.getMessage(); }
        }

        return I18n.get("guide.not_found");
    }
}
