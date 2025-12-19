package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private Button buttonAdd, buttonSubtract, buttonDivide, buttonMultiply, buttonClean, buttonPower;
    private TextView operation, result;
    private EditText number1, number2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

// Сохраняем экран включенным и показываем клавиатуру
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setClickListeners();

// Фокус на первое поле ввода для показа клавиатуры
        number1.requestFocus();
    }

    private void initializeViews() {
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonClean = findViewById(R.id.buttonClean);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonPower = findViewById(R.id.buttonPower);
        operation = findViewById(R.id.operation);
        result = findViewById(R.id.result);
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
    }

    private void setClickListeners() {
        buttonAdd.setOnClickListener(this);
        buttonSubtract.setOnClickListener(this);
        buttonDivide.setOnClickListener(this);
        buttonMultiply.setOnClickListener(this);
        buttonClean.setOnClickListener(this);
        buttonPower.setOnClickListener(this);
    }

    @SuppressLint("NonConstantResourceId")
    @Override

    public void onClick(View v) {
        float num1 = 0;
        float num2 = 0;
        float res = 0;

        // Проверяем заполнение полей
        if (number1.getText().toString().isEmpty() || number2.getText().toString().isEmpty()) {
            result.setText("Введите числа");
            return;
        }

        try {
            num1 = Float.parseFloat(number1.getText().toString());
            num2 = Float.parseFloat(number2.getText().toString());
        } catch (NumberFormatException e) {
            result.setText("Ошибка ввода");
            return;
        }

        int viewId = v.getId();

        // Заменяем switch на if-else для избежания ошибки "Constant expression required"
        if (viewId == R.id.buttonDivide) {
            operation.setText("÷");
            if (num2 != 0) {
                res = num1 / num2;
            } else {
                result.setText("Деление на 0!");
                return;
            }
        } else if (viewId == R.id.buttonMultiply) {
            operation.setText("×");
            res = num1 * num2;
        } else if (viewId == R.id.buttonSubtract) {
            operation.setText("-");
            res = num1 - num2;
        } else if (viewId == R.id.buttonAdd) {
            operation.setText("+");
            res = num1 + num2;
        } else if (viewId == R.id.buttonPower) {
            operation.setText("^");
            res = (float) Math.pow(num1, num2);
        } else if (viewId == R.id.buttonClean) {
            number1.setText("");
            number2.setText("");
            operation.setText("+");
            result.setText("");
            number1.requestFocus();
            return;
        }

        // Форматирование результата
        if (res == (long) res) {
            result.setText(String.valueOf((long) res));
        } else {
            result.setText(String.format("%.2f", res).replace(",", "."));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
// Гарантируем, что клавиатура будет показана при возвращении в приложение
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
        number1.requestFocus();
    }
}