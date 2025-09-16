package com.example.demo.StandardResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StandardResponse {
    private String Status;
    private String Message;
    private Object Data;
    private int StatusCode;

}
