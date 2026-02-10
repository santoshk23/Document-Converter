package com.documentconverter.strategy;

import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class WordToPdfLibreOfficeConverter
        extends AbstractLibreOfficeConverter {

    @Override
    public boolean supports(String input, String output) {
        return (input.equals("doc") || input.equals("docx"))
                && output.equals("pdf");
    }

    @Override
    protected String targetFormat() {
        return "pdf";
    }

    @Override
    protected String outputFileName(File inputFile) {
        return inputFile.getName()
                .replaceAll("\\.(doc|docx)$", ".pdf");
    }
}

