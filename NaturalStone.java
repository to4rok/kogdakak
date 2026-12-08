package com.frolov.app;

/**
 * Натуральный камень (наследник BuildingMaterial).
 * @author Фролов Павел
 * @version 1.0
 */
public class NaturalStone extends BuildingMaterial {
    private String breed;
    private String deposit;
    private double deliveryCost;

    public NaturalStone() {
        super();
        breed = "Неизвестная порода";
        deposit = "Не указано";
        deliveryCost = 0;
    }

    public NaturalStone(String type, double pricePerUnit, int quantity,
                        String breed, String deposit, double deliveryCost) {
        super(type, pricePerUnit, quantity);
        this.breed = breed;
        this.deposit = deposit;
        this.deliveryCost = deliveryCost;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public String getDeposit() { return deposit; }
    public void setDeposit(String deposit) { this.deposit = deposit; }

    public double getDeliveryCost() { return deliveryCost; }
    public void setDeliveryCost(double deliveryCost) { this.deliveryCost = deliveryCost; }

    @Override
    public double calculateCost() {
        double baseCost = super.calculateCost();
        double rarityCoeff = 1.0;
        if (breed.equalsIgnoreCase("гранит")) {
            rarityCoeff = 1.3;
        } else if (breed.equalsIgnoreCase("мрамор")) {
            rarityCoeff = 1.5;
        } else if (breed.equalsIgnoreCase("нефрит") ||
                breed.equalsIgnoreCase("оникс") ||
                breed.equalsIgnoreCase("малахит") ||
                breed.equalsIgnoreCase("яшма")) {
            rarityCoeff = 1.8;
        }
        return (baseCost * rarityCoeff) + deliveryCost;
    }

    @Override
    public String toString() {
        return String.format("[НАТУРАЛЬНЫЙ КАМЕНЬ] %s | Порода: %s | Месторождение: %s | Доставка: %.2f руб. | ИТОГО: %.2f руб.",
                super.toString(), breed, deposit, deliveryCost, calculateCost());
    }
}