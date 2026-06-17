package com.example.bfhl.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ResponseDto {

    private boolean isSuccess;

    private List<String> oddNumbers;
    private List<String> evenNumbers;

    private List<String> alphabets;
    private List<String> specialCharacters;

    private String largestNumber;
    private String smallestNumber;

    private int alphabetCount;
    private int numberCount;
    private int specialCharacterCount;

    private Map<String,Integer> alphabetFrequency;

    private int uniqueElementCount;

    private List<Double> sortedNumbers;

    private int vowelCount;

    private boolean containsDuplicates;

    private String longestAlphabeticValue;
    private String shortestAlphabeticValue;

    private SummaryDto summary;

    private long processingTimeMs;

    private String requestId;
}