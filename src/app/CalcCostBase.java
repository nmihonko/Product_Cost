package app;

// Клас розрахунку базової вартості товару
// ЗАВДАННЯ: Виправити код класу.
public class CalcCostBase {

    // Базовий розрахунок вартості товару
    public double calcCostBase(Product product) {
        return product.getQuota() * product.getPrice();
    }
}
