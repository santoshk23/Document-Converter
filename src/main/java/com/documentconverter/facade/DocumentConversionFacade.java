package com.documentconverter.facade;

import com.documentconverter.service.factory.ConverterFactory;
import com.documentconverter.strategy.DocumentConverter;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.File;

@Service
@AllArgsConstructor
public class DocumentConversionFacade {

    private final ConverterFactory factory;

    public File convert(File inputFile, String inputExt, String outputExt)
            throws Exception {

        DocumentConverter converter =
                factory.getConverter(inputExt, outputExt);

        return converter.convert(inputFile);
    }
}
