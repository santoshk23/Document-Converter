package com.documentconverter.service.factory;

import com.documentconverter.strategy.DocumentConverter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConverterFactory {

    private final List<DocumentConverter> converters;

    public ConverterFactory(List<DocumentConverter> converters) {
        this.converters = converters;
    }

    public DocumentConverter getConverter(String input, String output) {
        return converters.stream()
                .filter(c -> c.supports(input, output))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("No converter found"));
    }
}
