package com.fullstack.service;
import java.util.Scanner;
public class Customerservice {

	double custAccbal=10000;
	int amount,otp,generateOTP;
	Scanner sc=new Scanner(System.in);
	
	
	public void Deposit()
	{
		System.out.println("Before Adding balaence in your account:"+custAccbal);
		
		System.out.println("Please Enter your Balence deposit");
		
		amount=sc.nextInt();
		custAccbal+=amount;
		System.out.println("\n After the Amount Adding the balence should be:"+custAccbal);
				
	}
	public void Withdrow()
	{
		System.out.println("Before Withdrow the cust account bal:"+custAccbal);
		System.out.println( "please enter amount for withdraw:");
		amount=sc.nextInt();
		if(custAccbal>amount)
		{
			custAccbal-=amount;
			System.out.println("\n after withdrawal customer balence:"+custAccbal);
		}
		else
		{
			System.out.println("Insuuficient balence");
		}
	}   
	public void transfer()
	{
		System.out.println("\n Before transfer customer Account bal:"+custAccbal);
		System.out.println("\n Plzz enter the amount for transfer:");
		amount=sc.nextInt();
		if(custAccbal>amount)
		{
			generateOTP=generateOTP();
			System.out.println("\n please Enter otp:"+generateOTP);
			otp=sc.nextInt();
			if(generateOTP==otp)
			{
				custAccbal-=amount;
				System.out.println("\n After transfer cust Acc Bal:"+custAccbal);
			}
		}
		else
		{
			System.out.println("insufficient fund");
		}
	}
	public void logout()
	{
		System.out.println("Logout Sucessfully");
		System.exit(0);
	}
	int generateOTP()
	{
		return (int) (Math.random()*9000+1000);
	}
}
