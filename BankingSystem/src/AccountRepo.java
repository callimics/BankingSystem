import java.math.BigDecimal;

public class AccountRepo {

    private final String name;
    private BigDecimal balance;

    public AccountRepo(String name, BigDecimal balance){
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public void deposit(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }

        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if(amount.compareTo(balance) >= 0){
            throw new IllegalArgumentException("Insufficient funds.");
        }

        balance = balance.subtract(amount);
    }
}


