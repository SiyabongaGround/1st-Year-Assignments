//A program showing the question1 class
//Siyabonga Ground
//16 October 2024

import java.util.ArrayList;
import java.util.Scanner;

public class Question1 {
    private static ArrayList<Question1> partsList = new ArrayList<>();
    protected String serialNumber;
    protected String manufacturer;
    protected String colour;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String option = "";

        System.out.println("Welcome to Great International Technology");
        while (!option.equalsIgnoreCase("q")) {
            System.out.println("MENU: add (B)ox, add (S)creen, add (A)ccessories, (D)elete, (L)ist, (Q)uit");
            option = sc.nextLine().toLowerCase();

            switch (option) {
                case "b":
                    addBox(sc);
                    break;
                case "s":
                    addScreen(sc);
                    break;
                case "a":
                    addAccessory(sc);
                    break;
                case "d":
                    deletePart(sc);
                    break;
                case "l":
                    listParts();
                    break;
                case "q":
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        sc.close();
    }

    protected String getSerialNumber() {
        return serialNumber;
    }

    private static void addBox(Scanner sc) {
        System.out.println("Enter the serial number");
        String serialNumber = sc.nextLine();
        System.out.println("Enter the manufacturer");
        String manufacturer = sc.nextLine();
        System.out.println("Enter the colour");
        String colour = sc.nextLine();
        System.out.println("Enter the amount of memory (MB)");
        int memory = sc.nextInt();
        sc.nextLine(); // Consume the newline

        partsList.add(new Box(serialNumber, manufacturer, colour, memory));
        System.out.println("Done");
    }

    private static void addScreen(Scanner sc) {
        System.out.println("Enter the serial number");
        String serialNumber = sc.nextLine();
        System.out.println("Enter the manufacturer");
        String manufacturer = sc.nextLine();
        System.out.println("Enter the colour");
        String colour = sc.nextLine();
        System.out.println("Enter the screen size in inches");
        int size = sc.nextInt();
        sc.nextLine(); // Consume the newline

        partsList.add(new Screen(serialNumber, manufacturer, colour, size));
        System.out.println("Done");
    }

    private static void addAccessory(Scanner sc) {
        System.out.println("Enter the serial number");
        String serialNumber = sc.nextLine();
        System.out.println("Enter the manufacturer");
        String manufacturer = sc.nextLine();
        System.out.println("Enter the colour");
        String colour = sc.nextLine();

        partsList.add(new Accessory(serialNumber, manufacturer, colour));
        System.out.println("Done");
    }

    private static void deletePart(Scanner sc) {
        System.out.println("Enter the serial number");
        String serialNumber = sc.nextLine();

        boolean removed = partsList.removeIf(part -> part.getSerialNumber().equals(serialNumber));
        System.out.println(removed ? "Done" : "Not found");
    }

    private static void listParts() {
        for (Question1 part : partsList) {
            System.out.println(part);
        }
        System.out.println("Done");
    }
}
