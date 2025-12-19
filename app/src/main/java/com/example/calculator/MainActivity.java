package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText number1, number2;
    private TextView operation, result;
    private Button buttonAdd, buttonSubtract, buttonMultiply, buttonDivide, buttonPower, buttonClean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Скрыть ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Инициализация элементов
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        operation = findViewById(R.id.operation);
        result = findViewById(R.id.result);

        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonPower = findViewById(R.id.buttonPower);
        buttonClean = findViewById(R.id.buttonClean);

        // Обработчики кнопок
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('+');
            }
        });

        buttonSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('-');
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('*');
            }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('/');
            }
        });

        buttonPower.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePower();
            }
        });

        buttonClean.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clean();
            }
        });
    }

    private void calculate(char op) {
        try {
            double num1 = Double.parseDouble(number1.getText().toString());
            double num2 = Double.parseDouble(number2.getText().toString());
            double res = 0;

            switch (op) {
                case '+':
                    res = num1 + num2;
                    operation.setText("+");
                    break;
                case '-':
                    res = num1 - num2;
                    operation.setText("-");
                    break;
                case '*':
                    res = num1 * num2;
                    operation.setText("×");
                    break;
                case '/':
                    if (num2 != 0) {
                        res = num1 / num2;
                        operation.setText("÷");
                    } else {
                        result.setText("Ошибка");
                        return;
                    }
                    break;
            }

            result.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            result.setText("Введите числа");
        }
    }

    private void calculatePower() {
        try {
            double num1 = Double.parseDouble(number1.getText().toString());
            double res = num1 * num1;
            operation.setText("x²");
            number2.setText("");
            result.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            result.setText("Введите число");
        }
    }

    private void clean() {
        number1.setText("");
        number2.setText("");
        operation.setText("+");
        result.setText("");
    }

    // Метод для перехода на экран о разработчике
    public void onAboutClick(View view) {
        Intent intent = new Intent(this, AboutActivity.class);
        startActivity(intent);
    }
}