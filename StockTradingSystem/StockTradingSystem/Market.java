package StockTradingSystem;

import java.util.ArrayList;

/* ================= MARKET ================= */
public class Market {

    ArrayList<Stock> marketStock;

    public Market() {
        marketStock = new ArrayList<>();
    }

    public void addMarketStock(Stock stock) {
        marketStock.add(stock);
    }

    public void displayMarketStock() {
        System.out.println("\n===== MARKET DATA =====");
        for (Stock stock : marketStock) {
            System.out.println(
                    "Company: " + stock.companyName
                    + " | Price: " + stock.price
            );
        }
    }

    public Stock getStock(String companyName) {
        for (Stock stock : marketStock) {
            if (stock.companyName.equalsIgnoreCase(companyName)) {
                return stock;
            }
        }
        return null;
    }

    public void updateStockPrice(String companyName, double newPrice) {
        for (Stock stock : marketStock) {
            if (stock.companyName.equalsIgnoreCase(companyName)) {
                stock.updatePrice(newPrice);
                System.out.println(companyName + " updated to " + newPrice);
                return;
            }
        }
        System.out.println("Stock not found!");
    }
}
