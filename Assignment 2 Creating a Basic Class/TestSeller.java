//A program that will be used to model shops
//Siyabonga Ground
//05 August 2024

import java.util.Scanner;

public class TestSeller {

    public static void main(String[] args) {
        System.out.println("Please enter the details of the seller.");
        
        
        final Seller seller = new Seller();
        
        //Prompt the user to enter the seller class attributes
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("ID: ");
        seller.ID = scanner.nextLine();
        
        System.out.print("Name: ");
        seller.Name = scanner.nextLine();
        
        System.out.print("Location: ");
        seller.Location = scanner.nextLine();
        
        System.out.print("Product: ");
        seller.Product = scanner.nextLine();
        
        System.out.print("Price: ");
        Currency RAND = new Currency("R","ZAR",100);
        seller.unit_price = new Money (scanner.nextLine(),RAND);
        
        System.out.print("Units: ");
        seller.number_of_units = scanner.nextInt();
        
        
        //print out the seller attribute entered by the user
        System.out.println("The seller has been successfully created:");
        System.out.printf("ID of the seller: %s\n",seller.ID);
        System.out.printf("Name of the seller: %s\n",seller.Name);
        System.out.printf("Location of the seller: %s\n",seller.Location);
        System.out.printf("The product to sell: %s\n",seller.Product);
        System.out.printf("Product unit price: %s\n",seller.unit_price);
        System.out.printf("The number of available units: %d\n",seller.number_of_units);
        
        scanner.close();
    }
}
