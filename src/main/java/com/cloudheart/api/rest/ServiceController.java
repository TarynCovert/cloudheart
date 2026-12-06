package com.cloudheart.api.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cloudheart.api.dto.RegisterInstanceRequest;
import com.cloudheart.api.dto.RegisterServiceRequest;
import com.cloudheart.service.ServiceRegistryService;
import com.cloudheart.model.MonitoredService;
import com.cloudheart.model.ServiceInstance;

import jakarta.validation.Valid;

import java.util.List;


@RestController
@RequestMapping ("/api/services")
public class ServiceController {

  private final ServiceRegistryService serviceRegistry;

  public ServiceController(ServiceRegistryService serviceRegistry) {
    this.serviceRegistry = serviceRegistry;
  }

  // Register Service
  @PostMapping
  public ResponseEntity<MonitoredService> registerService(@Valid @RequestBody RegisterServiceRequest request) {

    MonitoredService service = serviceRegistry.register(
      request.name(),
      request.description(),
      request.environment(),
      request.region()
    );

    return ResponseEntity.status(HttpStatus.CREATED).body(service);
  }

  // Register Instance
  @PostMapping("/{serviceId}/instances")
  public ResponseEntity<ServiceInstance> registerInstance(
      @PathVariable String serviceId,
      @Valid @RequestBody RegisterInstanceRequest instanceRequest) {

    if (serviceRegistry.getById(serviceId).isEmpty()) {
      throw new ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "Parent service is not registered");
    }

    ServiceInstance instance = serviceRegistry.registerInstance(serviceId, instanceRequest.hostname());

    return ResponseEntity.status(HttpStatus.CREATED).body(instance);
  }

  // Get Service by ID
  @GetMapping("/{serviceId}")
  public ResponseEntity<MonitoredService> getService(
      @PathVariable String serviceId) {

    return serviceRegistry.getById(serviceId)
            .map(service -> ResponseEntity.ok(service))
            .orElseGet(() -> ResponseEntity.notFound().build());
  }

  // Get Instance by ID
  @GetMapping("/{serviceId}/instances/{instanceId}")
  public ResponseEntity<ServiceInstance> getServiceInstance(
      @PathVariable String serviceId,
      @PathVariable String instanceId) {

    return serviceRegistry.getInstanceById(serviceId, instanceId)
            .map(instance -> ResponseEntity.ok(instance))
            .orElseGet(() -> ResponseEntity.notFound().build());
  }

  // Get all Services
  @GetMapping
  public ResponseEntity<List<MonitoredService>> getAllServices() {

    return ResponseEntity.ok(serviceRegistry.getAll());
  }

  // Get all instances in a service
  @GetMapping("/{serviceId}/instances")
  public ResponseEntity<List<ServiceInstance>> getInstancesByServiceId(@PathVariable String serviceId) {

    return ResponseEntity.ok(serviceRegistry.getAllInstances(serviceId));
  }
}
