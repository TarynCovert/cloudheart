package com.cloudheart.api.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cloudheart.api.dto.CreateAlertRuleRequest;
import com.cloudheart.service.AlertRuleService;
import com.cloudheart.model.AlertRule;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alert-rules")
public class AlertRuleController {

  private final AlertRuleService ruleService;

  public AlertRuleController(AlertRuleService ruleService) {
    this.ruleService = ruleService;
  }

  @PostMapping
  public ResponseEntity<AlertRule> create(@Valid @RequestBody CreateAlertRuleRequest request) {

    AlertRule rule = ruleService.create(
      request.serviceId(),
      request.metricName(),
      request.threshold(),
      request.operator(),
      request.severity(),
      request.enabled()
    );

    return ResponseEntity.status(HttpStatus.CREATED).body(rule);
  }

  @GetMapping("/by-service/{serviceId}")
  public ResponseEntity<List<AlertRule>> queryByService(@PathVariable String serviceId) {
    return ResponseEntity.ok(ruleService.queryAlertRulesByServiceId(serviceId));
  }

  @GetMapping
  public ResponseEntity<List<AlertRule>> queryAllRules() {
    return ResponseEntity.ok(ruleService.queryAllRules());
  }
}