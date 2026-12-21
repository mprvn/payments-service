package com.cgi.opspilot.payments;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Sample business endpoint plus "chaos" endpoints used later to trigger
 * anomalies (latency spikes, error bursts) for OpsPilot incident detection.
 */
@RestController
@Slf4j
public class PaymentsController {

    @GetMapping("/payments")
    public String payments() {
        log.info("Payments listed");
        return "ok";
    }

    @GetMapping("/chaos/slow")
    public String slow(@RequestParam(defaultValue = "2000") long ms) throws InterruptedException {
        log.warn("Simulating slow response of {} ms", ms);
        Thread.sleep(ms);
        return "slow";
    }

    @GetMapping("/chaos/error")
    public String error() {
        log.error("Simulated failure triggered");
        throw new IllegalStateException("Simulated failure");
    }
}
