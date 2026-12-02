package com.jobportal.jobportal.exception;

import com.jobportal.jobportal.Dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
//    {
//        Map<String,String> errors = new HashMap<>();    //ex password:required atleast 8 characters
//
//        ex.getBindingResult().getFieldErrors().forEach(( error-> {
//            errors.put(error.getField(),error.getDefaultMessage());
//        }));
//                return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//
//    }
//
//    @ExceptionHandler(EmailAlreadyExistedException.class)
//    public ResponseEntity<String> handleEmailAlreadyExistedException(EmailAlreadyExistedException ex)
//    {
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String,String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
    {
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {

            errors.put(error.getField(), error.getDefaultMessage());

        });

        ApiResponse<Map<String,String>> response = new ApiResponse<>
                (
                        "validation failed",
                        false,
                        errors
                );

        return new ResponseEntity(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmailAlreadyExistedException.class)
    public ResponseEntity<ApiResponse<Void>> EmailAlreadyExistedException(EmailAlreadyExistedException ex)
    {
        ApiResponse<Void> response = new ApiResponse<>
                (
                       ex.getMessage(),
                        false,
                        null
                );

        return new ResponseEntity(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> InvalidCredentialsException(InvalidCredentialsException ex)
    {
        ApiResponse<Void> response = new ApiResponse<>(ex.getMessage(),false,null);

        return new ResponseEntity(response,HttpStatus.UNAUTHORIZED);  //401 UNAUTHORIZED means the request does not have valid authentication credentials.
    }

    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleJobNotFound(
            JobNotFoundException ex) {

        ApiResponse<Void> response =
                new ApiResponse<>( ex.getMessage(),false, null);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(JobAccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleJobAccessDenied(
            JobAccessDeniedException ex) {

        ApiResponse<Void> response =
                new ApiResponse<>(ex.getMessage(),false, null);

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(response);
    }
}
