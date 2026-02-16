package com.example.issue.exception;

public class DuplicateIssuetException extends Exception {
	
	private static final long serialVersionUID = 1L;
	
	public DuplicateIssuetException(String message) {
		super(message);
	}
}
