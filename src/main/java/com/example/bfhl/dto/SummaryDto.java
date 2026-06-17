package com.example.bfhl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SummaryDto {

    private int totalElementsReceived;
    private int validElementsProcessed;
    private int invalidElementsIgnored;
}
