package app;

public class Main {

    public static void main(String[] args) {
        String[] data = getData("Shampoo", 12, 14.5);

        Product product = new Product(data[0], Integer.parseInt(data[1]), Double.parseDouble(data[2]));

        CalcCostBase costBase = new CalcCostBase();
        double baseCost = costBase.calcCostBase(product);

        CalcCostDelivery costDelivery = new CalcCostDelivery(costBase);
        double deliveryCost = costDelivery.calcCostBase(product);

        String baseOutput = String.format("%s%nCost without delivery (Quota is %s) is %s %.1f.", product, product.getQuota(), Constants.CURRENCY, baseCost);
        String deliveryOutput = String.format("%s%nCost with delivery (Quota is %s) is %s %.1f.", product, product.getQuota(), Constants.CURRENCY, deliveryCost);

        getOutput(baseOutput);
        getOutput(deliveryOutput);

    }

    public static String[] getData(String nameOfProduct, int quota, double priceOfProduct) {
        return new String[]{nameOfProduct, String.valueOf(quota), String.valueOf(priceOfProduct)};
    }

    public static void getOutput(String output) {
        System.out.println(output);
    }
}
