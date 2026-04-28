package com.example.appmerca1a;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class Register extends AppCompatActivity {

    private TextInputEditText etNombre, etEmail, etPassword, etConfPassword;
    private TextInputLayout tilNombre, tilEmail, tilPassword, tilConfPassword;
    private CheckBox cbTerms;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference("Usuarios");

        // Inputs
        etNombre = findViewById(R.id.etNombre);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfPassword = findViewById(R.id.etConfPassword);

        // Layouts (para errores elegantes)
        tilNombre = findViewById(R.id.tilFullName);
        tilEmail = findViewById(R.id.tilEmailRegister);
        tilPassword = findViewById(R.id.tilPasswordRegister);
        tilConfPassword = findViewById(R.id.tilConfirmPassword);

        cbTerms = findViewById(R.id.cbTerms);
        progressBar = findViewById(R.id.progressBar);

        findViewById(R.id.btnRegistrar).setOnClickListener(v -> registrarUsuario());

        findViewById(R.id.tvSignIn).setOnClickListener(v ->
                startActivity(new Intent(this, Login.class))
        );

        findViewById(R.id.btnRetroceder).setOnClickListener(v -> finish());
    }

    private void registrarUsuario() {

        // Limpiar errores previos
        limpiarErrores();

        String nombre = etNombre.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confPassword = etConfPassword.getText().toString().trim();

        boolean valido = true;

        // VALIDACIONES
        if (nombre.isEmpty()) {
            tilNombre.setError("Ingrese su nombre");
            valido = false;
        }

        if (email.isEmpty()) {
            tilEmail.setError("Ingrese su email");
            valido = false;
        }

        if (password.length() < 6) {
            tilPassword.setError("Mínimo 6 caracteres");
            valido = false;
        }

        if (!password.equals(confPassword)) {
            tilConfPassword.setError("Las contraseñas no coinciden");
            valido = false;
        }

        if (!cbTerms.isChecked()) {
            Toast.makeText(this, "Debe aceptar los términos", Toast.LENGTH_SHORT).show();
            valido = false;
        }

        if (!valido) return;

        // Mostrar loading
        progressBar.setVisibility(View.VISIBLE);

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    progressBar.setVisibility(View.GONE);

                    if (task.isSuccessful()) {

                        String idUsuario = mAuth.getCurrentUser().getUid();

                        Map<String, Object> map = new HashMap<>();
                        map.put("nombre", nombre);
                        map.put("email", email);

                        mDatabase.child(idUsuario).setValue(map)
                                .addOnCompleteListener(task1 -> {

                                    if (task1.isSuccessful()) {

                                        Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show();

                                        startActivity(new Intent(this, Welcome.class));
                                        finish();

                                    } else {
                                        Toast.makeText(this, "Error al guardar datos", Toast.LENGTH_SHORT).show();
                                    }
                                });

                    } else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void limpiarErrores() {
        tilNombre.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);
        tilConfPassword.setError(null);
    }
}