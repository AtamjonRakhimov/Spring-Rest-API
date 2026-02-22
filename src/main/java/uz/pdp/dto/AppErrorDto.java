package uz.pdp.dto;


import lombok.Getter;

import java.time.LocalDateTime;


@Getter
public class AppErrorDto {

    private final String errorMessage;
    private final String errorPath;
    private final Integer errorCode;
    private final LocalDateTime timestamp;

    public AppErrorDto(String errorMessage, String errorPath, Integer errorCode) {
        this.errorMessage = errorMessage;
        this.errorPath = errorPath;
        this.errorCode = errorCode;
        this.timestamp = LocalDateTime.now();
    }
}
