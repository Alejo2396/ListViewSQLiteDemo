package com.tuapp.listviewsqlitedemo;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    FloatingActionButton fabAdd;
    DBHelper db;
    ArrayList<String> entries;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        fabAdd = findViewById(R.id.fabAdd);

        db = new DBHelper(this);

        loadList();

        // CLICK: abrir pantalla de edición
        listView.setOnItemClickListener((adapterView, view, position, id) -> {
            Intent i = new Intent(MainActivity.this, EditActivity.class);
            i.putExtra("name", entries.get(position));
            startActivity(i);
        });

        // LONG CLICK: borrar directo
        listView.setOnItemLongClickListener((a, v, pos, id) -> {
            db.delete(entries.get(pos));
            loadList();
            Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
            return true;
        });

        fabAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddActivity.class))
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadList();
    }

    private void loadList() {
        entries = db.getAll();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, entries);
        listView.setAdapter(adapter);
    }
}
