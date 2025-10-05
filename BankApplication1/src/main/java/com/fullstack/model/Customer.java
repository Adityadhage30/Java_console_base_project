package com.fullstack.model;

public class Customer {
	private long custAccountNumber;
	private String custPasswordNumber;

	public Customer(long custAccountNumber, String custPasswordNumber) {
		super();
		this.custAccountNumber = custAccountNumber;
		this.custPasswordNumber = custPasswordNumber;

	}

	public long getcustAccountNumber() {
		return custAccountNumber;
	}

	public void setcustAccountNumber(long custAccountNumber) {
		this.custAccountNumber = custAccountNumber;
	}

	public String getcustPasswordNumber() {
		return custPasswordNumber;

	}

	public void setcustPasswordNumber(String custPasswordNumber) {
		this.custPasswordNumber = custPasswordNumber;
	}

	@Override
	public String toString() {
		return "Customer [custAccountNumber=" + custAccountNumber + ", custPasswordNumber=" + custPasswordNumber + "]";
	}
}
