public class AccountApp {

    private int balance;

    public int getAccount() {
        return balance;
    }

    public void depositAccount(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount");
        }
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid withdrawal amount");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }
            balance -= amount;

        }


    public boolean checkPassword(String mag24) {

        return mag24.equals("Mag24");
    }

    public void transferMoney(AccountApp account2, int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            account2.balance += amount;


        }
    }
        public void withdraw(int amount, String pin) {
        if(!checkPassword(pin)) {
            throw new InvalidPinException("Incorrect pin");
        }
        withdraw(amount);

        }

    public void add(AccountApp account) {

    }


}
