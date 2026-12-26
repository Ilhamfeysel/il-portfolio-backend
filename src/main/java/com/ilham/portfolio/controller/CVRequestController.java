package com.ilham.portfolio.controller;

import com.ilham.portfolio.dto.CVRequest;
import com.ilham.portfolio.dto.CVRequestResponse;
import com.ilham.portfolio.ratelimit.CVRateLimiter;
import com.ilham.portfolio.service.CVDownloadTokenService;
import com.ilham.portfolio.service.CVEmailException;
import com.ilham.portfolio.service.CVRequestService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cv")
@CrossOrigin(origins = "${portfolio.cors.allowed-origin}")
public class CVRequestController {

    private static final Logger logger =
            LoggerFactory.getLogger(CVRequestController.class);

    private final CVRequestService cvRequestService;
    private final CVDownloadTokenService tokenService;
    private final CVRateLimiter cvRateLimiter;

    public CVRequestController(
            CVRequestService cvRequestService,
            CVDownloadTokenService tokenService,
            CVRateLimiter cvRateLimiter) {

        this.cvRequestService = cvRequestService;
        this.tokenService = tokenService;
        this.cvRateLimiter = cvRateLimiter;
    }

    @PostMapping("/request")
    public ResponseEntity<CVRequestResponse> requestCV(
            @Valid @RequestBody CVRequest request,
            HttpServletRequest httpRequest) {

        String visitorId = httpRequest.getRemoteAddr();

        cvRateLimiter.checkLimit(visitorId);

        try {
            cvRequestService.processRequest(request);
        } catch (CVEmailException exception) {
            logger.warn(
                    "CV notification failed. Download remains available."
            );
        }

        String token = tokenService.generateToken();

        return ResponseEntity.ok(
                new CVRequestResponse(
                        "Thanks for your interest in my work!",
                        token
                )
        );
    }
}