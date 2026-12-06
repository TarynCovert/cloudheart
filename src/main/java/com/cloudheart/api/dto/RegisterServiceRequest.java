package com.cloudheart.api.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterServiceRequest (
  @NotBlank String name,
  @NotBlank String description,
  @NotBlank String environment,
  @NotBlank String region
) {}
