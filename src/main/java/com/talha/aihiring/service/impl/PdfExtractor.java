package com.talha.aihiring.service.impl;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Component
public class PdfExtractor {
    public String extract(MultipartFile file){
        try(PDDocument document = Loader.loadPDF(file.getInputStream().readAllBytes())){
            PDFTextStripper stripper = new PDFTextStripper();
            return  stripper.getText(document);
        }catch(IOException e){
            throw new RuntimeException("Failed to read the file");
        }
    }
}

