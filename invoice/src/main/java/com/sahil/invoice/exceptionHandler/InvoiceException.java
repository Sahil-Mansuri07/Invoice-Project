package com.sahil.invoice.exceptionHandler;

public class InvoiceException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 8L;

	public InvoiceException(String message) {
        super(message);
    }
}