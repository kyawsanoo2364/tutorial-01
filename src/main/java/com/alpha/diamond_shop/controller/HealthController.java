package com.alpha.diamond_shop.controller;

import com.alpha.diamond_shop.dto.HealthResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<HealthResponse> getHealth(){
        return ResponseEntity.ok(
                new HealthResponse("UP","1.0.1", Instant.now())
        );
    }
}
