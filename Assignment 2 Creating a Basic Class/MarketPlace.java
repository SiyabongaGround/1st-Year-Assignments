import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * See Assignment II Question II
 *
 * @author Stephan Jamieson
 * @version 26/7/2019
 */
public class MarketPlace {

    private MarketPlace() {}

    private final static Currency RAND = new Currency("R", "ZAR", 100);

    // Create an instance of Seller with attributes ID, name, location, product, 
    // unit_price and number_of_units
    private static Seller makeSeller(final String data) {
        final Scanner scanner = new Scanner(data.trim());
        scanner.useDelimiter("\\s*,\\s*");

        final Seller seller = new Seller();

        seller.ID = scanner.next();
        seller.Name = scanner.next();
        seller.Location = scanner.next();
        seller.Product = scanner.next();
        seller.unit_price = new Money(scanner.next(), RAND);
        seller.number_of_units = scanner.nextInt();

        return seller;
    }

    // Read the contents of CSV file into an array.
    // See the Appendix on page 4 of the Assignment sheet.
    private static Seller[] parseFile(final String fileName) throws FileNotFoundException {
        final Scanner inFile = new Scanner(new File(fileName));
        Seller[] sellers = null;

        if (inFile.hasNextLine()) {
            sellers = new Seller[Integer.parseInt(inFile.nextLine().trim())];
            for (int index = 0; index < sellers.length; index++) {
                sellers[index] = makeSeller(inFile.nextLine());
            }
        }
        inFile.close();
        return sellers;
    }

    public static void main(final String[] args) {
        final Scanner inKey = new Scanner(System.in);
        System.out.println("Enter the name of a \"Comma Separated Values\" (CSV) file:");
        
        //use the try and catch method to account for errors
        try {
            final Seller[] sellers = parseFile(inKey.nextLine());

            //check if the file exists in the folder
            if (sellers == null || sellers.length == 0) {
                System.out.println("The file contains no seller data.");
            } else {
                //prompt the user to enter the product, number of unit and mximum price
                System.out.println("Enter the name of a product:");
                String product = inKey.nextLine();
                System.out.println("Enter the number of units required:");
                int numberOfUnits = inKey.nextInt();
                inKey.nextLine();
                System.out.println("Enter the maximum unit price:");
                String maxPrice = inKey.nextLine();

                final Money money = new Money(maxPrice, RAND);

                boolean located = false;
                int i = 0;
                
                //Iterate through the array to find sellers matching the users entered specifications.
                while (i < sellers.length) {
                    Seller seller = sellers[i];
                    if (seller.Product.equalsIgnoreCase(product) &&
                        seller.number_of_units >= numberOfUnits &&
                        seller.unit_price.compareTo(money) <= 0) {
                        System.out.printf("%s : %s in %s has %d %s for %s each.\n",
                                seller.ID, seller.Name, seller.Location,
                                seller.number_of_units, seller.Product, seller.unit_price);
                        located = true;
                    }
                    i++;
                }
                if (!located) {
                    System.out.println("None found.");
                }
            }
        //Message to be displayed if the file the user entered is not in the folder.
        } catch (FileNotFoundException e) {
            System.out.println("The file contains no seller data.");
        }
    }
}
