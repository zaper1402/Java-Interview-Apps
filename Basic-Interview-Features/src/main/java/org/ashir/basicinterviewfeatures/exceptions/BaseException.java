package org.ashir.basicinterviewfeatures.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BaseException extends RuntimeException {
    Integer status;
    String errorMessage;
    String errorCode;
}
