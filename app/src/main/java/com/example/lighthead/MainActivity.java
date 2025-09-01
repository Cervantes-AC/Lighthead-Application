package com.example.lighthead;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {
    Button button;
    ConstraintLayout bgElement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgElement = findViewById(R.id.main);
        bgElement.setBackgroundColor(Color.RED); // Starting color

        myButtonListenerMethod();
        LoopButton();
    }

    public void myButtonListenerMethod() {
        button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int color = ((ColorDrawable) bgElement.getBackground()).getColor();

                // Condition: if Red then Blue, if Blue then White, if White then Red
                if (color == Color.RED) {
                    bgElement.setBackgroundColor(Color.BLUE);
                } else if (color == Color.BLUE) {
                    bgElement.setBackgroundColor(Color.WHITE);
                } else {
                    bgElement.setBackgroundColor(Color.RED);
                }
            }
        });
    }

    public void LoopButton(){
        button = findViewById(R.id.button2);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int color = ((ColorDrawable) bgElement.getBackground()).getColor();2

                // Condition: if Red then Blue, if Blue then White, if White then Red
                if (color == Color.RED) {
                    bgElement.setBackgroundColor(Color.BLUE);
                } else if (color == Color.BLUE) {
                    bgElement.setBackgroundColor(Color.WHITE);
                } else {
                    bgElement.setBackgroundColor(Color.RED);
                }
            }
        });
    }
}
