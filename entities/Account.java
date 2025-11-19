package entities;

import model.exceptions.DomainException;

public class Account {
	private Integer number;
	private String  holder;
	private Double  balance;
	private Double  withDrawLimited;
	
	public Account() {	
		super();
	}
		
	public Account(Integer number, String holder, Double balance, Double withDrawLimited) {
		super();
		this.number = number;
		this.holder = holder;
		this.balance = balance;
		this.withDrawLimited = withDrawLimited;
	}
	
	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public Double getWithDrawLimited() {
		return withDrawLimited;
	}

	public void setWithDrawLimited(Double withDrawLimited) {
		this.withDrawLimited = withDrawLimited;
	}

	public void withdraw(double amount) {
		if (amount > withDrawLimited) {
			throw new DomainException("The amount exceeds withdraw limit");			
		}else if (balance < amount) {
			throw new DomainException("Not enough balance");	
		}else {
			balance -= amount;
		}		
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public String toString() {
		return "New balance: "
				+ String.format("%.2f", balance);		   
	}
}
