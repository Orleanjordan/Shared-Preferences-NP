package com.example.sharedpreferences;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    final String spFilename = "com.example.sharedpreferences";
    SharedPreferences mySP;
    SharedPreferences.Editor  mySPEdior;
    int initialColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        LinearLayout mainLayout = findViewById(R.id.mainLayout);
        Button btnRed = findViewById(R.id.btnRed);
        Button btnGreen = findViewById(R.id.btnGreen);
        Button btnBlue = findViewById(R.id.btnBlue);

        mySP = getSharedPreferences(spFilename, MODE_PRIVATE);
        mySPEdior = mySP.edit();
        initialColor = mySP.getInt("COLOR ", 0 );

        if (initialColor == R.id.btnRed){
            mainLayout.setBackgroundColor(Color.RED);
        }else if(initialColor == R.id.btnBlue){

            mainLayout.setBackgroundColor(Color.BLUE);
        }else if(initialColor == R.id.btnGreen){
            mainLayout.setBackgroundColor(Color.GREEN);
        }else{
            mainLayout.setBackgroundColor(Color.WHITE);
        }

        btnRed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               mainLayout.setBackgroundColor(Color.RED);


            }
        });
        btnGreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mainLayout.setBackgroundColor(Color.GREEN);

                mySPEdior.putInt("COLOR", btnRed.getId());
                mySPEdior.apply();


            }
        });

        btnBlue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mainLayout.setBackgroundColor(Color.BLUE);


            }
        });





    }
}
