package com.documentconverter.strategy;

import com.documentconverter.exception.ConversionException;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public abstract class AbstractLibreOfficeConverter
        implements DocumentConverter {

    @Value("${converter.libreoffice-command}")
    private String libreOfficeCmd;

    @Override
    public File convert(File inputFile) throws ConversionException, IOException, InterruptedException {

        File outputDir = Files.createTempDirectory("convert-out").toFile();

        ProcessBuilder pb = new ProcessBuilder(
                libreOfficeCmd,
                "--headless",
                "--convert-to", targetFormat(),
                "--outdir", outputDir.getAbsolutePath(),
                inputFile.getAbsolutePath()
        );

        int exitCode = pb.start().waitFor();
        if (exitCode != 0) {
            throw new ConversionException("LibreOffice conversion failed");
        }

        return new File(outputDir, outputFileName(inputFile));
    }

    protected abstract String targetFormat();

    protected abstract String outputFileName(File inputFile);
}

