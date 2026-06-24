package Aplication;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;

import Exception.BussnessExceptions;
import Model.Entities.Account;

public class Program_Bank {
	public static void main (String [] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.println("Enter Account data: ");
		System.out.print("Number: ");
		int number = sc.nextInt();
		sc.nextLine();
		System.out.print("Holder: ");
		String holder = sc.nextLine();
		System.out.print("Inicial Balance: ");
		double balance = sc.nextDouble();
		System.out.print("WithDraw Limit: ");
		double withDrawLimit = sc.nextDouble();
		System.out.println();
		Account account = new Account(number, holder, balance, withDrawLimit);
		
		System.out.print("Enter amount for withDraw: ");
		double amount = sc.nextDouble();
		
		
		try {
		account.withDraw(amount);
		System.out.println("Update: " + account);
		}
		catch (BussnessExceptions e){
			System.out.println(e.getMessage());
		}
		
		sc.close();
	}
}
