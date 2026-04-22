package com.pluralsight;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class SearchInventoryMap {

    private static final String INVENTORY_FILE = "inventory.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Product List
        HashMap<String, Product> inventory = loadInventory();


        System.out.print("What product are you interested in? ");
        String productName = scanner.nextLine();

        Product matchedProduct = inventory.get(productName);

        if (matchedProduct == null) {
            System.out.println("We don't carry that product");
            return;
        }
        System.out.printf("We carry %s and the price is $%.2f",
                matchedProduct.getName(), matchedProduct.getPrice());


        scanner.close();


    }



    public static HashMap<String, Product> loadInventory() {

        HashMap<String, Product> inventory = new HashMap<>();

        try {
            FileReader fr = new FileReader("inventory.csv");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {
                Product p = getProduct(line);
                inventory.put(p.getName(), p);


            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("There was an error: " + e.getMessage());
        }

        return inventory;

    }

    private static  Product getProduct(String encodedProductString){
        String[] tokens = encodedProductString.split("\\|");


        //Converting each value
        int id = Integer.parseInt(tokens[0]);
        String name = tokens[1];
        double price = Double.parseDouble(tokens[2]);


        //Create and return product object
        return new Product(id,name, price);
    }



}
