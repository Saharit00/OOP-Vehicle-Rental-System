import java.util.*;

public class RentalSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Vehicle selectedVehicle = null;
        List<Vehicle> rentedVehicles = new ArrayList<>(); //Array
        int choice;

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        String id;
        while (true) {
            System.out.print("Enter your ID: ");
            id = scanner.nextLine();
            try {
                Integer.parseInt(id);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Please enter numbers only.");
            }
        }

        //Polymorphism
        //Polymorphic
        Vehicle car = new Car();
        Vehicle motorcycle = new Motorcycle();
        Vehicle truck = new Truck();

        while (true) {
            try {
                System.out.println("\n--Main Menu--");
                System.out.println("1. Rent");
                System.out.println("2. Return");
                System.out.println("3. Exit");
                System.out.print("Enter your choice (1-3): ");
                choice = scanner.nextInt();

                if (choice == 3) {
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                }

                if (choice < 1 || choice > 3) {
                    throw new InputMismatchException("Invalid choice! Please select 1-3.");
                }

                if (choice == 1) {
                    selectedVehicle = selectVehicle(scanner, car, motorcycle, truck);

                    if (selectedVehicle != null) {
                        int rentalDays = getValidRentalDays(scanner);

                        // แสดงผลแบบที่ขอ
                        double totalCost = selectedVehicle.getRentalPrice() * rentalDays;
                        System.out.println("You have rented a " + selectedVehicle.getVehicleName()
                                + " for " + rentalDays + " day(s).");
                        System.out.println("Rental cost: " + totalCost + " Baht.");
                        System.out.println("Deposit cost: " + selectedVehicle.deposit+ " Baht.");

                        System.out.println("\n*** Rental Rules and Regulations ***");
                        System.out.println("1. You must return the vehicle by the agreed number of days.");
                        System.out.println("2. Late returns will incur a fine.");
                        System.out.println("3. If you return the vehicle more than 7 days late, legal action will be taken (police will be notified).");
                        System.out.println("Please make sure you understand these rules before renting.\n");

                        while (true) {
                            try {
                                System.out.println("\nDo you want to proceed with renting the vehicle?");
                                System.out.println("1. Yes");
                                System.out.println("2. No");
                                System.out.print("Enter your choice (1-2): ");
                                int confirmChoice = scanner.nextInt();

                                if (confirmChoice == 1) {
                                    selectedVehicle.rent(rentalDays);
                                    rentedVehicles.add(selectedVehicle);
                                    break;
                                } else if (confirmChoice == 2) {
                                    System.out.println("Rental canceled.");
                                    break;
                                } else {
                                    System.out.println("Invalid choice! Please enter 1 or 2.");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input! Please enter 1 or 2.");
                                scanner.nextLine();
                            }
                        }
                    }
                } else if (choice == 2) {
                    if (!rentedVehicles.isEmpty()) {
                        returnVehicle(scanner, rentedVehicles);
                    } else {
                        System.out.println("You have not rented any vehicle yet.");
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    //Polymorphism
    //Polymorphic
    public static Vehicle selectVehicle(Scanner scanner, Vehicle car, Vehicle motorcycle, Vehicle truck) {
        Vehicle selectedVehicle = null;
        int vehicleChoice;
        while (true) {
            try {
                System.out.println("\n--Vehicle Selection Menu--");
                System.out.println("1. Car (500/day, " + car.getStock() + " available)");
                System.out.println("2. Motorcycle (200/day, " + motorcycle.getStock() + " available)");
                System.out.println("3. Truck (1000/day, " + truck.getStock() + " available)");
                System.out.println("4. Back");

                if (car.getStock() == 0 && motorcycle.getStock() == 0 && truck.getStock() == 0) {
                    System.out.println("\nAll vehicles are out of stock.");
                    return null;
                }

                System.out.print("Enter your choice (1-4): ");
                vehicleChoice = scanner.nextInt();

                if (vehicleChoice == 4) {
                    return null;
                }

                switch (vehicleChoice) {
                    case 1:
                        if (car.getStock() > 0) {
                            selectedVehicle = car;
                        } else {
                            System.out.println("Sorry, the Car is out of stock.");
                        }
                        break;
                    case 2:
                        if (motorcycle.getStock() > 0) {
                            selectedVehicle = motorcycle;
                        } else {
                            System.out.println("Sorry, the Motorcycle is out of stock.");
                        }
                        break;
                    case 3:
                        if (truck.getStock() > 0) {
                            selectedVehicle = truck;
                        } else {
                            System.out.println("Sorry, the Truck is out of stock.");
                        }
                        break;
                    default:
                        System.out.println("Invalid choice! Please select 1-4.");
                        continue;
                }

                if (selectedVehicle != null) {
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }

        return selectedVehicle;
    }

    public static int getValidRentalDays(Scanner scanner) {
        int rentalDays;
        while (true) {
            System.out.print("\nEnter rental days (1-30): ");
            if (scanner.hasNextInt()) {
                rentalDays = scanner.nextInt();
                if (rentalDays >= 1 && rentalDays <= 30) {
                    return rentalDays;
                } else {
                    System.out.println("Please enter a number between 1 and 30.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next();
            }
        }
    }

    public static void returnVehicle(Scanner scanner, List<Vehicle> rentedVehicles) {
        while (true) {
            System.out.println("\n--Return Vehicle--");
            for (int i = 0; i < rentedVehicles.size(); i++) {
                System.out.println((i + 1) + ". " + rentedVehicles.get(i).getVehicleName());
            }

            int backOption = rentedVehicles.size() + 1;
            System.out.println(backOption + ". Back");

            System.out.print("Enter the number of the vehicle you want to return: ");
            try {
                int returnChoice = scanner.nextInt();

                if (returnChoice == backOption) {
                    System.out.println("Returning to main menu.");
                    return;
                }

                if (returnChoice >= 1 && returnChoice <= rentedVehicles.size()) {
                    Vehicle vehicleToReturn = rentedVehicles.get(returnChoice - 1);

                    while (true) {
                        try {
                            System.out.println("\nDo you want to return this vehicle?");
                            System.out.println("1. Yes");
                            System.out.println("2. No");
                            System.out.print("Enter your choice: ");
                            int confirm = scanner.nextInt();

                            if (confirm == 1) {
                                vehicleToReturn.returnVehicle();
                                rentedVehicles.remove(vehicleToReturn);
                                return;
                            } else if (confirm == 2) {
                                System.out.println("Return canceled. Returning to main menu.");
                                return;
                            } else {
                                System.out.println("Invalid choice! Please enter 1 or 2.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! Please enter 1 or 2.");
                            scanner.nextLine();
                        }
                    }

                } else {
                    System.out.println("Invalid choice! Please enter a number between 1 and " + backOption + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // clear buffer
            }
        }
    }

}
