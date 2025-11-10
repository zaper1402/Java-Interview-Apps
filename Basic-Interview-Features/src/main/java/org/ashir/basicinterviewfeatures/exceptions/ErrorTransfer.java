package org.ashir.basicinterviewfeatures.exceptions;

import lombok.Data;

@Data
public class ErrorTransfer {
    private Integer status;
    private String errorMessage;
    private String errorCode;

    public ErrorTransfer(BaseException be){
        this.status = be.getStatus();
        this.errorMessage = be.getErrorMessage();
        this.errorCode = be.errorCode;
    }
}
