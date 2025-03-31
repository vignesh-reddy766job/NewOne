package com.example.NewRegisterationPage.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.ui.Model;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class Handler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public String handlerexception(MethodArgumentNotValidException ex, Model model) {
		Map<String, String> str = new HashMap<>();
		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			str.put(error.getField(), error.getDefaultMessage());
		}
		model.addAttribute("error", str);
		return "register";
	}
}
