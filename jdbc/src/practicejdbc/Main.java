package practicejdbc;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Hotel> details = new ArrayList<>();

        System.out.println("Hotel Details Displaying Site");

        int choice = 0;

        while (choice != 4) {
            System.out.println("\nMenu:");
            System.out.println("1. Enter the hotel details");
            System.out.println("2. Display all details using ArrayList format");
            System.out.println("3. Display each hotel using for-each loop");
            System.out.println("4. Terminate the program");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scan.nextLine()); // safer input
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter details in format:");
                    System.out.println("name,ownername,noofemp,firstdish,seconddish,profit,loss");
                    String input = scan.nextLine();
                    String[] data = input.split(",");
                    if (data.length != 7) {
                        System.out.println("Invalid input format. Please enter exactly 7 values separated by commas.");
                        break;
                    }

                    try {
                        String name = data[0].trim();
                        String owner = data[1].trim();
                        int empCount = Integer.parseInt(data[2].trim());
                        String dish1 = data[3].trim();
                        String dish2 = data[4].trim();
                        int profit = Integer.parseInt(data[5].trim());
                        int loss = Integer.parseInt(data[6].trim());

                        details.add(new Hotel(name, owner, empCount, dish1, dish2, profit, loss));
                        System.out.println("Hotel details added successfully.");
                    } catch (Exception e) {
                        System.out.println("Error parsing input. Make sure numbers are valid.");
                    }
                    break;

                case 2:
                    if (details.isEmpty()) {
                        System.out.println("No details to show.");
                    } else {
                        System.out.println("Raw ArrayList Output:");
                        System.out.println(details); // will call toString() of Hotel
                    }
                    break;

                case 3:
                    if (details.isEmpty()) {
                        System.out.println("No details to show.");
                    } else {
                        System.out.println("Formatted Hotel Details:");
                        for (Hotel h : details) {
                            System.out.println("----------");
                            System.out.println(h); // calls toString()
                        }
                    }
                    break;

                case 4:
                    System.out.println("Program terminated. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
