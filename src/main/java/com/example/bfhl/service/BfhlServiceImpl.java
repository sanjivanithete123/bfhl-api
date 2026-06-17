package com.example.bfhl.service;

import com.example.bfhl.dto.ResponseDto;
import com.example.bfhl.dto.SummaryDto;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDto processData(List<Object> data,
                                   String requestId,
                                   long startTime) {

        Set<String> uniqueValues = new LinkedHashSet<>();

        boolean containsDuplicates = false;
        int invalidCount = 0;

        for (Object obj : data) {

            if (obj == null || obj.toString().trim().isEmpty()) {
                invalidCount++;
                continue;
            }

            String value = obj.toString().trim();

            if (!uniqueValues.add(value)) {
                containsDuplicates = true;
            }
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        List<Double> allNumbers = new ArrayList<>();

        Map<String, Integer> alphabetFrequency = new HashMap<>();

        int alphabetCount = 0;
        int numberCount = 0;
        int specialCharacterCount = 0;
        int vowelCount = 0;

        String longestAlphabeticValue = null;
        String shortestAlphabeticValue = null;

        Pattern numberPattern =
                Pattern.compile("-?\\d+(\\.\\d+)?");

        for (String value : uniqueValues) {

            Matcher matcher = numberPattern.matcher(value);

            while (matcher.find()) {

                double num =
                        Double.parseDouble(matcher.group());

                allNumbers.add(num);

                numberCount++;

                if (((long) num) % 2 == 0) {
                    evenNumbers.add(String.valueOf(num));
                } else {
                    oddNumbers.add(String.valueOf(num));
                }
            }

            String letters =
                    value.replaceAll("[^A-Za-z]", "");

            if (!letters.isEmpty()) {

                alphabets.add(letters);

                alphabetCount += letters.length();

                for (char ch :
                        letters.toUpperCase().toCharArray()) {

                    alphabetFrequency.put(
                            String.valueOf(ch),
                            alphabetFrequency.getOrDefault(
                                    String.valueOf(ch), 0) + 1);

                    if ("AEIOU".indexOf(ch) >= 0) {
                        vowelCount++;
                    }
                }

                if (longestAlphabeticValue == null
                        || letters.length()
                        > longestAlphabeticValue.length()) {

                    longestAlphabeticValue = letters;
                }

                if (shortestAlphabeticValue == null
                        || letters.length()
                        < shortestAlphabeticValue.length()) {

                    shortestAlphabeticValue = letters;
                }
            }

            String specials =
                    value.replaceAll("[A-Za-z0-9.-]", "");

            if (!specials.isEmpty()) {

                specialCharacterCount += specials.length();

                for (char c : specials.toCharArray()) {
                    specialCharacters.add(
                            String.valueOf(c));
                }
            }
        }

        Collections.sort(allNumbers);

        String largestNumber = null;
        String smallestNumber = null;

        if (!allNumbers.isEmpty()) {

            smallestNumber =
                    String.valueOf(allNumbers.get(0));

            largestNumber =
                    String.valueOf(
                            allNumbers.get(
                                    allNumbers.size() - 1));
        }

        long processingTime =
                System.currentTimeMillis() - startTime;

        return ResponseDto.builder()
                .isSuccess(true)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .largestNumber(largestNumber)
                .smallestNumber(smallestNumber)
                .alphabetCount(alphabetCount)
                .numberCount(numberCount)
                .specialCharacterCount(
                        specialCharacterCount)
                .alphabetFrequency(
                        alphabetFrequency)
                .uniqueElementCount(
                        uniqueValues.size())
                .sortedNumbers(allNumbers)
                .vowelCount(vowelCount)
                .containsDuplicates(
                        containsDuplicates)
                .longestAlphabeticValue(
                        longestAlphabeticValue)
                .shortestAlphabeticValue(
                        shortestAlphabeticValue)
                .summary(
                        new SummaryDto(
                                data.size(),
                                uniqueValues.size(),
                                invalidCount))
                .processingTimeMs(
                        processingTime)
                .requestId(requestId)
                .build();
    }
}