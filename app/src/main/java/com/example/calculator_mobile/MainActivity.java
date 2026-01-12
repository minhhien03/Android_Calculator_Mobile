package com.example.calculator_mobile;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvInput, tvResult;
    private String input = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInput = findViewById(R.id.tvInput);
        tvResult = findViewById(R.id.tvResult);

        int[] btnIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
                R.id.btnDot, R.id.btnEqual, R.id.btnClear, R.id.btnDel
        };

        for (int id : btnIds) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        Button btn = (Button) v;
        String text = btn.getText().toString();

        switch (v.getId()) {
            case R.id.btnClear:
                input = "";
                tvResult.setText("");
                break;
            case R.id.btnDel:
                if (!input.isEmpty()) {
                    input = input.substring(0, input.length() - 1);
                }
                break;
            case R.id.btnEqual:
                try {
                    String expr = input.replace("×", "*").replace("÷", "/");
                    Expression expression = new ExpressionBuilder(expr).build();
                    double result = expression.evaluate();
                    tvResult.setText(String.valueOf(result));
                } catch (Exception e) {
                    tvResult.setText("Error");
                }
                break;
            default:
                input += text;
        }
        tvInput.setText(input);
    }
}
