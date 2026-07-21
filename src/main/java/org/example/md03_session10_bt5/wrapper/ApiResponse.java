package org.example.md03_session10_bt5.wrapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class ApiResponse<T> {
    private String status;
    private int code;
    private T data;
    private Meta meta;
}
