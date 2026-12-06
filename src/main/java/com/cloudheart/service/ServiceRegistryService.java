
package com.cloudheart.service;

import com.cloudheart.model.MonitoredService;
import com.cloudheart.model.ServiceInstance;
import com.cloudheart.repository.ServiceInstanceRepository;
import com.cloudheart.repository.ServiceRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceRegistryService {

  private final ServiceRepository repository;
  private final ServiceInstanceRepository instanceRepository;

  public ServiceRegistryService(ServiceRepository repository, ServiceInstanceRepository instanceRepository) {
      this.repository = repository;
      this.instanceRepository = instanceRepository;
  }

  public MonitoredService register(
      String name,
      String description,
      String environment,
      String region) {

    String id = UUID.randomUUID().toString();

    MonitoredService service = new MonitoredService(
      id,
      name,
      description,
      environment,
      region
    );

    if (!repository.insertIfAbsent(service)) {
      throw new IllegalStateException(
        "Service already registered or ID already exists"
      );
    }

    return service;
  }

  public ServiceInstance registerInstance(String serviceId, String hostname) {

    String id = UUID.randomUUID().toString();

    ServiceInstance instance = new ServiceInstance(
      id,
      serviceId,
      hostname,
      Instant.now()
    );

    if (!instanceRepository.insertIfAbsent(instance)) {
      throw new IllegalStateException(
        "Instance already registered or ID already exists"
      );
    }

    return instance;
  }

  public Optional<MonitoredService> getById(String id) {
    return repository.findById(id);
  }

  public List<MonitoredService> getAll() {
    return repository.findAll();
  }

  public Optional<ServiceInstance> getInstanceById(
    String serviceId,
    String instanceId) {

    return instanceRepository.findById(serviceId, instanceId);
  }

  public List<ServiceInstance> getAllInstances(String serviceId) {
    return instanceRepository.findAllByServiceId(serviceId);
  }

}
