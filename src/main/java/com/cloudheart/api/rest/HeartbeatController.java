package com.cloudheart.api.rest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

import com.cloudheart.api.dto.HeartbeatRequest;
import com.cloudheart.service.HeartbeatService;
import com.cloudheart.model.Heartbeat;

import jakarta.validation.Valid;
import java.time.Instant;

@RestController
@RequestMapping("/api/heartbeats")
public class HeartbeatController {

  private final HeartbeatService heartbeatService;

  public HeartbeatController(HeartbeatService heartbeatService) {
    this.heartbeatService = heartbeatService;
  }

  @PostMapping
  public ResponseEntity<Void> registerHeartbeat(@Valid @RequestBody HeartbeatRequest heartbeatRequest) {

    Heartbeat heartbeat = new Heartbeat( heartbeatRequest.serviceId(), heartbeatRequest.instanceId(), Instant.now());

    heartbeatService.registerHeartbeat(heartbeat);

    return ResponseEntity.noContent().build();
  }
}




