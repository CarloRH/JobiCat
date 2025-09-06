package com.example.agentetarea;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.agentetarea.db.DatabaseHelper;
import com.example.agentetarea.models.Hobby;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private HobbyAdapter adapter;
    private DatabaseHelper dbHelper;
    private List<Hobby> hobbies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializar la base de datos
        dbHelper = new DatabaseHelper(this);

        // Configurar RecyclerView
        recyclerView = findViewById(R.id.recyclerViewHobbies);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inicializar la lista de hobbies
        hobbies = new ArrayList<>();
        adapter = new HobbyAdapter(hobbies, this);
        recyclerView.setAdapter(adapter);

        // Configurar FAB
        FloatingActionButton fab = findViewById(R.id.fabAddHobby);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, HobbyFormActivity.class);
            startActivity(intent);
        });

        // Cargar hobbies
        cargarHobbies();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarHobbies();
    }

    private void cargarHobbies() {
        hobbies.clear();
        hobbies.addAll(dbHelper.getAllHobbies());
        adapter.notifyDataSetChanged();
    }
}