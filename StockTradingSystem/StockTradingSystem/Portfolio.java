package StockTradingSystem;

import java.io.*;
import java.util.ArrayList;

public class Portfolio {

    ArrayList<Stock> stocks = new ArrayList<>();

    // get all stocks
    public ArrayList<Stock> getStocks() {
        return stocks;
    }

    // add stock to portfolio
    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    // display portfolio
    public void displayPortfolio() {

        if (stocks.isEmpty()) {
            System.out.println("Portfolio is empty!");
            return;
        }

        System.out.println("\n===== PORTFOLIO =====");

        for (Stock stock : stocks) {
            System.out.println(
                    "Company: " + stock.companyName
                    + " | Price: " + stock.price
                    + " | Quantity: " + stock.quantity
            );
        }
    }

    // get single stock
    public Stock getStock(String companyName) {
        for (Stock stock : stocks) {
            if (stock.companyName.equalsIgnoreCase(companyName)) {
                return stock;
            }
        }
        return null;
    }

    // remove stock
    public void removeStock(String companyName, int quantity) {

        for (int i = 0; i < stocks.size(); i++) {

            if (stocks.get(i).companyName.equalsIgnoreCase(companyName)) {

                Stock stock = stocks.get(i);

                if (stock.quantity >= quantity) {

                    stock.quantity -= quantity;

                    if (stock.quantity == 0) {
                        stocks.remove(i);
                    }

                    System.out.println("Portfolio updated successfully!");
                    return;

                } else {
                    System.out.println("Not enough shares!");
                    return;
                }
            }
        }

        System.out.println("Stock not found!");
    }

    // save to file
    public void saveToFile(String filename, double balance) {

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write(balance + "\n");

            for (Stock stock : stocks) {
                writer.write(stock.companyName + "," + stock.price + "," + stock.quantity + "\n");
            }

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // load from file
    public double loadPortfolio(String filename) {

        stocks.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String line = reader.readLine();
            double balance = Double.parseDouble(line);

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                stocks.add(new Stock(
                        data[0],
                        Double.parseDouble(data[1]),
                        Integer.parseInt(data[2])
                ));
            }

            System.out.println("Data loaded!");
            return balance;

        } catch (Exception e) {
            System.out.println("No previous data found!");
            return -1;
        }
    }
}
