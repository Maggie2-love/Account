import javax.swing.JOptionPane;
import java.util.Scanner;

public class Main {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new AccountApp());
        AccountApp account = bank.getAccount();

        while (true) {
            print("\nATM Menu");
            print("1. Check balance");
            print("2. Deposit money");
            print("3. Withdraw money");
            print("4. Exit");

            String choice = input("Choose an option: ");
            if (choice == null) {
                return;
            }

            switch (choice) {
                case "1":
                    checkBalance(account);
                    break;
                case "2":
                    depositMoney(account);
                    break;
                case "3":
                    withdrawMoney(account);
                    break;
                case "4":
                    print("Goodbye.");
                    return;
                default:
                    print("Choose a number from 1 to 4.");
            }
        }
    }

    private static void checkBalance(AccountApp account) {
        print("Your balance is " + account.getAccount());
    }

    private static void depositMoney(AccountApp account) {
        int amount = readAmount("How much do you want to deposit? ");

        if (amount > 0) {
            account.depositAccount(amount);
            checkBalance(account);
        }
    }

    private static void withdrawMoney(AccountApp account) {
        int amount = readAmount("How much do you want to withdraw? ");

        if (amount <= 0) {
            return;
        }

        if (amount > account.getAccount()) {
            print("Insufficient balance.");
            return;
        }

        account.withdraw(amount);
        checkBalance(account);
    }

    private static int readAmount(String message) {
        String answer = input(message);

        try {
            int amount = Integer.parseInt(answer);

            if (amount > 0) {
                return amount;
            }
        } catch (NumberFormatException exception) {

        }

        print("Enter a whole number greater than zero.");
        return 0;
    }

    private static void print(String message) {
       JOptionPane.showMessageDialog(null, message);
    }

    private static String input(String message) {
        System.out.print(message);
        return keyboard.nextLine().trim();
    }
}




