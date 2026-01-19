package com.example.tuan10.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter

public class NotFoundExceoption extends RuntimeException {

    private String message;
    private HttpStatus httpStatus;
    private String[] params;

    public NotFoundExceoption(String message) {
        super(message);
        this.message = message;
    }

    public NotFoundExceoption(String message, HttpStatus httpstatus){
        super(message);
        this.message = message;
        this.httpStatus = httpstatus;
    }

    public NotFoundExceoption(String message, String[] params){
        super(message);
        this.message = message;
        this.params = params;
    }

    public NotFoundExceoption(String message, HttpStatus httpstatus, String[] params){
        super(message);
        this.message = message;
        this.httpStatus = httpstatus;
        this.params = params;
    }
}
