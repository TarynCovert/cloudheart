package com.cloudheart.api.dto;

import com.cloudheart.model.ComparisonOperator;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import com.cloudheart.model.AlertSeverity;

public record CreateAlertRuleRequest(
    @NotBlank String serviceId,
    @NotBlank String metricName,
    @NotNull Double threshold,
    @NotNull ComparisonOperator operator,
    @NotNull AlertSeverity severity,
    @NotNull Boolean enabled
) {}

