package com.mmcoe.bank;

public class TestAccount {
	
	public static void main(String[] args) {
		
		Accounts account=new Accounts(2000);
		System.out.println(account);
		
		try {
			account.withdraw(130000.00);
		} catch (BalanceException e) {
			// TODO Auto-generated catch block
			System.out.println(e);
		}
		
		
	}

}
