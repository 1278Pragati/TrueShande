package com.trueshade.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShadeRequestDto {

    @NotBlank(message = "Shade name is required")
    private String name;

    private String hexCode;

    private String description;

    @NotNull(message = "Product ID is required")
    private Long productId;
}