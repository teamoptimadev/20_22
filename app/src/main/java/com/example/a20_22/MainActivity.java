package com.example.a20_22;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editYear;
    Button btnCheck;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editYear = findViewById(R.id.editYear);
        btnCheck = findViewById(R.id.btnCheck);
        textResult = findViewById(R.id.textResult);

        btnCheck.setOnClickListener(v -> {
            String yearStr = editYear.getText().toString().trim();

            if (yearStr.isEmpty()) {
                textResult.setText("Enter a valid year.");
                return;
            }

            int year = Integer.parseInt(yearStr);

            boolean leap =
                    (year % 400 == 0) ||
                            (year % 4 == 0 && year % 100 != 0);

            if (leap) {
                textResult.setText(year + " is a Leap Year.");
            } else {
                textResult.setText(year + " is NOT a Leap Year.");
            }
        });
    }
}
