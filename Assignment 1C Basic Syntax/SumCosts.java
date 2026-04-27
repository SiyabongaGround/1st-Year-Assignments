import java.util.Scanner;

public class SumCosts {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      Currency rand = new Currency("R", "ZAR", 100);
      double Sum = 0;
      
      while (true){
         System.out.println("Enter an amount or '[D]one' to print the sum and quit:");
         String answer1 = scanner.nextLine();
         
         if (answer1.equalsIgnoreCase("D") || (answer1.equalsIgnoreCase("Done"))) {
             break;
         }
         if (answer1.startsWith("R")) {
         
             String answer2 = answer1.substring(1);
             double amount = Double.parseDouble(answer2);
             Sum += amount; 
             
         } else {
                System.out.println("Input must start with 'R'.");
         }
      
     }
                   
      String result = "R" + String.format("%.2f",Sum);
      
      Money money = new Money(result, rand);
      System.out.println("Total: "+money.toString());
 
    }
}