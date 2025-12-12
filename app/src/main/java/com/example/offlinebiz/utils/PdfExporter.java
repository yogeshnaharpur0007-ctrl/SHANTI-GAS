package com.example.offlinebiz.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class PdfExporter {

    public static void createPdf(Context context, String title, String[] headers, String[][] data, String fileName) throws IOException {
        PdfDocument pdfDocument = new PdfDocument();
        Paint paint = new Paint();
        Paint titlePaint = new Paint();

        PdfDocument.PageInfo myPageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create(); // A4
        PdfDocument.Page myPage = pdfDocument.startPage(myPageInfo);
        Canvas canvas = myPage.getCanvas();

        titlePaint.setTextSize(20);
        titlePaint.setFakeBoldText(true);
        canvas.drawText(title, 20, 40, titlePaint);
        
        paint.setTextSize(12);
        int y = 80;
        int x = 20;
        
        // Draw Headers
        paint.setFakeBoldText(true);
        for(String header : headers) {
            canvas.drawText(header, x, y, paint);
            x += 100; // Fixed width
        }
        
        // Draw Data
        paint.setFakeBoldText(false);
        y += 20;
        for(String[] row : data) {
            x = 20;
            for(String cell : row) {
                if(cell != null)
                    canvas.drawText(cell, x, y, paint);
                x += 100;
            }
            y += 20;
            // Page break logic ignored for simple MVP
        }

        pdfDocument.finishPage(myPage);

        // Store in Documents
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName);
        try {
            pdfDocument.writeTo(new FileOutputStream(file));
        } finally {
            pdfDocument.close();
        }
    }
}
