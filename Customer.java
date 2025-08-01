import java.util.ArrayList;

public class Customer {
	private String name;
	private String userID;
	private String password;
	private ArrayList<BankAccount> accounts;

	public Customer(String name, String userID, String password) {
		this.name = name;
		this.userID = userID;
		this.password = password;
		this.accounts = new ArrayList<>();
	}

	public void addAccount(BankAccount account) {
		accounts.add(account);
	}

	public BankAccount getAccount(String accountNumber) {
		for (BankAccount account : accounts) {
			if (accountNumber.equals(account.getAccountNumber())) {
				return account;
			}
		}
		return null;
	}

	public boolean login(String userID, String password) {
		return this.userID.equals(userID) && this.password.equals(password);
	}

	 public String getName() {
        return name;
    }
}