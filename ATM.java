import java.util.Scanner;

/**
 * A simple ATM simulation program.
 * Allows users to check balance, deposit, withdraw, and exit.
 * using while(true),switch
 */
public class ATM {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int CORRECT_PIN = 1234;
        int balance = 5000;

        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = scanner.nextInt();

        if (enteredPin != CORRECT_PIN) {
            System.out.println("Invalid PIN. Access denied.");
        } else {
            boolean exit = false;

            while (!exit) {
                // Display menu options
                System.out.println("\nChoose an option:");
                System.out.println("1) Check Balance");
                System.out.println("2) Deposit");
                System.out.println("3) Withdraw");
                System.out.println("4) Exit");
                System.out.print("Your choice: ");

                int option = scanner.nextInt();

                switch (option) {
                    case 1:
                        System.out.println("Current Balance: ₹" + balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ₹");
                        int depositAmount = scanner.nextInt();
                        if (depositAmount > 0) {
                            balance += depositAmount;
                            System.out.println("Deposit successful!");
                        } else {
                            System.out.println("Invalid deposit amount. Please enter a positive value.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ₹");
                        int withdrawAmount = scanner.nextInt();
                        if (withdrawAmount >= 100 && withdrawAmount <= balance) {
                            balance -= withdrawAmount;
                            System.out.println("Withdrawal successful!");
                        } else if (withdrawAmount < 100) {
                            System.out.println("Minimum withdrawal amount is ₹100.");
                        } else {
                            System.out.println("Insufficient balance.");
                        }
                        break;

                    case 4:
                        exit = true;
                        System.out.println("Thank you for using our ATM!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose between 1 and 4.");
                        break;
                }
            }
        }

        scanner.close();
    }
}
