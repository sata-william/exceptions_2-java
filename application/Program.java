package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;
import model.exceptions.DomainException;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter account data");
		System.out.print("Number: ");
		int number = sc.nextInt();
		System.out.print("Holder: ");
		sc.nextLine();
		String holder = sc.nextLine();
		
		System.out.print("Initial balance: ");
		double initialDeposit = sc.nextDouble();
		System.out.print("Withdraw limit: ");
		double withdrawLimit = sc.nextDouble();
		
		Account account = new Account(number, holder, initialDeposit, withdrawLimit);
		
		try {
			System.out.print("Enter amount for withdraw: ");
			double withdraw = sc.nextDouble();			
			account.withdraw(withdraw);		
			System.out.println(account);	
		}catch (DomainException e) {
			// TODO: handle exception
			System.out.println("Withdraw error: " + e.getMessage());	
		}
		catch (RuntimeException e) {
			// TODO: handle exception
			System.out.println("Unexpected error");
		}			
		sc.close();
	}
}
