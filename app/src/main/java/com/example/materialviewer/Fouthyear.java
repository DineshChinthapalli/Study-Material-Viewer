package com.example.materialviewer;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.joanzapata.pdfview.PDFView;


public class Fouthyear extends AppCompatActivity {
    PDFView pdfView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secondyear);
        pdfView= (PDFView) findViewById(R.id.pdfviewtest);
        pdfView.fromAsset("CN.pdf").load(); //Demopdf


    }
}