package com.example.unitconverter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    EditText inputValue;
    Button convertBtn;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        inputValue = findViewById(R.id.inputValue);
        convertBtn = findViewById(R.id.convertBtn);
        resultText = findViewById(R.id.resultText);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.conversionTypes, android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        convertBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                convertValue();
            }
        });
    }

    private void convertValue() {
        String selected = spinner.getSelectedItem().toString();
        String input = inputValue.getText().toString();

        if (input.isEmpty()) {
            resultText.setText("Please enter a value");
            return;
        }

        double value = Double.parseDouble(input);
        double result = 0;

        switch (selected) {
            case "Km to Miles":
                result = value * 0.621371;
                break;

            case "Miles to Km":
                result = value / 0.621371;
                break;

            case "Kg to Pounds":
                result = value * 2.20462;
                break;

            case "Pounds to Kg":
                result = value / 2.20462;
                break;

            case "Celsius to Fahrenheit":
                result = (value * 9/5) + 32;
                break;

            case "Fahrenheit to Celsius":
                result = (value - 32) * 5/9;
                break;
        }

        resultText.setText("Result: " + result);
    }
}
