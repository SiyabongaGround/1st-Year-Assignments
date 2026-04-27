//A program creates the Register, Clock and TariffTable objects, and handles user input/output.
//Siyabonga Ground
//30 August 2024

import java.util.Scanner;

public class CarParkSim {
    
    private CarParkSim() {}

    public static void main(final String[] args) {
        initializeCarParkSimulation();
    }

    private static void initializeCarParkSimulation() {
        //create currency, time periods, and tariffs
        Currency rand = new Currency("R", "ZAR", 100);
        TariffTable tariffTable = createTariffTable(rand);

        //create clock, register, and input handling
        Scanner keyboard = new Scanner(System.in);
        Clock clock = new Clock(new Time("00:00:00"));
        Register register = new Register();

        displayWelcomeMessage(clock);

        String input;
        do {
            System.out.print(">");
            input = keyboard.next().toLowerCase();

            switch (input) {
                case "advance":
                    handleAdvanceCommand(keyboard, clock);
                    break;
                case "arrive":
                    handleArriveCommand(clock, register);
                    break;
                case "depart":
                    handleDepartCommand(keyboard, clock, register, tariffTable);
                    break;
                case "tariffs":
                    System.out.println(tariffTable);
                    break;
                case "quit":
                    break;
                default:
                    System.out.println("That command is not recognized.");
                    displayCommands();
                    break;
            }
        } while (!input.equals("quit"));

        System.out.println("Goodbye.");
    }

    private static TariffTable createTariffTable(Currency rand) {
        TimePeriod[] timePeriods = new TimePeriod[]{
            new TimePeriod(new Duration("minutes", 0), new Duration("minutes", 30)),
            new TimePeriod(new Duration("minutes", 30), new Duration("hour", 1)),
            new TimePeriod(new Duration("hour", 1), new Duration("hour", 3)),
            new TimePeriod(new Duration("hour", 3), new Duration("hour", 4)),
            new TimePeriod(new Duration("hour", 4), new Duration("hour", 5)),
            new TimePeriod(new Duration("hour", 5), new Duration("hour", 6)),
            new TimePeriod(new Duration("hour", 6), new Duration("hour", 8)),
            new TimePeriod(new Duration("hour", 8), new Duration("hour", 10)),
            new TimePeriod(new Duration("hour", 10), new Duration("hour", 12)),
            new TimePeriod(new Duration("hour", 12), new Duration("day", 1))
        };

        Money[] tariffs = new Money[]{
            new Money("R10", rand), new Money("R15", rand), new Money("R20", rand),
            new Money("R30", rand), new Money("R40", rand), new Money("R50", rand),
            new Money("R60", rand), new Money("R70", rand), new Money("R90", rand),
            new Money("R100", rand)
        };

        TariffTable tariffTable = new TariffTable(10);
        for (int i = 0; i < timePeriods.length; i++) {
            tariffTable.addTariff(timePeriods[i], tariffs[i]);
        }

        return tariffTable;
    }

    private static void displayWelcomeMessage(Clock clock) {
        System.out.println("Car Park Simulator");
        System.out.printf("The current time is %s.\n", clock.examine());
        displayCommands();
    }

    private static void displayCommands() {
        System.out.println("Commands: tariffs, advance {minutes}, arrive, depart, quit.");
    }

    private static void handleAdvanceCommand(Scanner keyboard, Clock clock) {
        clock.advance(new Duration("minute", keyboard.nextInt()));
        System.out.printf("The current time is %s.\n", clock.examine());
    }

    private static void handleArriveCommand(Clock clock, Register register) {
        Ticket ticket = new Ticket(clock.examine());
        register.add(ticket);
        System.out.printf("Ticket issued: %s.\n", ticket);
    }

    private static void handleDepartCommand(Scanner keyboard, Clock clock, Register register, TariffTable tariffTable) {
        String id = keyboard.next();
        if (!register.contains(id)) {
            System.out.println("Invalid ticket ID.");
            return;
        }

        Ticket ticket = register.retrieve(id);
        System.out.printf("Ticket details: %s.\n", ticket);
        System.out.printf("Current time: %s.\n", clock.examine());

        Duration durationOfStay = ticket.age(clock.examine());
        System.out.printf("Duration of stay: %s.\n", Duration.format(durationOfStay, TimeUnit.MINUTE));
        System.out.println("Cost of stay : " + tariffTable.getTariff(durationOfStay) + ".");
    }
}
