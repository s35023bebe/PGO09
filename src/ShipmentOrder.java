public abstract class ShipmentOrder implements SummaryPrintable {
    protected String orderNumber;
    protected String customerName;
    protected double distanceKm;
    protected double baseFee;
    protected boolean insured;
    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }


    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        this.lastCalculatedPrice = price;
        printProcessingResult();
    }


    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty() || distanceKm <= 0) {
            throw new IllegalArgumentException("Invalid order data");
        }
    }

    private double applyInsurance(double price) {
        return insured ? price * 1.07 : price;
    }

    private void printProcessingResult() {
        System.out.println("Order " + orderNumber + " processed. Total price: " + lastCalculatedPrice);
    }


    protected void validateSpecificRules() {

    }

    protected double applyBusinessDiscount(double price) {
        return price;
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();

    @Override
    public String buildSummaryLine() {
        return String.format("[%s] Order: %s, Customer: %s, Price: %.2f",
                getShipmentType(), orderNumber, customerName, lastCalculatedPrice);
    }
}