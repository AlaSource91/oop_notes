import java.math.BigDecimal;

public class BankAccount
{
    private BigDecimal balance;

    public BankAccount(BigDecimal initialBalance)
    {
          this.balance = initialBalance;
    }

    public BigDecimal getBalance()
    {
        return balance;
    }

    public void deposite(BigDecimal amount)
    {
        if (amount.compareTo(BigDecimal.ZERO) >= 0)
        {
            balance.add(amount);
        }
    }

    public void withDraw(BigDecimal amount)
    {
        if (amount.compareTo(BigDecimal.ZERO) >= 0 &&  amount.compareTo(balance) <= 0)
        {
            balance.subtract(amount);
        }
    }
}
