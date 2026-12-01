import java.math.BigDecimal;

public class AccountRepo {

    private final String name;
    private BigDecimal balance;
    private String pin;

    public AccountRepo(String name, BigDecimal balance, String pin){
        if(balance == null || balance.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Balance must be greater than 0.");
        }
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }

    public String getName(){
        return name;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public boolean verifyPin(String input){
        return input != null && input.equals(this.pin);
    }

    public void deposit(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("Amount must be greater than 0.");
            return;
        }

        balance = balance.add(amount);
        System.out.println("Deposit Successful!");
    }

    public void withdraw(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){ 
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if(amount.compareTo(balance) > 0){
            throw new IllegalArgumentException("Insufficient funds.");
        }

        balance = balance.subtract(amount);
        System.out.println("Withdraw Successful!");
    }
}


