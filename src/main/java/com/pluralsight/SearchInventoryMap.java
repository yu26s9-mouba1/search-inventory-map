package com.pluralsight;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class SearchInventoryMap {

    private static final String INVENTORY_FILE = "inventory.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========Welcome to ZAM-ZAM store===========");

        //Loading inventory into Hashmap
        HashMap<String, Product> inventory = loadInventory();

        String choice;

        do {

            System.out.print("What product are you interested in? ");
            String productName = scanner.nextLine();

            productName = productName.toLowerCase();

            Product matchedProduct = inventory.get(productName);

            if (matchedProduct == null) {
                System.out.println("We don't carry that product");

            } else
                System.out.printf("We carry %s and the price is $%.2f",
                        matchedProduct.getName(), matchedProduct.getPrice());

//            scanner.nextLine();


            System.out.println(); //Jumping to the next line

            System.out.println("Do you want to search again? (yes/no): ");
             choice = scanner.nextLine();
        }while (choice.equalsIgnoreCase("yes"));


        scanner.close();

        System.out.println("Something went wrong, try again");


    }


  //Load Inventory from file
    public static HashMap<String, Product> loadInventory() {

        HashMap<String, Product> inventory = new HashMap<>();

        try {
//            FileReader fr = new FileReader("inventory.csv");
            BufferedReader br = new BufferedReader(new FileReader("inventory.csv"));

            String line;

            while ((line = br.readLine()) != null) {
                Product p = getProduct(line);

                //lowercase key for user search
                inventory.put(p.getName().toLowerCase() , p);


            }

            br.close();
//            fr.close();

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


        //return product object
        return new Product(id, name, price);
    }



}
