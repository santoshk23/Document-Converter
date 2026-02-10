package com.documentconverter.strategy;

import com.documentconverter.exception.ConversionException;
import java.io.File;
import java.io.IOException;

public interface DocumentConverter {

    boolean supports(String inputExtension, String outputExtension);

    File convert(File inputFile) throws ConversionException, IOException, InterruptedException;
}

