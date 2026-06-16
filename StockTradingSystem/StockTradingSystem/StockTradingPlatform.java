package StockTradingSystem;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/* ================= MAIN ================= */
public class StockTradingPlatform {

    public static void main(String[] args) {

        Market market = new Market();

        market.addMarketStock(new Stock("Apple", 100, 0));
        market.addMarketStock(new Stock("Tesla", 200, 0));
        market.addMarketStock(new Stock("Google", 300, 0));

        // update apple price
        market.updateStockPrice("Apple", 150);

        ArrayList<User> users = new ArrayList<>();

        users.add(new User("Fiza", 10000));
        users.add(new User("Asad", 5000));

        for (User user : users) {
            File file = new File(user.name + ".txt");
            if (file.exists()) {
                double balance = user.portfolio.loadPortfolio(user.name + ".txt");
                if (balance != -1) {
                    user.balance = balance;
                }
            }
        }

        Scanner input = new Scanner(System.in);

        System.out.println("Select User:");

        for (int i = 0; i < users.size(); i++) {
            System.out.println(i + ": " + users.get(i).name);
        }

        int choice = input.nextInt();

        if (choice < 0 || choice >= users.size()) {
            System.out.println("Invalid User!");
            return;
        }

        User currentUser = users.get(choice);

        do {

            System.out.println("\n======================");
            System.out.println("User: " + currentUser.name);
            System.out.println("Balance: " + currentUser.balance);
            System.out.println("======================");

            System.out.println("1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. Market Data");
            System.out.println("4. Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Company: ");
                    String company = input.next();

                    System.out.print("Quantity: ");
                    int qty = input.nextInt();

                    currentUser.buyStock(company, qty, market);
                    break;

                case 2:
                    System.out.print("Company: ");
                    company = input.next();

                    System.out.print("Quantity: ");
                    qty = input.nextInt();

                    currentUser.sellStock(company, qty, market);
                    break;

                case 3:
                    market.displayMarketStock();
                    break;

                case 4:
                    currentUser.displayUserInfo();
                    break;

                case 5:
                    currentUser.portfolio.saveToFile(
                            currentUser.name + ".txt",
                            currentUser.balance);

                    System.out.println("Data Saved Successfully!");
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 5);

        input.close();
    }
}
