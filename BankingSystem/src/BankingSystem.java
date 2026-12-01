import java.math.BigDecimal;
import java.util.Scanner;

public class BankingSystem {

    AccountRepo account1 = new AccountRepo("John", new BigDecimal("1000"));
    public void displayAccount(){
        System.out.println("\nAccount Name: " + account1.getName());
        System.out.println("Balance: " + account1.getBalance());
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
                    System.out.println("Enter Amount: ");
                    amount = scan.nextBigDecimal();
                    account1.deposit(amount);
                    System.out.println("Deposit Successful!");
                }
                case 3 ->{
                    System.out.println("Enter Amount: ");
                    amount = scan.nextBigDecimal();
                    account1.withdraw(amount);
                    System.out.println("Withdraw Successful!");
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