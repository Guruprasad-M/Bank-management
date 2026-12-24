package com.obs.bank.dto;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for account deletion")
public class DeletionRequestDto {

    @Schema(description = "Reason for deleting the account", example = "I want to close my account.")
    private String reason;

    public String getReason() 
    { 
    	return reason; 
    }
    public void setReason(String reason) 
    { 
    	this.reason = reason; 
    }
    
    
}

