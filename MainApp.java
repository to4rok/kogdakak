package com.frolov.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Главное приложение для расчета стоимости строительных материалов.
 * <p>
 * Точка входа в программу. Создает главное окно с меню
 * и навигацию между окнами калькулятора и информации об авторе.
 * </p>
 *
 * @author Фролов Павел
 * @version 1.0
 */
public class MainApp extends Application {

    /** Главное окно приложения */
    private Stage primaryStage;

    /**
     * Точка входа в JavaFX-приложение.
     * Вызывается автоматически при запуске.
     *
     * @param primaryStage главная сцена (окно), предоставляемая JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Калькулятор строительных материалов");

        BorderPane root = new BorderPane();
        root.setTop(createMenuBar());

        // Центральная часть с приветствием
        VBox centerBox = new VBox(20);
        centerBox.setStyle("-fx-padding: 50; -fx-alignment: center;");

        Text welcomeText = new Text("Добро пожаловать в калькулятор строительных материалов!");
        welcomeText.setFont(Font.font("Arial", 18));

        Text instructionText = new Text("Выберите 'Файл → Новый расчет' для начала работы");
        instructionText.setFont(Font.font("Arial", 14));

        centerBox.getChildren().addAll(welcomeText, instructionText);
        root.setCenter(centerBox);

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Создает главное меню приложения.
     *
     * @return объект MenuBar с настроенными пунктами меню
     */
    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        // Меню "Файл"
        Menu menuFile = new Menu("Файл");

        MenuItem itemNew = new MenuItem("Новый расчет");
        itemNew.setOnAction(e -> openCalculatorWindow());

        MenuItem itemExit = new MenuItem("Выход");
        itemExit.setOnAction(e -> primaryStage.close());

        menuFile.getItems().addAll(itemNew, new SeparatorMenuItem(), itemExit);

        // Меню "Справка"
        Menu menuHelp = new Menu("Справка");

        MenuItem itemAbout = new MenuItem("Об авторе");
        itemAbout.setOnAction(e -> openAboutWindow());

        menuHelp.getItems().add(itemAbout);

        menuBar.getMenus().addAll(menuFile, menuHelp);
        return menuBar;
    }

    /**
     * Открывает окно калькулятора для добавления материалов.
     */
    private void openCalculatorWindow() {
        CalculatorWindow calculator = new CalculatorWindow();
        calculator.show();
    }

    /**
     * Открывает окно "Об авторе".
     */
    private void openAboutWindow() {
        AboutWindow about = new AboutWindow();
        about.show();
    }

    /**
     * Стандартный метод запуска Java-приложения.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        launch(args);
    }
}