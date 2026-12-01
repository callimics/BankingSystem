import java.math.BigDecimal;
import java.util.Scanner;

public class BankingSystem {

    AccountRepo account1 = new AccountRepo("John", new BigDecimal("1000"), "3341");

    public void displayAccount(){
        System.out.println("\nAccount Name: " + account1.getName());
        System.out.println("Balance: " + account1.getBalance());
    }

    private boolean isPinAuthorized(Scanner scan) {
    System.out.print("Enter PIN: ");
    String enteredPin = scan.next();
    if (!account1.verifyPin(enteredPin)) {
        System.out.println("Invalid PIN. Transaction cancelled. Returning to main menu...");
        return false;
    }
    return true;
    }

    public void run(){
        Scanner scan = new Scanner(System.in);
        boolean running = true;
        while (running){
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = scan.nextInt();
            BigDecimal amount;

            switch (choice){
                case 1 ->
                    displayAccount();
                
                case 2 ->{
                    System.out.print("Enter Amount: ");
                    if (!scan.hasNextBigDecimal()) {
                        System.out.println("Invalid input. Returning to main menu...");
                        scan.next();
                        continue;
                    }

                    amount = scan.nextBigDecimal();
                    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                        System.out.println("Amount must be greater than 0. Returning to main menu...");
                        continue;
                    }

                    if(!isPinAuthorized(scan)){
                        continue;
                    }

                    account1.deposit(amount);
                }
                case 3 ->{
                    System.out.print("Enter Amount: ");
                    if (!scan.hasNextBigDecimal()) {
                        System.out.println("Invalid input. Returning to main menu...");
                        scan.next();
                        continue;
                    }

                    amount = scan.nextBigDecimal();
                    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                        System.out.println("Amount must be greater than 0. Returning to main menu...");
                        continue;
                    }
                    if (amount.compareTo(account1.getBalance()) > 0) {
                        System.out.println("Insufficient balance (" + account1.getBalance() + "). Returning to main menu...");
                        continue;
                    }

                    if(!isPinAuthorized(scan)){
                        continue;
                    }

                    account1.withdraw(amount);
                }
                case 4 ->{
                    System.out.println("Exiting..");
                    scan.close();
                    running = false;
                }
                default ->{
                    System.out.println("Invalid choice. Choose between 1 - 4");
                }

            }
        }
    }

    public static void main(String[] args) {    

        BankingSystem bank = new BankingSystem();
        bank.run();

    }
}