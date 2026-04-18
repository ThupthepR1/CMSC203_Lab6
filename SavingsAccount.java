package Lab6;

public class SavingsAccount extends BankAccount{
	private double rate = 0.025;
	private int savingsNumber = 0;
	private String accountNumber;
	
	public SavingsAccount (String name, double initialAmount) {
		super(name, initialAmount);
		this.accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}
	
	public void postInterest(){
		double monthlyInterest = (rate/12) * super.getBalance();
		super.deposit(monthlyInterest);
	}
	
	@Override
	public String getAccountNumber()
	{
		return accountNumber;
	}
	
	public SavingsAccount (SavingsAccount originalAccont, double initialAmount) {
		super(originalAccont, initialAmount);
		savingsNumber = originalAccont.savingsNumber +1;
		this.accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}
}
