package com.example.somiyakharsiya

import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper
import org.junit.Test
import java.io.File

class PdfTest {
    @Test
    fun debugPdf() {
        val file = File("src/main/assets/Somyak Dhinvasuya.pdf")
        if (!file.exists()) {
            println("File not found at ${file.absolutePath}")
            return
        }
        val document = PDDocument.load(file)
        val stripper = PDFTextStripper()
        stripper.startPage = 1
        stripper.endPage = 15
        val text = stripper.getText(document)
        println("PDF Content (Pages 1-15):\n$text")
        document.close()
    }
}
