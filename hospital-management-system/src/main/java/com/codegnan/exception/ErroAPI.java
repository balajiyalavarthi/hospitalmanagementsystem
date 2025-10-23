package com.codegnan.exception;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ErroAPI {

	private String message;
	private String status;
	private String error;
	private LocalDateTime localDateTime;
}
