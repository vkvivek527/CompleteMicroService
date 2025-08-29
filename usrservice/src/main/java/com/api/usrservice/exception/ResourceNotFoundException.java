package com.api.usrservice.exception;

public class ResourceNotFoundException extends RuntimeException{
	
	public ResourceNotFoundException(String er) {
		super(er);
	}
	
	public ResourceNotFoundException() {
		super("Resource not found !!!");
	}
	

}
