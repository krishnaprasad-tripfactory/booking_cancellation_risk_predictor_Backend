package com.tripfactory.booking_cancellation_risk_predictor.controller;

import com.tripfactory.booking_cancellation_risk_predictor.dto.RiskResponse;
import com.tripfactory.booking_cancellation_risk_predictor.service.RiskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/risk")
@RequiredArgsConstructor
public class RiskController {
    private final RiskService riskService;

    @GetMapping("/{bookingId}")
    public RiskResponse getRisk(@PathVariable Long bookingId){
        return riskService.calculateRisk(bookingId);
    }


}
