package com.example.appmerca1a;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Welcome extends AppCompatActivity {

    private TextView tvBienvenida;
    private Button btnEmpezar;
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnEmpezar = findViewById(R.id.btnEmpezar);

        mAuth = FirebaseAuth.getInstance();

        // Verificamos que el usuario esté logueado
        if (mAuth.getCurrentUser() != null) {
            String idUsuario = mAuth.getCurrentUser().getUid();
            mDatabase = FirebaseDatabase.getInstance().getReference("Usuarios").child(idUsuario);

            obtenerInfoUsuario();
        }

        btnEmpezar.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(Welcome.this, Home.class));
            finish();
        });
    }

    private void obtenerInfoUsuario() {
        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String nombre = snapshot.child("nombre").getValue().toString();
                    tvBienvenida.setText("Hola "+ nombre);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                tvBienvenida.setText("Error al cargar datos");
            }
        });
    }
}