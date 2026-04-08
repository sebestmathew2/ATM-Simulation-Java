import java.util.Scanner;

class BankATM {
    private double accountBalance = 1000.0;  // Starting balance
    private int securityPin = 1234;          // Default PIN

    Scanner input = new Scanner(System.in);

    // Method to run ATM system
    public void runATM() {
        System.out.println("==== ATM MACHINE ====");

        System.out.print("Please enter your PIN: ");
        int userPin = input.nextInt();

        if (userPin == securityPin) {
            int option;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. View Balance");
                System.out.println("2. Add Money");
                System.out.println("3. Take Money");
                System.out.println("4. Quit");
                System.out.print("Select an option: ");

                option = input.nextInt();

                switch (option) {
                    case 1:
                        displayBalance();
                        break;

                    case 2:
                        addFunds();
                        break;

                    case 3:
                        takeFunds();
                        break;

                    case 4:
                        System.out.println("Thank you for using the ATM!");
                        break;

                    default:
                        System.out.println("Please choose a valid option.");
                }

            } while (option != 4);

        } else {
            System.out.println("Access denied! Incorrect PIN.");
        }
    }

    // Method to show balance
    private void displayBalance() {
        System.out.println("Available Balance: " + accountBalance);
    }

    // Method to deposit money
    private void addFunds() {
        System.out.print("Enter amount to add: ");
        double money = input.nextDouble();

        if (money > 0) {
            accountBalance += money;
            System.out.println("Amount added successfully!");
        } else {
            System.out.println("Invalid input amount.");
        }
    }

    // Method to withdraw money
    private void takeFunds() {
        System.out.print("Enter amount to withdraw: ");
        double money = input.nextDouble();

        if (money > 0 && money <= accountBalance) {
            accountBalance -= money;
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Transaction failed! Check balance or amount.");
        }
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        BankATM machine = new BankATM();
        machine.runATM();
    }
}