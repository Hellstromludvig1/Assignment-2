import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main (String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        //Creating a Flight object with 12 seats
        Flight flight1 = new Flight(12);
        //Menu-driven interface for user interaction
         while (true) {
            System.out.println("\n--- Flight Menu ---");
            System.out.println("1. Add passenger");
            System.out.println("2. Remove passenger");
            System.out.println("3. Switch seats");
            System.out.println("4. Rename passenger");
            System.out.println("5. Count passengers");
            System.out.println("6. Show seating");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
        try {
            int choice = scanner1.nextInt();    
            scanner1.nextLine();   
        //creating user choice switch case              
                switch (choice) {
                case 1:
                    System.out.print("Enter passenger name: ");
                    String name = scanner1.nextLine();
                    System.out.print("Enter passenger age: ");
                    int age = scanner1.nextInt();
                    flight1.insertPassenger(name, age);
                    break;
                case 2:
                    System.out.print("Enter seat number to remove passenger from: ");
                    int seatNumber = scanner1.nextInt();
                    flight1.removePassenger(seatNumber);
                    break;
                case 3:
                    System.out.print("Enter first seat number to switch: ");
                    int seatNum1 = scanner1.nextInt();
                    System.out.print("Enter second seat number to switch: ");
                    int seatNum2 = scanner1.nextInt();
                    flight1.switchSeats(seatNum1, seatNum2);
                    break;
                case 4:
                    System.out.println("Rename passenger");
                    System.out.print("Enter seat number of passenger to rename: ");
                    int seatNum = scanner1.nextInt();
                    scanner1.nextLine(); // clear buffer
                    System.out.print("Enter new name: ");
                    String newName = scanner1.nextLine();
                    flight1.reNamePassenger(seatNum, newName);
                    break;
                case 5:
                    System.out.println("Count passengers");
                    int count = flight1.countPassengers();
                    System.out.println("Total passengers: " + count);
                    break;
                case 6:
                    flight1.showSeating();
                    break;    
                case 7:
                //Adding an option to exit the program
                    System.out.println("Exiting...");
                    scanner1.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid choice.");
                scanner1.nextLine(); // clear bad input      
            }
        }
    }
}
