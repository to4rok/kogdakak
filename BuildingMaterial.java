package com.frolov.app;

/**
 * Базовый класс строительного материала.
 * @author Фролов Павел
 * @version 1.0
 */
public class BuildingMaterial {
    protected String type;
    protected double pricePerUnit;
    protected int quantity;

    public BuildingMaterial() {
        type = "Не указано";
        pricePerUnit = 0;
        quantity = 0;
    }

    public BuildingMaterial(String type, double pricePerUnit, int quantity) {
        this.type = type;
        this.pricePerUnit = pricePerUnit;
        this.quantity = quantity;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(double pricePerUnit) { this.pricePerUnit = pricePerUnit; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double calculateCost() {
        return pricePerUnit * quantity;
    }

    @Override
    public String toString() {
        return String.format("Материал: %s | Цена за ед.: %.2f руб. | Кол-во: %d шт.",
                type, pricePerUnit, quantity);
    }
}