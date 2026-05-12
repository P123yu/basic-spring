package com.practice.basic_part1.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseUtil<T> {
    private int status;
    private String message;
    private T data;
    private String error;
}
