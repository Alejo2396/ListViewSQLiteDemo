package com.tuapp.listviewsqlitedemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class EditActivity extends AppCompatActivity {

    EditText txtName;
    Button btnUpdate, btnDelete;
    DBHelper db;
    String oldName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        txtName = findViewById(R.id.txtNameEdit);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        db = new DBHelper(this);

        oldName = getIntent().getStringExtra("name");
        txtName.setText(oldName);

        btnUpdate.setOnClickListener(v -> {
            String newName = txtName.getText().toString().trim();
            db.update(oldName, newName);
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            db.delete(oldName);
            finish();
        });
    }
}
