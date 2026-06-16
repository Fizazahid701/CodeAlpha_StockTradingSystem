package StockTradingSystem;

public class User {

    String name;
    double balance;
    Portfolio portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
    }

    public void displayUserInfo() {
        System.out.println("\nName: " + name);
        System.out.println("Balance: " + balance);
        portfolio.displayPortfolio();
    }

    public void buyStock(String companyName, int quantity, Market market) {

        Stock stock = market.getStock(companyName);

        if (stock == null) {
            System.out.println("Stock not found in market!");
            return;
        }

        double totalCost = stock.price * quantity;

        if (balance < totalCost) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= totalCost;

        Stock existing = portfolio.getStock(companyName);

        if (existing != null) {
            existing.quantity += quantity;
        } else {
            portfolio.addStock(new Stock(stock.companyName, stock.price, quantity));
        }

        System.out.println("Bought successfully!");
    }

    public void sellStock(String companyName, int quantity, Market market) {

        Stock stock = portfolio.getStock(companyName);

        if (stock == null) {
            System.out.println("Stock not found in portfolio!");
            return;
        }

        if (stock.quantity < quantity) {
            System.out.println("Not enough shares!");
            return;
        }

        Stock marketStock = market.getStock(companyName);

        if (marketStock == null) {
            System.out.println("Stock not found in market!");
            return;
        }

        double price = marketStock.price;

        stock.quantity -= quantity;
        balance += price * quantity;

        if (stock.quantity == 0) {
            portfolio.getStocks().remove(stock);
        }

        System.out.println("Sold successfully!");
    }

}
