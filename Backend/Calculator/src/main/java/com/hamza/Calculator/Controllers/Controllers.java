package com.hamza.Calculator.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hamza.Calculator.Objects.CalculationRequest;

@RestController
public class Controllers {

    @PostMapping("/calculate")
    public double calculate(@RequestBody CalculationRequest request) {
        switch (request.getOperation()) {
            case '+':
                return request.getNum1() + request.getNum2();
            case '-':
                return request.getNum1() - request.getNum2();
            case '*':
                return request.getNum1() * request.getNum2();
            case '/':
                if (request.getNum2() != 0) {
                    return request.getNum1() / request.getNum2();
                } else {
                    throw new IllegalArgumentException("Division by zero is not allowed.");
                }
            default:
                throw new IllegalArgumentException("Invalid operation. Use +, -, *, or /.");
        }
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
