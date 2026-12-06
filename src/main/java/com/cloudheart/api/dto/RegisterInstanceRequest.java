package com.cloudheart.api.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterInstanceRequest (
  @NotBlank String hostname
) {}
