package com.cloudheart.repository;

import com.cloudheart.model.Metric;

import java.util.List;

public interface MetricRepository {
  void save(Metric metric);

  List<Metric> findAllByServiceId(String serviceId);
  List<Metric> findAllByServiceAndInstanceId(String serviceId, String InstanceId);
}
