package com.example.issue.exception;

public class NoIssueFoundException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public NoIssueFoundException(String message) {
		super(message);
	}

}
