package com.assessment1;

public class BankAccount {
	String accountHolderName;
	String accountNumber;
	double balance;

	BankAccount(String accountHolderName, String accountNumber, double balance) {
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	void deposit(double amount) {
		System.out.println();
		if (amount < 0) {
			System.out.println("deposit a valid amount");
			return;
		}
		balance += amount;
		System.out.println("Deposited " + amount + " rupees");
	}

	void withdraw(double amount) {
		System.out.println();
		if (balance < amount) {
			System.out.println("Not Enough balance!");
			return;
		}
		balance -= amount;
		System.out.println("Withdrawn " + amount + " rupees");
	}

	void display() {
		System.out.println();
		System.out.println("Account Holder: " + accountHolderName);
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Balance: " + balance);
	}

	public static void main(String[] args) {
		BankAccount user = new BankAccount("Rizin", "1234567890", 50000);
		System.out.println("Initial Balance: " + user.balance);
		user.deposit(10000);
		System.out.println("Balance after deposit: " + user.balance);
		user.withdraw(20000);
		System.out.println("Balance after withdrawal: " + user.balance);
		user.display();
	}
}