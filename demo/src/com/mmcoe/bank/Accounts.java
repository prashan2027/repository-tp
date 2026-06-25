package com.mmcoe.bank;

public class Accounts {
	private double balance;
	private double overdraft;
	
	public Accounts() {
		
	}
	
	public Accounts(double balance) {
		this.balance=balance;
		this.overdraft=10000;
	}
	
	public void deposit(double amount) {
		if(overdraft==10000) {
			this.balance+=amount;
		}else{
			double f=10000-overdraft;
			
			if(f>=amount) {
				overdraft+=amount;
			}else {
				double d=amount-f;
				
				balance+=d;
			}
			
		}
		
	}
	
	public void withdraw(double amount) throws BalanceException {
		
           if(amount<=(balance+overdraft)) {
        	   
        	   overdraft-=amount;
        	   overdraft+=balance;
        	   balance=overdraft-10000;
        	   
           }else {
        	   throw new BalanceException("Balance is not sufficent");
           }
		
	}
	

}
