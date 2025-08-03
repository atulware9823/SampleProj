package com.ibank.customer;

public class Customer {
	private long custAccountNumer;
	private String password;

	public Customer(long custAccountNumer, String password) {
		super();
		this.custAccountNumer = custAccountNumer;
		this.password = password;
	}

	public long getCustAccountNumer() {
		return custAccountNumer;
	}

	public void setCustAccountNumer(long custAccountNumer) {
		this.custAccountNumer = custAccountNumer;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Customer [custAccountNumer=" + custAccountNumer + ", password=" + password + ", getCustAccountNumer()="
				+ getCustAccountNumer() + ", getPassword()=" + getPassword() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
