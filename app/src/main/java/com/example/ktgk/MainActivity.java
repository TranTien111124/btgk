package com.example.ktgk;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edtName, edtAge;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        edtName =findViewById(R.id.edtName);
        edtAge = findViewById(R.id.edtAge);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnclickListener(v -> {
            String name = edtName.getText().toString();
            String age = edtAge.getText().toString();

            Intent i = new Intent(MainActivity.this, SecondActivity.class);
            i.putExtra("name",name);
            i.putExtra("age", age);
            startActiviy(intent);
        });
    }
}