package com.example.user.exception;

public class UnAuthorizedUser extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public UnAuthorizedUser(String message) {
		super(message);
	}

}
