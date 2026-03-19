package br.com.thnocard.gof_java.handler;

import jakarta.annotation.Resource;
import org.springdoc.api.ErrorMessage;
import org.springframework.cglib.proxy.UndeclaredThrowableException;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Locale;

import static org.springframework.context.i18n.LocaleContextHolder.getLocale;

@RestControllerAdvice
public class GlobalExcepterHand extends ResponseEntityExceptionHandler {

    @Resource
    private MessageSource messageSource;
    /* private HttpHeaders headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    } */

    /* private ResponseError responseError(String message, HttpStatus statusCode) {
        ResponseError responseError = new ResponseError();
        responseError.setStatus("error");
        responseError.setError(message);
        responseError.setStatusCode(statusCode.value());
        return responseError;
    } */

    @ExceptionHandler(Exception.class)
    // private ResponseEntity<Object> handleGeneral(Exception ex, WebRequest request) {
    private ResponseEntity<Object> handleGeneral(Exception ex, Locale locale) {
        String errorCode = "error.server";
        String defaultValue = "Ocorreu um erro interno no servidor.";

        String message;
        try {
            message = messageSource.getMessage(errorCode, null, locale);
        } catch (NoSuchMessageException e) {
            message = defaultValue;
        }
        ErrorMessage errorMessage = new ErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), message);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
    }

/*    @ExceptionHandler({BusinessExcepter.class})
    private ResponseEntity<Object> handleBusinessException(BusinessExcepter ex, WebRequest request) {
        ResponseError errorD = responseError(ex.getMessage(), HttpStatus.CONFLICT);
        return handleExceptionInternal(ex, errorD, headers(), HttpStatus.CONFLICT, request);
    } */
record ErrorMessage(int status, String message){}
}