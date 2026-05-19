package app;

public class CalcCostDelivery {

    private final static double DELIVERY_PER_ITEM = 1.4;
    private final CalcCostBase calcCostBase;

    public CalcCostDelivery(CalcCostBase calcCostBase) {
        this.calcCostBase = calcCostBase;
    }

    public double calcCostBase(Product product) {
        return calcCostBase.calcCostBase(product) + product.getQuota() * DELIVERY_PER_ITEM;
    }
}