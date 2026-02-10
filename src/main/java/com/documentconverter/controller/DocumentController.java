package com.documentconverter.controller;

import com.documentconverter.exception.ConversionException;
import com.documentconverter.facade.DocumentConversionFacade;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/convert")
public class DocumentController {

    private final DocumentConversionFacade facade;

    public DocumentController(DocumentConversionFacade facade) {
        this.facade = facade;
    }

    @PostMapping("/word-to-pdf")
    public ResponseEntity<byte[]> convert(@RequestParam MultipartFile file)
            throws Exception {

        String ext = getExtension(Objects.requireNonNull(file.getOriginalFilename()));

        File tempInput = File.createTempFile("input-", "." + ext);
        file.transferTo(tempInput);

        File pdf = facade.convert(tempInput, ext, "pdf");

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(Files.readAllBytes(pdf.toPath()));
    }

    private String getExtension(String name) {
        return name.substring(name.lastIndexOf('.') + 1);
    }
}
