package com.frolov.app;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Диалоговое окно "Об авторе".
 * <p>
 * Содержит информацию о разработчике приложения.
 * </p>
 *
 * @author Фролов Павел
 * @version 1.0
 */
public class AboutWindow {

    /** Окно с информацией об авторе */
    private Stage stage;

    /**
     * Создает окно "Об авторе".
     */
    public AboutWindow() {
        stage = new Stage();
        stage.setTitle("Об авторе");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-alignment: center;");

        Label title = new Label("Калькулятор строительных материалов");
        title.setFont(Font.font("Arial", 18));

        Label version = new Label("Версия: 1.0");
        version.setFont(Font.font("Arial", 14));

        Label author = new Label("Автор: Фролов Павел");
        author.setFont(Font.font("Arial", 14));

        Label year = new Label("Год: 2026");
        year.setFont(Font.font("Arial", 14));

        Label description = new Label("Учебное приложение на JavaFX\nдля расчета стоимости строительных материалов.");
        description.setFont(Font.font("Arial", 12));

        layout.getChildren().addAll(title, version, author, year, description);

        Scene scene = new Scene(layout, 400, 300);
        stage.setScene(scene);
    }

    /**
     * Показывает окно "Об авторе".
     */
    public void show() {
        stage.show();
    }
}