package com.nitish.bankingsystem.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
		LocalDateTime timestamp,
		int status,
		String error,
		String message
		) {
}
