package pe.donemiliano.system.shared.exception.exceptions;

import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {

    private String message;

    public BaseException(String message) {
        this.message = message;
        super(message);
    }
}
