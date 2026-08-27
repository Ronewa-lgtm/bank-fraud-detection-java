import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public boolean createAccount(Account account) {

        for (Account existing : accounts) {

            if (existing.getAccountNumber()
                    .equals(account.getAccountNumber())) {

                return false;
            }
        }

        accounts.add(account);

        return true;
    }

    public Account login(String accountNumber,
                         String password) {

        for (Account account : accounts) {

            if (account.getAccountNumber()
                    .equals(accountNumber)
                    &&
                account.getPassword()
                    .equals(password)) {

                return account;
            }
        }

        return null;
    }

    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber()
                    .equals(accountNumber)) {

                return account;
            }
        }

        return null;
    }

}