package com.trueshade.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Category is required (e.g., Lipstick, Lip Gloss)")
    private String category;

    private String description;

    @NotNull(message = "Brand ID is required")
    private Long brandId;
    // Notice we only ask for the ID of the parent brand, not the whole brand object!
}