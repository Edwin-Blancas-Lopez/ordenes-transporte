package com.edwin.commons.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OrderRequest(
        @NotBlank @Size(max = 200)
        String origin,

        @NotBlank @Size(max = 200)
        String destination
) {}