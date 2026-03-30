package com.example.registrationform;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Button btnRegister = findViewById(R.id.btnRegister);
        btnRegister.setOnClickListener(v -> {
            if (validateHobbies()) {
                showConfirmationDialog();
            } else {
                Toast.makeText(this, "Pilih minimal 3-4 hobi!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateHobbies() {
        int count = 0;
        if (((CheckBox) findViewById(R.id.cbHobby1)).isChecked()) count++;
        if (((CheckBox) findViewById(R.id.cbHobby2)).isChecked()) count++;
        if (((CheckBox) findViewById(R.id.cbHobby3)).isChecked()) count++;
        if (((CheckBox) findViewById(R.id.cbHobby4)).isChecked()) count++;
        if (((CheckBox) findViewById(R.id.cbHobby5)).isChecked()) count++;
        
        return count >= 3;
    }

    private void showConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Konfirmasi");
        builder.setMessage("Apakah data ini sudah benar?");
        
        builder.setPositiveButton("Yes", (dialog, which) -> {
            Toast.makeText(this, "Pendaftaran Berhasil!", Toast.LENGTH_SHORT).show();
            finish(); 
        });

        builder.setNegativeButton("No", (dialog, which) -> {
            dialog.dismiss();
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}