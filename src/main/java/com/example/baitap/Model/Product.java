package com.example.baitap.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {
    private int id;

    @NotBlank(message = "Ten san pham khong duoc de trong")
    private String name;

    @Length(max = 200, message = "Ten hinh anh khong qua 200 ki tu")
    private String image;

    @NotNull(message = "Gia san pham khong duoc de trong")
    @Min(value = 1, message = "Gia san pham khong duoc nho hon 1")
    @Max(value = 999999, message = "Gia san pham khong duoc lon hon 999999")
    private Long price;

    private Categories category;

}
