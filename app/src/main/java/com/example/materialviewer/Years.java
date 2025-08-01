package com.example.materialviewer;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Years extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_years);

    }


    public void enter(View view) {
        Intent i1 = new Intent(this,Secondyear.class);
        startActivity(i1);
    }

    public void third(View view) {
        Intent i2 = new Intent(this,Thirdyear.class);
        startActivity(i2);
    }

    public void forth(View view) {
        Intent i3 = new Intent(this,Fouthyear.class);
        startActivity(i3);
    }

}