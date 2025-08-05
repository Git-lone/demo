package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author Zhang Junlong
 * @date 2025/8/5
 * @description
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result implements Serializable {

    private Integer code;

    private String message;

    private Object data;

    public static Result ok(Object data) {
        Result result = new Result();
        result.setCode(200);
        result.setMessage("<UNK>");
        result.setData(data);
        return result;
    }

}
