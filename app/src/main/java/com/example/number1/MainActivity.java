package com.example.number1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText studentNameInput;
    private EditText studentAgeInput;
    private EditText studentClassInput;
    private EditText parentContactInput;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        initializeFormElements();


        submitButton.setOnClickListener(v -> handleSubmission());
    }


    private void initializeFormElements() {
        studentNameInput = findViewById(R.id.student_name);
        studentAgeInput = findViewById(R.id.student_age);
        studentClassInput = findViewById(R.id.student_class);
        parentContactInput = findViewById(R.id.parent_contact);
        submitButton = findViewById(R.id.submit_button);
    }


    private void handleSubmission() {

        String studentName = studentNameInput.getText().toString().trim();
        String studentAge = studentAgeInput.getText().toString().trim();
        String studentClass = studentClassInput.getText().toString().trim();
        String parentContact = parentContactInput.getText().toString().trim();


        if (studentName.isEmpty() || studentAge.isEmpty() || 
            studentClass.isEmpty() || parentContact.isEmpty()) {
            Toast.makeText(this, R.string.error_message, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int age = Integer.parseInt(studentAge);
            if (age < 3 || age > 18) {
                Toast.makeText(this, "Please enter a valid age (3-18)", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Age must be a valid number", Toast.LENGTH_SHORT).show();
            return;
        }


        if (parentContact.length() < 10) {
            Toast.makeText(this, "Contact number must be at least 10 digits", Toast.LENGTH_SHORT).show();
            return;
        }


        String successMessage = getString(R.string.success_message, studentName);
        Toast.makeText(this, successMessage, Toast.LENGTH_LONG).show();


        clearFormFields();
    }


    private void clearFormFields() {
        studentNameInput.setText("");
        studentAgeInput.setText("");
        studentClassInput.setText("");
        parentContactInput.setText("");
        

        studentNameInput.requestFocus();
    }
}