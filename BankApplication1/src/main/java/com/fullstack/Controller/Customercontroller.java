package com.fullstack.Controller;

import java.util.Scanner;
import com.fullstack.model.Customer;
import com.fullstack.service.Customerservice;

public class Customercontroller {

	public static void main(String args[]) {
		Customerservice service = new Customerservice();
		Customer customer = new Customer(12345, "Pass");
		Scanner sc = new Scanner(System.in);

		
		boolean flag = false;
		do {
			System.out.println("\n please Enter your Acccount number & password");
			long accNumber = sc.nextLong();
			String accPassword = sc.next();
			if (customer.getcustAccountNumber() == accNumber && customer.getcustPasswordNumber().equals(accPassword)) {
				System.out.println("Welcome to Bank Of Maharastra");
				flag = false;
			} else {
				System.out.println("Invalid Crediants ! Please try again");
				flag = true;
			}
		} while (flag);
		do {
			System.out.println("\n Enter your choice:\n 1.deposit \n 2.Withdraw \n 3.transfer \n 4.logout");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				service.Deposit();
				break;

			case 2:
				service.Withdrow();

				break;
			case 3:
				service.transfer();
				break;
			case 4:
				service.logout();
				break;
			default:
				System.out.println("Invalid choice:");
				break;
			}
		} while (true);
	}
}