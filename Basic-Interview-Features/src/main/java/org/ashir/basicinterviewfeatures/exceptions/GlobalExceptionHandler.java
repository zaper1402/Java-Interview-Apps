package org.ashir.basicinterviewfeatures.exceptions;


import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(BaseException.class)
    @ResponseBody
    public ErrorTransfer handleBaseException(BaseException baseException, HttpServletResponse httpServletResponse) {
        httpServletResponse.setStatus(baseException.getStatus());
        return new ErrorTransfer(baseException);
    }
}
