
import java.util.Scanner;

public class App {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        // Java Banking program for begginers

        // Declare variables

        
        double balance = 0;
        boolean running = true;
        int choice;

        // get and process user choice
        while (running) {
            // display menu
        System.out.println("***************");
        System.out.println("Banking Program");
        System.out.println("***************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("***************");

        System.out.println("Enter your choice: ");
        choice = scanner.nextInt();

        switch(choice) {
            case 1 -> showBalance(balance);
            case 2 -> balance = balance + deposit();
            case 3 -> balance -= withdraw(balance);
            // exit
            case 4 -> {
                System.out.println("Exiting...");
                running = false;
            }
            default -> System.out.println("Invalid choice. Please try again.");
        }
        }

        scanner.close();
    }

    // show balance
    static void showBalance(double balance) {
        // mencetak teks yg diformat. %f untuk desimal/float
        System.out.printf( "$%.2f", balance);
    }

    // deposit
    static double deposit() {
        double amount;

        System.out.println("Enter amount to deposit: ");
        amount = scanner.nextDouble();

        if(amount <= 0) {
            System.out.println("Invalid amount. Please try again.");
            return 0;
        } else {
            System.out.printf("$%.2f deposited successfully.", amount);
            return amount;
        }

        
    }

            // withdraw
            static double withdraw(double balance) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount. Please try again.");
            return 0;
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
            return 0;
        } else {
            System.out.printf("$%.2f withdrawn successfully.%n", amount);
            return amount;
        }
    }


}
