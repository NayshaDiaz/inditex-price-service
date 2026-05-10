package com.inditex.prices.price_service.domain.exception;

public class PriceNotFoundException extends RuntimeException {
    
	private static final long serialVersionUID = 1L;

	public PriceNotFoundException(String message) {
        super(message);
    }
}