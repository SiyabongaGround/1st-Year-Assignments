//A program for the question 3 
//Siyabonga Ground
//16 October 2024

import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Collect vehicle manufacturer
        System.out.print("Enter the vehicle manufacturer: \n");
        String carManufacturer = input.nextLine();

        // Collect vehicle owner's personal details
        System.out.print("Enter the name of the vehicle owner: \n");
        String owner = input.nextLine();

        System.out.print("Enter the owner's gender: \n");
        String ownerGender = input.nextLine();

        System.out.print("Enter the owner's programme of study: \n");
        String studyProgram = input.nextLine();

        System.out.print("Enter the owner's Institution name: \n");
        String institution = input.nextLine();

        System.out.print("Enter the owner's hobbies: \n");
        String ownerHobbies = input.nextLine();

        System.out.print("Enter the owner's age: \n");
        int ownerAge = input.nextInt();

        // Collect vehicle specifications
        System.out.print("Enter the number of cylinders in the engine: \n");
        int cylinderCount = input.nextInt();

        System.out.print("Enter the car seating capacity: \n");
        int carSeats = input.nextInt();

        System.out.print("Enter the weight of the car: \n");
        double carWeight = input.nextDouble();

        // Create a new Student instance for the car owner
        Student carOwner = new Student(owner, ownerAge, ownerGender, institution, studyProgram, 0, ownerHobbies);

        // Create a new Car instance
        Car vehicle = new Car(cylinderCount, carManufacturer, carOwner, carSeats, carWeight);

        // Display the car's information
        System.out.println(vehicle);

        input.close();
    }
}
