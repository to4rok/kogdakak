package com.frolov.app;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

/**
 * Окно для добавления строительных материалов и расчета их стоимости.
 * <p>
 * Пользователь может добавлять три типа материалов:
 * обычный строительный материал, натуральный камень и искусственный камень.
 * После добавления отображается список материалов и итоговая стоимость.
 * </p>
 *
 * @author Фролов Павел
 * @version 1.0
 */
public class CalculatorWindow {

    /** Окно калькулятора */
    private Stage stage;

    /** Список добавленных материалов */
    private List<BuildingMaterial> materials = new ArrayList<>();

    /** Текстовая область для отображения списка материалов */
    private TextArea displayArea;

    /**
     * Создает и настраивает окно калькулятора.
     */
    public CalculatorWindow() {
        stage = new Stage();
        stage.setTitle("Новый расчет");

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        // Выбор типа материала
        Label typeLabel = new Label("Тип материала:");
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Строительный материал", "Натуральный камень", "Искусственный камень");
        typeCombo.setValue("Строительный материал");

        // Поля ввода
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);

        TextField tfType = new TextField();
        tfType.setPromptText("Название (например, Кирпич)");
        inputGrid.add(new Label("Название:"), 0, 0);
        inputGrid.add(tfType, 1, 0);

        TextField tfPrice = new TextField();
        tfPrice.setPromptText("Цена за единицу");
        inputGrid.add(new Label("Цена за ед.:"), 0, 1);
        inputGrid.add(tfPrice, 1, 1);

        TextField tfQuantity = new TextField();
        tfQuantity.setPromptText("Количество");
        inputGrid.add(new Label("Количество:"), 0, 2);
        inputGrid.add(tfQuantity, 1, 2);

        // Дополнительные поля для натурального камня
        TextField tfBreed = new TextField();
        tfBreed.setPromptText("Порода (гранит, мрамор и т.д.)");
        TextField tfDeposit = new TextField();
        tfDeposit.setPromptText("Месторождение");
        TextField tfDelivery = new TextField();
        tfDelivery.setPromptText("Стоимость доставки");

        // Дополнительные поля для искусственного камня
        TextField tfStrength = new TextField();
        tfStrength.setPromptText("Прочность");
        TextField tfWater = new TextField();
        tfWater.setPromptText("Водопоглощение (%)");
        TextField tfComplexity = new TextField();
        tfComplexity.setPromptText("Коэффициент сложности");

        // Кнопка добавления
        Button btnAdd = new Button("Добавить материал");
        btnAdd.setOnAction(e -> {
            try {
                String name = tfType.getText();
                double price = Double.parseDouble(tfPrice.getText());
                int qty = Integer.parseInt(tfQuantity.getText());

                if (name.isEmpty() || price <= 0 || qty <= 0) {
                    showError("Заполните все поля корректно!");
                    return;
                }

                String selectedType = typeCombo.getValue();
                BuildingMaterial material = null;

                if (selectedType.equals("Строительный материал")) {
                    material = new BuildingMaterial(name, price, qty);
                } else if (selectedType.equals("Натуральный камень")) {
                    String breed = tfBreed.getText().isEmpty() ? "Неизвестная" : tfBreed.getText();
                    String deposit = tfDeposit.getText().isEmpty() ? "Не указано" : tfDeposit.getText();
                    double delivery = tfDelivery.getText().isEmpty() ? 0 : Double.parseDouble(tfDelivery.getText());
                    material = new NaturalStone(name, price, qty, breed, deposit, delivery);
                } else if (selectedType.equals("Искусственный камень")) {
                    double strength = tfStrength.getText().isEmpty() ? 0 : Double.parseDouble(tfStrength.getText());
                    double water = tfWater.getText().isEmpty() ? 0 : Double.parseDouble(tfWater.getText());
                    double complexity = tfComplexity.getText().isEmpty() ? 1.0 : Double.parseDouble(tfComplexity.getText());
                    material = new ArtificialStone(name, price, qty, strength, water, complexity);
                }

                if (material != null) {
                    materials.add(material);
                    updateDisplay();
                    clearFields(tfType, tfPrice, tfQuantity, tfBreed, tfDeposit, tfDelivery, tfStrength, tfWater, tfComplexity);
                }

            } catch (NumberFormatException ex) {
                showError("Введите корректные числа!");
            }
        });

        // Кнопка расчета итога
        Button btnTotal = new Button("Рассчитать итог");
        btnTotal.setOnAction(e -> calculateTotal());

        // Область отображения
        displayArea = new TextArea();
        displayArea.setPrefHeight(200);
        displayArea.setEditable(false);

        // Показ/скрытие дополнительных полей
        typeCombo.setOnAction(e -> {
            String selected = typeCombo.getValue();
            if (selected.equals("Натуральный камень")) {
                inputGrid.add(new Label("Порода:"), 0, 3);
                inputGrid.add(tfBreed, 1, 3);
                inputGrid.add(new Label("Месторождение:"), 0, 4);
                inputGrid.add(tfDeposit, 1, 4);
                inputGrid.add(new Label("Доставка:"), 0, 5);
                inputGrid.add(tfDelivery, 1, 5);
            } else if (selected.equals("Искусственный камень")) {
                inputGrid.add(new Label("Прочность:"), 0, 3);
                inputGrid.add(tfStrength, 1, 3);
                inputGrid.add(new Label("Водопоглощение:"), 0, 4);
                inputGrid.add(tfWater, 1, 4);
                inputGrid.add(new Label("Коэф. сложности:"), 0, 5);
                inputGrid.add(tfComplexity, 1, 5);
            }
        });

        root.getChildren().addAll(
                typeLabel, typeCombo, inputGrid, btnAdd, btnTotal, displayArea
        );

        Scene scene = new Scene(root, 500, 600);
        stage.setScene(scene);
    }

    /**
     * Показывает окно калькулятора.
     */
    public void show() {
        stage.show();
    }

    /**
     * Обновляет текстовую область со списком материалов.
     */
    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== СПИСОК МАТЕРИАЛОВ ===\n\n");

        for (int i = 0; i < materials.size(); i++) {
            sb.append((i + 1)).append(". ").append(materials.get(i).toString()).append("\n\n");
        }

        displayArea.setText(sb.toString());
    }

    /**
     * Рассчитывает и показывает итоговую стоимость всех материалов.
     */
    private void calculateTotal() {
        if (materials.isEmpty()) {
            showError("Список материалов пуст!");
            return;
        }

        double total = 0;
        for (BuildingMaterial material : materials) {
            total += material.calculateCost();
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Итоговый расчет");
        alert.setHeaderText(null);
        alert.setContentText(String.format("Общая стоимость всех материалов: %.2f руб.", total));
        alert.showAndWait();
    }

    /**
     * Очищает поля ввода после добавления материала.
     */
    private void clearFields(TextField... fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }

    /**
     * Показывает окно с ошибкой.
     *
     * @param message текст ошибки
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}