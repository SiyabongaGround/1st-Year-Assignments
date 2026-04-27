import java.util.Scanner;
/**
 * The CarParkSim class contains the main car park simulation method.
 * It creates and manipulates the main objects, and handles user I/O.
 *
 * @author Stephan Jamieson and Siyabonga Ground
 * @version 14/7/2019
 */
public class CarParkSim {

    public static void main(final String[] args) {
        final Scanner keyboard = new Scanner(System.in);
        Register register = new Register();
        Time currentTime = new Time("00:00:00");
        Clock newClock = new Clock(currentTime);

        System.out.println("Car Park Simulator");
        System.out.println("The current time is " + newClock.examine() + ".");

        System.out.println("Commands: advance {minutes}, arrive, depart, quit.");
        System.out.print(">");

        String input = keyboard.next().toLowerCase();

        while (!input.equals("quit")) {
            if (input.equals("advance")) {
                 
                //advance the clock, print the current time.
                Duration duration = new Duration("minute", keyboard.nextInt()); 
                newClock.advance(duration);
                System.out.println("The current time is " + newClock.examine() + ".");
            } 
            else if (input.equals("arrive")) {
                //handle ticket arrival
                String id = UIDGenerator.makeUID();
                Ticket ticket = new Ticket(newClock.examine(), id);
                register.add(ticket);
                System.out.printf("Ticket issued: %s.%n", ticket.toString());
            } 
            else if (input.equals("depart")) {
                //handle ticket departure
                String ticketID = keyboard.next();

                if (register.contains(ticketID)) {
                    System.out.println("Ticket details: " + register.retrieve(ticketID) + ".");
                    System.out.println("Current time: " + newClock.examine() + ".");
                    System.out.println("Duration of stay: " + Duration.format(register.retrieve(ticketID).age(newClock.examine()), TimeUnit.MINUTE) + ".");
                } 
                else {
                    System.out.println("Invalid ticket ID.");
                }
            } 
            else {
                System.out.println("That command is not recognised.");
                System.out.println("Commands: advance <minutes>, arrive, depart, quit.");
            }

            System.out.print(">");
            input = keyboard.next().toLowerCase();
        }

        System.out.println("Goodbye.");
    }
}
