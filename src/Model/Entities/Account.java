package Model.Entities;

import Exception.BussnessExceptions;

public class Account {
	private Integer number;
	private String holder;
	private Double balance;
	private Double withDrawLimit;
	
	public Account () {
		
	}

	public Account(Integer number, String holder, Double balance, Double withDrawLimit) {
		
		this.number = number;
		this.holder = holder;
		this.balance = balance;
		this.withDrawLimit = withDrawLimit;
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

	public Double getWithDrawLimit() {
		return withDrawLimit;
	}

	public void deposit (double amount) {
		this.balance += amount;
		}
	
	public void withDraw (double amount) {
		validationWithdraw (amount);
		this.balance = balance - amount;
	
	}
	private void validationWithdraw (double amount) {
		if (withDrawLimit < amount) {
			throw new BussnessExceptions ("WithDraw Error: The amount excedes withDraw limit");
			
		}
		if (amount > balance) {
			throw new BussnessExceptions ("Withdraw error: not enough balance");
	        
		}
	}
	
	@Override
	public String toString() {
		return "\nNew Balance: " 
				+ String.format("%.2f",balance);
	}
	

	
	
}
