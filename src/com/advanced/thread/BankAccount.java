package com.advanced.thread;

class Account {

    private double balance = 1000;

    public synchronized void deposit(double amount) {

        balance += amount;

        System.out.println(Thread.currentThread().getName()
                + " Deposited : " + amount);

        System.out.println("Balance : " + balance);

    }

    public synchronized void withdraw(double amount) {

        if (balance >= amount) {

            balance -= amount;

            System.out.println(Thread.currentThread().getName()
                    + " Withdraw : " + amount);

            System.out.println("Balance : " + balance);

        } else {

            System.out.println("Insufficient Balance");

        }

    }

}
public class BankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Account account = new Account();

	        Thread t1 = new Thread(() -> {

	            account.deposit(500);

	        }, "Thread-1");

	        Thread t2 = new Thread(() -> {

	            account.withdraw(300);

	        }, "Thread-2");

	        t1.start();
	        t2.start();

	}

}
