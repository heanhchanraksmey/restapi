package kh.edu.istad.stockMS.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank
        @Size(min = 2, max = 40)
        String name,

        @NotBlank
        @Size(min = 5, max = 40)
        String username,

        @NotBlank
        @Size(min = 12, max = 40)
        String password
) {
}
