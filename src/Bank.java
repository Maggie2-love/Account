import sun.jvm.hotspot.debugger.LongHashMap;

import java.util.ArrayList;

public class Bank {
    private final ArrayList<AccountApp> accounts = new ArrayList<>();

    public int getNumberOfAccounts() {

            return accounts.size();
    }

    public AccountApp getAccount() {

        if(accounts.isEmpty()) {
            return null;
        }
        return (AccountApp) accounts.get(accounts.size()-1);
    }

    public void addAccount(AccountApp account) {
       accounts.add(account);
    }
}
