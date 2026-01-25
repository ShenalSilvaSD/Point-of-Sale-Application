package com.springbootacademy.pointofsale.advisor;


import com.springbootacademy.pointofsale.exception.DuplicateKeyException;
import com.springbootacademy.pointofsale.exception.NotFoundException;
import com.springbootacademy.pointofsale.util.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardResponse> handleNotFoundException( NotFoundException e){

        ResponseEntity<StandardResponse> response;
        response = new ResponseEntity<StandardResponse>(
                new StandardResponse(404 , "Error Occuring" , e.getMessage() + "dinu"),
                HttpStatus.OK
        ) ;
    return response;
    }



    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<StandardResponse> handleDuplicateKeyException(DuplicateKeyException e) {
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(409, "Already Exists", e.getMessage()),
                HttpStatus.CONFLICT
        );
    }
}
