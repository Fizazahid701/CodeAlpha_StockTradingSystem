package StockTradingSystem;

public class Stock {

    String companyName;
    double price;
    int quantity;

    public Stock(String companyName, double price, int quantity) {
        this.companyName = companyName;
        this.price = price;
        this.quantity = quantity;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }
}
