package com.obs.bank.dto;

public class CreditCardDto {

	private String creditCardNumber;
	private String creditCardCvv;
	private String creditCardExpiryDate;
	 
	 private String toUpiId;
	 private String toAccountNumber;
	 private Double amount;
	 private String remarks; 

	
	
	public String getCreditCardNumber() {
		return creditCardNumber;
	}
	public void setCreditCardNumber(String creditCardNumber) {
		this.creditCardNumber = creditCardNumber;
	}
	public String getCreditCardCvv() {
		return creditCardCvv;
	}
	public void setCreditCardCvv(String creditCardCvv) {
		this.creditCardCvv = creditCardCvv;
	}
	public String getCreditCardExpiryDate() {
		return creditCardExpiryDate;
	}
	public void setCreditCardExpiryDate(String creditCardExpiryDate) {
		this.creditCardExpiryDate = creditCardExpiryDate;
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
