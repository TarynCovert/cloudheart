package com.cloudheart.api.rest;

import com.cloudheart.api.dto.MetricRequest;
import com.cloudheart.model.Metric;
import com.cloudheart.service.MetricService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;


@RestController
@RequestMapping("/api/metrics")
public class MetricController {

  private final MetricService metricService;

  public MetricController(MetricService metricService) {
    this. metricService = metricService;
  }

  @PostMapping
  public ResponseEntity<Void> ingest(@Valid @RequestBody MetricRequest metricReq) {

    Metric metric = new Metric(
      metricReq.serviceId(),
      metricReq.instanceId(),
      metricReq.name(),
      metricReq.value(),
      metricReq.unit(),
      Instant.now()
    );

    metricService.ingest(metric);

    return ResponseEntity.accepted().build();
  }

  @GetMapping("/{serviceId}")
  public ResponseEntity<List<Metric>> queryMetricsByService(@PathVariable String serviceId) {
    return ResponseEntity.ok(metricService.queryMetricsByServiceId(serviceId));
  }

  @GetMapping("/{serviceId}/instances/{instanceId}")
  public ResponseEntity<List<Metric>> getInstancesByServiceId(
    @PathVariable String serviceId,
    @PathVariable String instanceId
  ) {
    return ResponseEntity.ok(metricService.queryMetricsByInstanceId(serviceId, instanceId));
  }
}

