import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    @Test
    public void testThatBankExists() {
        Bank bank = new Bank();
        assertNotNull(bank);
    }
    @Test
    public void testBankHasZeroAccounts() {
        Bank bank = new Bank();
        assertEquals(0, bank.getNumberOfAccounts());
    }
    @Test
    public void testThatBankCanAddAnAccount() {
        Bank bank = new Bank();
        AccountApp account = new AccountApp();
        bank.addAccount(account);

        assertSame(account, bank.getAccount());
        assertEquals(1, bank.getNumberOfAccounts());

    }
    @Test
    public void testThatBankHasTwoAccountsAfterAddingTwoAccount() {
        Bank bank = new Bank();
        AccountApp account1 = new AccountApp();
        AccountApp account2 = new AccountApp();

        bank.addAccount(account1);
        bank.addAccount(account2);
        assertEquals(2, bank.getNumberOfAccounts());


    }
}
