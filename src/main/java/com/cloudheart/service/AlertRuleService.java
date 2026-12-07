package com.cloudheart.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.cloudheart.model.AlertRule;
import com.cloudheart.model.AlertSeverity;
import com.cloudheart.model.ComparisonOperator;
import com.cloudheart.repository.AlertRuleRepository;
import com.cloudheart.validation.MetricDefinitions;


@Service
public class AlertRuleService {
  private final AlertRuleRepository alertRuleRepository;
  private final ServiceRegistryService serviceRegistry;

  public AlertRuleService(AlertRuleRepository alertRepository,
      ServiceRegistryService serviceRegistry) {
    this.serviceRegistry = serviceRegistry;
    this.alertRuleRepository = alertRepository;
  }

  public AlertRule create(
          String serviceId,
          String metricName,
          double threshold,
          ComparisonOperator operator,
          AlertSeverity severity,
          boolean enabled) {

    if (!MetricDefinitions.isSupportedMetric(metricName)) {
      throw new IllegalArgumentException(
        "Unsupported metric: " + metricName
      );
    }

    if (serviceRegistry.getById(serviceId).isEmpty()) {
      throw new IllegalArgumentException("Service is not registered");
    }

    String id = UUID.randomUUID().toString();

    AlertRule rule = new AlertRule(
      id,
      serviceId,
      metricName,
      threshold,
      operator,
      severity,
      enabled
    );
    alertRuleRepository.save(rule);

    return rule;
  }

  public List<AlertRule> queryAlertRulesByServiceId(String serviceId) {
    return alertRuleRepository.findByServiceId(serviceId);
  }

  public List<AlertRule> queryAllRules() {
    return alertRuleRepository.findAll();
  }
}


