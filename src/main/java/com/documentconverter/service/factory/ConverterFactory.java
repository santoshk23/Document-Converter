package com.documentconverter.service.factory;

import com.documentconverter.strategy.DocumentConverter;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ConverterFactory {

    private final List<DocumentConverter> converters;

    public DocumentConverter getConverter(String input, String output) {
        return converters.stream()
                .filter(c -> c.supports(input, output))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("No converter found"));
    }
}
