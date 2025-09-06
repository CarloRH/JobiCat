package com.example.agentetarea;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.example.agentetarea.db.DatabaseHelper;
import com.example.agentetarea.models.Hobby;

public class HobbyFormActivity extends AppCompatActivity {
    private TextInputEditText editTextNombre;
    private RadioGroup radioGroupDificultad;
    private DatabaseHelper dbHelper;
    private Hobby hobby;
    private boolean isEditing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hobby_form);

        // Inicializar vistas
        editTextNombre = findViewById(R.id.editTextNombre);
        radioGroupDificultad = findViewById(R.id.radioGroupDificultad);
        Button buttonGuardar = findViewById(R.id.buttonGuardar);
        dbHelper = new DatabaseHelper(this);

        // Verificar si estamos editando un hobby existente
        long hobbyId = getIntent().getLongExtra("hobby_id", -1);
        if (hobbyId != -1) {
            isEditing = true;
            cargarHobby(hobbyId);
        }

        buttonGuardar.setOnClickListener(v -> guardarHobby());
    }

    private void cargarHobby(long hobbyId) {
        hobby = dbHelper.getAllHobbies().stream()
                .filter(h -> h.getId() == hobbyId)
                .findFirst()
                .orElse(null);

        if (hobby != null) {
            editTextNombre.setText(hobby.getNombre());

            // Seleccionar el nivel de dificultad correspondiente
            switch (hobby.getNivelDificultad()) {
                case "Bajo":
                    ((RadioButton) findViewById(R.id.radioBajo)).setChecked(true);
                    break;
                case "Medio":
                    ((RadioButton) findViewById(R.id.radioMedio)).setChecked(true);
                    break;
                case "Difícil":
                    ((RadioButton) findViewById(R.id.radioDificil)).setChecked(true);
                    break;
            }
        }
    }

    private void guardarHobby() {
        String nombre = editTextNombre.getText().toString().trim();

        if (nombre.isEmpty()) {
            editTextNombre.setError("El nombre es requerido");
            return;
        }

        int radioButtonId = radioGroupDificultad.getCheckedRadioButtonId();
        if (radioButtonId == -1) {
            Toast.makeText(this, "Selecciona un nivel de dificultad", Toast.LENGTH_SHORT).show();
            return;
        }

        String nivelDificultad;
        if (radioButtonId == R.id.radioBajo) {
            nivelDificultad = "Bajo";
        } else if (radioButtonId == R.id.radioMedio) {
            nivelDificultad = "Medio";
        } else {
            nivelDificultad = "Difícil";
        }

        if (isEditing && hobby != null) {
            hobby.setNombre(nombre);
            hobby.setNivelDificultad(nivelDificultad);
            dbHelper.updateHobby(hobby);
            Toast.makeText(this, "Hobby actualizado exitosamente", Toast.LENGTH_SHORT).show();
        } else {
            Hobby nuevoHobby = new Hobby(nombre, nivelDificultad);
            dbHelper.insertHobby(nuevoHobby);
            Toast.makeText(this, "Hobby agregado exitosamente", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
