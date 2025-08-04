package FalconBank;

import java.math.BigDecimal;

public class User {
    public String password;
    public BigDecimal balance;
    public String birthday;

    public User(String password, BigDecimal balance, String birthday) {
        this.password = password;
        this.balance = balance;
        this.birthday = birthday;
    }
}
