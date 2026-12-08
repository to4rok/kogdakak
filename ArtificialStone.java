package com.frolov.app;

/**
 * Искусственный камень (наследник BuildingMaterial).
 * @author Фролов Павел
 * @version 1.0
 */
public class ArtificialStone extends BuildingMaterial {
    private double strength;
    private double waterAbsorption;
    private double complexityCoeff;

    public ArtificialStone() {
        super();
        strength = 0;
        waterAbsorption = 0;
        complexityCoeff = 0;
    }

    public ArtificialStone(String type, double pricePerUnit, int quantity,
                           double strength, double waterAbsorption, double complexityCoeff) {
        super(type, pricePerUnit, quantity);
        this.strength = strength;
        this.waterAbsorption = waterAbsorption;
        this.complexityCoeff = complexityCoeff;
    }

    public double getStrength() { return strength; }
    public void setStrength(double strength) { this.strength = strength; }

    public double getWaterAbsorption() { return waterAbsorption; }
    public void setWaterAbsorption(double waterAbsorption) { this.waterAbsorption = waterAbsorption; }

    public double getComplexityCoeff() { return complexityCoeff; }
    public void setComplexityCoeff(double complexityCoeff) { this.complexityCoeff = complexityCoeff; }

    @Override
    public double calculateCost() {
        return super.calculateCost() * complexityCoeff;
    }

    @Override
    public String toString() {
        return String.format("[ИСКУССТВЕННЫЙ КАМЕНЬ] %s | Прочность: %.1f | Водопоглощение: %.2f%% | Сложность: %.2f | ИТОГО: %.2f руб.",
                super.toString(), strength, waterAbsorption, complexityCoeff, calculateCost());
    }
}