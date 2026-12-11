package com.example.eswachta;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class registerPage extends AppCompatActivity {
    TextView register;
    EditText name, username, pass, number;
    Button nextBtn;
    String myName, email, password, mobile;

    FirebaseAuth mAuth;
    DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_page);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Firebase setup
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference("Users");

        nextBtn = findViewById(R.id.RegisterButton);
        register = findViewById(R.id.LoginText);
        name = findViewById(R.id.name);
        username = findViewById(R.id.email);
        pass = findViewById(R.id.password);
        number = findViewById(R.id.mobile);

        register.setOnClickListener(v -> {
            Intent login = new Intent(registerPage.this, MainActivity.class);
            startActivity(login);
        });

        nextBtn.setOnClickListener(v -> {
            myName = name.getText().toString().trim();
            email = username.getText().toString().trim();
            password = pass.getText().toString().trim();
            mobile = number.getText().toString().trim();

            if (myName.isEmpty() || email.isEmpty() || password.isEmpty() || mobile.isEmpty()) {
                Toast.makeText(registerPage.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (mobile.length() != 10) {
                Toast.makeText(registerPage.this, "Enter a valid 10-digit mobile number", Toast.LENGTH_SHORT).show();
                return;
            }

            // Register user with Firebase Auth
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            String uid = user.getUid();

                            // Save user profile in Firebase Database
                            UserProfile profile = new UserProfile(myName, email, mobile);
                            mDatabase.child(uid).setValue(profile);

                            Toast.makeText(registerPage.this, "Registered Successfully", Toast.LENGTH_SHORT).show();

                            Intent address = new Intent(registerPage.this, selectAddress.class);
                            startActivity(address);
                            finish();
                        } else {
                            Toast.makeText(registerPage.this, "Registration Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
