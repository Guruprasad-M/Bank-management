package com.obs.bank.dto;

public class DebitCardDto {

	private String debitCardNumber;
	private String debitCardCvv;
	private String debitCardExpiryDate;
	 
	 private String toUpiId;
	 private String toAccountNumber;
	 private Double amount;
	 private String remarks; 

	
	
	public String getDebitCardNumber() {
		return debitCardNumber;
	}
	public void setDebitCardNumber(String debitCardNumber) {
		this.debitCardNumber = debitCardNumber;
	}
	public String getDebitCardCvv() {
		return debitCardCvv;
	}
	public void setDebitCardCvv(String debitCardCvv) {
		this.debitCardCvv = debitCardCvv;
	}
	public String getDebitCardExpiryDate() {
		return debitCardExpiryDate;
	}
	public void setDebitCardExpiryDate(String debitCardExpiryDate) {
		this.debitCardExpiryDate = debitCardExpiryDate;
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
