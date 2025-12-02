package com.example.JwtSecurityProject.Exception;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorMessage {

    private String message;
    private int code;
    private String status;
    private LocalDateTime time;
    private String path;

}
