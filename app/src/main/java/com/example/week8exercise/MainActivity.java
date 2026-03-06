package com.example.week8exercise;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText numberOne;
    private EditText numberTwo;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        numberOne = findViewById(R.id.numberOne);
        numberTwo = findViewById(R.id.numberTwo);
        resultText = findViewById(R.id.resultText);
    }
    public void addNumbers(View view) {
        if (!numberOne.getText().toString().isEmpty() && !numberTwo.getText().toString().isEmpty()) {
            try {
                double num1 = Double.parseDouble(numberOne.getText().toString());
                double num2 = Double.parseDouble(numberTwo.getText().toString());
                double result = num1 + num2;
                resultText.setText(String.valueOf(result));
            } catch (NumberFormatException e) {
                resultText.setText("Invalid input");
            }
        }
    }
    public void subtractNumbers(View view) {
        if (!numberOne.getText().toString().isEmpty() && !numberTwo.getText().toString().isEmpty()) {
            try {
                double num1 = Double.parseDouble(numberOne.getText().toString());
                double num2 = Double.parseDouble(numberTwo.getText().toString());
                double result = num1 - num2;
                resultText.setText(String.valueOf(result));
            } catch (NumberFormatException e) {
                resultText.setText("Invalid input");
            }
        }
    }
    public void multiplyNumbers(View view) {
        if (!numberOne.getText().toString().isEmpty() && !numberTwo.getText().toString().isEmpty()) {
            try {
                double num1 = Double.parseDouble(numberOne.getText().toString());
                double num2 = Double.parseDouble(numberTwo.getText().toString());
                double result = num1 * num2;
                resultText.setText(String.valueOf(result));
            } catch (NumberFormatException e) {
                resultText.setText("Invalid input");
            }
        }
    }
    public void divideNumbers(View view) {
        if (!numberOne.getText().toString().isEmpty() && !numberTwo.getText().toString().isEmpty() && numberTwo.getText().toString() != "0") {
            try {
                double num1 = Double.parseDouble(numberOne.getText().toString());
                double num2 = Double.parseDouble(numberTwo.getText().toString());
                double result = num1 / num2;
                resultText.setText(String.valueOf(result));
            } catch (NumberFormatException e) {
                resultText.setText("Invalid input");
            }
        }
    }
}