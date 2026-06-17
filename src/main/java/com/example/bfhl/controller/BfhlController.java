package com.example.bfhl.controller;

import com.example.bfhl.dto.RequestDto;
import com.example.bfhl.dto.ResponseDto;
import com.example.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<ResponseDto> process(
            @Valid @RequestBody RequestDto request,
            @RequestHeader(
                    value = "X-Request-Id",
                    required = false)
            String requestId) {

        long start =
                System.currentTimeMillis();

        return ResponseEntity.ok(
                bfhlService.processData(
                        request.getData(),
                        requestId,
                        start));
    }
}