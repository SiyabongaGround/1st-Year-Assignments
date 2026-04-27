import java.util.Scanner;

public class CalculateDuration {
    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter time A:");
        String timeA = scanner.nextLine();
        System.out.println("Enter time B:");
        String timeB = scanner.nextLine();

        Time t1 = new Time(timeA);
        Time t2 = new Time(timeB);

        
        Duration duration = t2.subtract(t1);

        long minutes = duration.intValue("minute");

        System.out.println("The time " + t2.toString() + " occurs " + minutes + " minutes after the time " + t1.toString() + ".");
        
    }
}
