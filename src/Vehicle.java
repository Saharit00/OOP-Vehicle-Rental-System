
import java.util.Scanner;
import java.util.InputMismatchException;

//Abstract Class
public abstract class Vehicle implements Rentable {

    //Encapsulation
    protected String vehicleName;
    protected double rentalPrice;
    protected double deposit;
    protected int stock;
    protected int rentalDays;

    public Vehicle(String vehicleName, double rentalPrice, double deposit, int stock) {
        this.vehicleName = vehicleName;
        this.rentalPrice = rentalPrice;
        this.deposit = deposit;
        this.stock = stock;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public double getDeposit() {
        return deposit;
    }

    public int getStock() {
        return stock;
    }
    
    //Polymorphism
    @Override
    public void rent(int days) {
        if (stock > 0) {
            stock--;
            rentalDays = days;
            double totalCost = (rentalPrice * days) + deposit;
            System.out.println("You have rented a " + vehicleName + " for " + rentalDays + " day(s).");
            System.out.println("Rental cost: " + (rentalPrice * days) + " Baht. Deposit: " + deposit + " Baht.");
            System.out.println("Total cost (including deposit): " + totalCost + " Baht.");
            System.out.println("Remaining stock of " + vehicleName + ": " + stock);
        } else {
            System.out.println("Sorry, " + vehicleName + " is out of stock.");
        }
    }

    // Overloaded method (default to 1 day)
    public void rent() {
        rent(1);
    }
    
    //Polymorphism
    @Override
    public void returnVehicle() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- Vehicle Return Policy ---");
        System.out.println("1. Please return on time.");
        System.out.println("2. Fine is 50 Baht per day if returned late.");
        System.out.println("3. If more than 7 days late, we may notify authorities.");
        System.out.println("------------------------------");
        System.out.println("You rented this vehicle for " + rentalDays + " day(s).");

        // Handle invalid input for days used
        int daysUsed = 0;
        while (true) {
            try {
                System.out.print("\nEnter the number of days you actually used the vehicle: ");
                daysUsed = scanner.nextInt();

                // Check for negative input
                if (daysUsed < 0) {
                    System.out.println("Invalid input! The number of days cannot be negative.");
                    continue;
                }
                break; // Exit loop if valid input is entered
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the buffer
            }
        }

        stock++;  // Increment the stock since the vehicle is returned

        // Calculate fine for late return
        double fine = 0;
        if (daysUsed > rentalDays) {
            int lateDays = daysUsed - rentalDays;
            fine = lateDays * 50;
            System.out.println("You are " + lateDays + " day(s) late.");
            System.out.println("Fine to pay: " + fine + " Baht.");

            if (lateDays > 7) {
                System.out.println("WARNING: Overdue more than 7 days. Authorities may be notified.");
            }
        } else {
            System.out.println("Returned on time.");
        }

        // Handle damage reporting
        double damageCost = 0;

// Use try-catch to repeat until the value is obtained
        int damageChoice = 0;
        while (true) {
            try {
                System.out.println("\nIs the car damaged?");
                System.out.println("1. Yes");
                System.out.println("2. No");
                System.out.print("Enter your choice: ");
                damageChoice = scanner.nextInt();

                if (damageChoice == 1 || damageChoice == 2) {
                    break;
                } else {
                    System.out.println("Please enter 1 or 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1 or 2).");
                scanner.nextLine(); // clear input buffer
            }
        }

        // Inside the returnVehicle method
        if (damageChoice == 1) {
            String[] parts = {
                "Front Bumper - 3000 Baht",
                "Headlight - 1500 Baht",
                "Side Mirror - 1200 Baht",
                "Door - 4000 Baht",
                "Alloy Wheel - 2500 Baht",
                "Windshield - 2000 Baht"
            };
            int[] prices = {3000, 1500, 1200, 4000, 2500, 2000};
            boolean[] selected = new boolean[6]; // To track the selected parts

            boolean doneSelecting = false;
            while (!doneSelecting) {
                System.out.println("\n--- Select Damaged Parts ---");
                System.out.println("Selected parts so far:");
                for (int i = 0; i < selected.length; i++) {
                    if (selected[i]) {
                        System.out.println("- " + parts[i]);
                    }
                }
                System.out.println("Total damage so far: " + damageCost + " Baht");

                System.out.println("\nChoose a damaged part (1-6), or 7 to continue, 8 to go back:");
                for (int i = 0; i < parts.length; i++) {
                    System.out.println((i + 1) + ". " + parts[i]);
                }
                System.out.println("7. Continue");
                System.out.println("8. Back");

                int choice = -1;
                while (true) {
                    try {
                        System.out.print("Your choice: ");
                        choice = scanner.nextInt();
                        if (choice >= 1 && choice <= 8) {
                            break;
                        } else {
                            System.out.println("Please enter a number between 1-8.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number between 1-8.");
                        scanner.nextLine(); // Clear input buffer
                    }
                }

                if (choice == 7) {
                    int confirm = -1;
                    while (true) {
                        try {
                            System.out.println("\nAre you sure you're done selecting?");
                            System.out.println("1. Yes");
                            System.out.println("2. No");
                            System.out.print("Enter your choice: ");
                            confirm = scanner.nextInt();
                            if (confirm == 1) {
                                doneSelecting = true;
                                break;
                            } else if (confirm == 2) {
                                break;
                            } else {
                                System.out.println("Please enter 1 or 2.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter 1 or 2.");
                            scanner.nextLine(); // Clear input buffer
                        }
                    }
                } else if (choice == 8) {
                    // Reset selected parts and damage cost
                    selected = new boolean[6];  // Reset selection
                    damageCost = 0;  // Reset damage cost

                    // Go back to the damage question
                    System.out.println("\nIs the car damaged?");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter your choice: ");
                    while (true) {
                        try {
                            damageChoice = scanner.nextInt();
                            if (damageChoice == 1 || damageChoice == 2) {
                                break;
                            } else {
                                System.out.println("Please enter 1 or 2.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! Please enter a number (1 or 2).");
                            scanner.nextLine(); // clear input buffer
                        }
                    }
                } else {
                    int index = choice - 1;
                    if (!selected[index]) {
                        selected[index] = true;
                        damageCost += prices[index];
                        System.out.println(parts[index] + " added.");
                    } else {
                        System.out.println("\nYou already selected this part.");
                    }
                }
            }

            if (damageCost > 0) {
                System.out.println("Damage cost: " + damageCost + " Baht.");
            } else {
                System.out.println("No damage reported.");
            }
        }

        double totalDue = fine + damageCost;
        if (totalDue > 0) {
            System.out.println("\nTotal amount due (fine + damage): " + totalDue + " Baht.");
        }

        System.out.println("Return deposit: " + deposit + " Baht.");
        System.out.println("Vehicle returned successfully.");
        System.out.println("Thank you!");
    }
}
