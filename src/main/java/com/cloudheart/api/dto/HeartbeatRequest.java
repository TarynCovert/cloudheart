package com.cloudheart.api.dto;

import jakarta.validation.constraints.NotBlank;

public record HeartbeatRequest (
  @NotBlank String serviceId,
  @NotBlank String instanceId
) {}



