package com.tuapp.listviewsqlitedemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddActivity extends AppCompatActivity {

    EditText txtName;
    Button btnSave;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        txtName = findViewById(R.id.txtName);
        btnSave = findViewById(R.id.btnSave);
        db = new DBHelper(this);

        btnSave.setOnClickListener(v -> {
            String name = txtName.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Escribe un nombre", Toast.LENGTH_SHORT).show();
                return;
            }

            db.insert(name);
            finish();
        });
    }
}
