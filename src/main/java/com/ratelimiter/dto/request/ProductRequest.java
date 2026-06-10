package com.ratelimiter.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    private String description;

    @DecimalMin(value = "0.0",
            inclusive = false,
            message = "Price must be greater than zero")
    private Double price;

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}
}