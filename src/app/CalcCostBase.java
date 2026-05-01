package app;

public class CalcCostBase {

    public double calcCostBase(Product product) {
        return product.getQuota() * product.getPrice();
    }
}
