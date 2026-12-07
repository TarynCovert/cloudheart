package com.cloudheart.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MetricRequest(
  @NotBlank String serviceId,
  @NotBlank String instanceId,
  @NotBlank String name,
  @NotNull Double value,
  @NotBlank String unit
) {}
