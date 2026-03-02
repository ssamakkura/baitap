package com.example.baitap.Model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Categories {
    private int id;
    @NotBlank(message = "Ten danh muc khong duoc de trong")
    private String name;
}
