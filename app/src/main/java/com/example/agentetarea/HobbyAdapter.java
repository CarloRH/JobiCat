package com.example.agentetarea;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.agentetarea.models.Hobby;
import com.example.agentetarea.db.DatabaseHelper;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class HobbyAdapter extends RecyclerView.Adapter<HobbyAdapter.HobbyViewHolder> {
    private List<Hobby> hobbies;
    private Context context;
    private DatabaseHelper dbHelper;

    public HobbyAdapter(List<Hobby> hobbies, Context context) {
        this.hobbies = hobbies;
        this.context = context;
        this.dbHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public HobbyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hobby, parent, false);
        return new HobbyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HobbyViewHolder holder, int position) {
        Hobby hobby = hobbies.get(position);
        holder.tvHobbyName.setText(hobby.getNombre());
        holder.tvHobbyDifficulty.setText("Dificultad: " + hobby.getNivelDificultad());
        holder.tvHobbyDate.setText("Registrado: " + hobby.getFechaRegistro());
        // Listener editar
        holder.btnEditHobby.setOnClickListener(v -> {
            Intent intent = new Intent(context, HobbyFormActivity.class);
            intent.putExtra("hobby_id", hobby.getId());
            context.startActivity(intent);
        });
        // Listener eliminar
        holder.btnDeleteHobby.setOnClickListener(v -> mostrarDialogoEliminar(hobby));
    }

    @Override
    public int getItemCount() {
        return hobbies.size();
    }

    private void mostrarDialogoEliminar(Hobby hobby) {
        new AlertDialog.Builder(context)
                .setTitle("Eliminar Hobby")
                .setMessage("¿Estás seguro de que deseas eliminar este hobby?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    dbHelper.deleteHobby(hobby.getId());
                    int position = hobbies.indexOf(hobby);
                    hobbies.remove(position);
                    notifyItemRemoved(position);
                })
                .setNegativeButton("No", null)
                .show();
    }

    static class HobbyViewHolder extends RecyclerView.ViewHolder {
        TextView tvHobbyName, tvHobbyDifficulty, tvHobbyDate;
        View btnEditHobby, btnDeleteHobby;
        HobbyViewHolder(View itemView) {
            super(itemView);
            tvHobbyName = itemView.findViewById(R.id.tvHobbyName);
            tvHobbyDifficulty = itemView.findViewById(R.id.tvHobbyDifficulty);
            tvHobbyDate = itemView.findViewById(R.id.tvHobbyDate);
            btnEditHobby = itemView.findViewById(R.id.btnEditHobby);
            btnDeleteHobby = itemView.findViewById(R.id.btnDeleteHobby);
        }
    }
}
