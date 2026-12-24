package com.obs.bank.dto;

public class AccountNumberDto {

	 private String fromAccountNumber; 
	 private String toUpiId;
	 private String toAccountNumber;
	 private Double amount;
	 private String remarks; 

	public String getFromAccountNumber() {
		return fromAccountNumber;
	}
	public void setFromAccountNumber(String fromAccountNumber) {
		this.fromAccountNumber = fromAccountNumber;
	}
	public String getToUpiId() {
		return toUpiId;
	}
	public void setToUpiId(String toUpiId) {
		this.toUpiId = toUpiId;
	}
	public String getToAccountNumber() {
		return toAccountNumber;
	}
	public void setToAccountNumber(String toAccountNumber) {
		this.toAccountNumber = toAccountNumber;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	 
	
}
