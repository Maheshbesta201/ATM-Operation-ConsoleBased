package Atm;

public class Main {
	private double balance;
	private double withdrawamount;
	private double depositrawamount;
	public Main() {
		
	}
	public Main(double balance, double withdrawamount, double depositrawamount) {
		super();
		this.balance = balance;
		this.withdrawamount = withdrawamount;
		this.depositrawamount = depositrawamount;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getWithdrawamount() {
		return withdrawamount;
	}
	public void setWithdrawamount(double withdrawamount) {
		this.withdrawamount = withdrawamount;
	}
	public double getDepositrawamount() {
		return depositrawamount;
	}
	public void setDepositrawamount(double depositrawamount) {
		this.depositrawamount = depositrawamount;
	}
	@Override
	public String toString() {
		return "Main [balance=" + balance + ", withdrawamount=" + withdrawamount
				+ ", depositrawamount=" + depositrawamount + "]";
	}
	


}
