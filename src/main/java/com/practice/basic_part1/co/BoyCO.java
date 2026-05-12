package com.practice.basic_part1.co;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoyCO {

    private Long id;
    @NotBlank
    private String name;

    @NotNull
    @Min(value = 1,message = "roll number cant be -ve or zero")
    private Long rollNo;

    @NotBlank
    private String schoolName;

    @NotNull
    private Double boyMarks;
}
