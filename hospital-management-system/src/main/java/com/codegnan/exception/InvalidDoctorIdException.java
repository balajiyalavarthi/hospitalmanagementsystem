package com.codegnan.exception;

public class InvalidDoctorIdException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidDoctorIdException() {
		// TODO Auto-generated constructor stub
	}

	public InvalidDoctorIdException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public InvalidDoctorIdException(Throwable cause) {
		super(cause);
	}

	public InvalidDoctorIdException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidDoctorIdException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		// TODO Auto-generated constructor stub
	}

}
