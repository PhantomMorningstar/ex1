package com.example.ex1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double operand1 = Double.NaN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // Buttons
        int[] numberIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        int[] operatorIds = {R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                currentInput += b.getText().toString();
                tvDisplay.setText(currentInput);
            });
        }

        for (int id : operatorIds) {
            findViewById(id).setOnClickListener(v -> {
                Button b = (Button) v;
                if (!currentInput.isEmpty()) {
                    operand1 = Double.parseDouble(currentInput);
                    operator = b.getText().toString();
                    currentInput = "";
                }
            });
        }

        findViewById(R.id.btnC).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            operand1 = Double.NaN;
            tvDisplay.setText("0");
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            if (!currentInput.isEmpty() && !Double.isNaN(operand1)) {
                double operand2 = Double.parseDouble(currentInput);
                double result = 0;
                switch (operator) {
                    case "+": result = operand1 + operand2; break;
                    case "-": result = operand1 - operand2; break;
                    case "*": result = operand1 * operand2; break;
                    case "/":
                        if (operand2 == 0) {
                            tvDisplay.setText("Error");
                            return;
                        } else result = operand1 / operand2;
                        break;
                }
                tvDisplay.setText(String.valueOf(result));
                currentInput = "";
                operator = "";
                operand1 = Double.NaN;
            }
        });
    }
}
