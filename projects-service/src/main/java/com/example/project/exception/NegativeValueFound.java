package com.example.project.exception;

public class NegativeValueFound extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public NegativeValueFound(String message) {
		super(message);
	}
}
