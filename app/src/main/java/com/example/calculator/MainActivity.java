package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Integer n1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText text=findViewById(R.id.text);
        Button btn9=findViewById(R.id.btn9);
        Button btn8=findViewById(R.id.btn8);
        Button btn7=findViewById(R.id.btn7);
        Button btn6=findViewById(R.id.btn6);
        Button btn5=findViewById(R.id.btn5);
        Button btn4=findViewById(R.id.btn4);
        Button btn3=findViewById(R.id.btn3);
        Button btn2=findViewById(R.id.btn2);
        Button btn1=findViewById(R.id.btn1);
        Button btn0=findViewById(R.id.btn0);
        Button equalbtn=findViewById(R.id.equalbtn);
        Button clear=findViewById(R.id.clearbtn);
        Button minusbtn=findViewById(R.id.minusbtn);
        Button plusbtn=findViewById(R.id.plusbtn);
        Button multiplybtn=findViewById(R.id.multiplybtn);
        Button dividebtn=findViewById(R.id.dividebtn);
        btn0.setOnClickListener(v -> {
            text.setText("0");
        });
        btn1.setOnClickListener(v -> {
            text.setText("1");
        });
        btn2.setOnClickListener(v -> {
            text.setText("2");
        });
        btn3.setOnClickListener(v -> {
            text.setText("3");
        });
        btn4.setOnClickListener(v -> {
            text.setText("4");
        });
        btn5.setOnClickListener(v -> {
            text.setText("5");
        });
        btn6.setOnClickListener(v -> {
            text.setText("6");
        });
        btn7.setOnClickListener(v -> {
            text.setText("7");
        });
        btn8.setOnClickListener(v -> {
            text.setText("8");
        });
        btn9.setOnClickListener(v -> {
            text.setText("9");
        });
        clear.setOnClickListener(v->{
            text.getText().clear();
        });

        plusbtn.setOnClickListener(v -> {
            n1=Integer.parseInt(text.getText().toString());
            text.setText("");

        });
        minusbtn.setOnClickListener(v -> {
            n1=Integer.parseInt(text.getText().toString());
            text.setText("");

        });
        multiplybtn.setOnClickListener(v -> {
            n1=Integer.parseInt(text.getText().toString());
            text.setText("");

        });
        dividebtn.setOnClickListener(v -> {
            n1=Integer.parseInt(text.getText().toString());
            text.setText("");

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
