package com.example.appmerca1a;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private TextInputLayout tilEmail, tilPassword;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        // Inputs
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        // Layouts para errores elegantes
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);

        progressBar = findViewById(R.id.progressBar);

        findViewById(R.id.btnLogin).setOnClickListener(v -> iniciarSesion());

        findViewById(R.id.tvRegister).setOnClickListener(v ->
                startActivity(new Intent(this, Register.class))
        );

        findViewById(R.id.tvForgotPassword).setOnClickListener(v ->
                recuperarPassword()
        );
    }

    private void iniciarSesion() {

        limpiarErrores();

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        boolean valido = true;

        // VALIDACIONES
        if (email.isEmpty()) {
            tilEmail.setError("Ingrese su email");
            valido = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError("Email inválido");
            valido = false;
        }

        if (password.isEmpty()) {
            tilPassword.setError("Ingrese su contraseña");
            valido = false;
        }

        if (!valido) return;

        // Mostrar loading
        progressBar.setVisibility(View.VISIBLE);

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    progressBar.setVisibility(View.GONE);

                    if (task.isSuccessful()) {

                        Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show();

                        startActivity(new Intent(this, Welcome.class));
                        finish();

                    } else {

                        String error = task.getException() != null
                                ? task.getException().getMessage()
                                : "Error al iniciar sesión";

                        Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void recuperarPassword() {

        String email = etEmail.getText().toString().trim();

        if (email.isEmpty()) {
            tilEmail.setError("Ingrese su email para recuperar contraseña");
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    progressBar.setVisibility(View.GONE);

                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Correo enviado para restablecer contraseña", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "Error al enviar correo", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void limpiarErrores() {
        tilEmail.setError(null);
        tilPassword.setError(null);
    }
}