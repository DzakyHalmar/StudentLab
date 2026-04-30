package com.ubl.studentlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Input fields
        EditText txtFullName = findViewById(R.id.txt_fullname);
        EditText txtPassword = findViewById(R.id.txt_password);
        EditText txtEmail = findViewById(R.id.txt_email);
        EditText txtAddress = findViewById(R.id.txt_address);
        Spinner spinnerJurusan = findViewById(R.id.spinner_jurusan);
        RadioGroup rgSemester = findViewById(R.id.rg_semester);
        CheckBox cbAgreement = findViewById(R.id.cb_agreement);
        Button btnRegister = findViewById(R.id.btn_register);

        // Error fields
        TextView errorJurusan = findViewById(R.id.error_jurusan);
        TextView errorSemester = findViewById(R.id.error_semester);
        TextView errorAgreement = findViewById(R.id.error_agreement);

        // Result fields
        LinearLayout resultContainer = findViewById(R.id.result_container);
        TextView resNama = findViewById(R.id.res_nama);
        TextView resEmail = findViewById(R.id.res_email);
        TextView resAddress = findViewById(R.id.res_address);
        TextView resJurusan = findViewById(R.id.res_jurusan);
        TextView resSemester = findViewById(R.id.res_semester);

        btnRegister.setOnClickListener(v -> {
            // Reset errors and result
            errorJurusan.setVisibility(View.GONE);
            errorSemester.setVisibility(View.GONE);
            errorAgreement.setVisibility(View.GONE);
            resultContainer.setVisibility(View.GONE);

            String name = txtFullName.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();
            String email = txtEmail.getText().toString().trim();
            String address = txtAddress.getText().toString().trim();
            int selectedSemesterId = rgSemester.getCheckedRadioButtonId();
            boolean isAgreed = cbAgreement.isChecked();

            boolean isValid = true;

            // 1. All fields must be filled (Toast)
            if (name.isEmpty() || password.isEmpty() || email.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, R.string.error_all_fields, Toast.LENGTH_SHORT).show();
                isValid = false;
            }

            // 2. Spinner validation
            if (spinnerJurusan.getSelectedItemPosition() == 0) {
                errorJurusan.setText(R.string.error_pilih_jurusan);
                errorJurusan.setVisibility(View.VISIBLE);
                isValid = false;
            }

            // 3. RadioButton validation
            if (selectedSemesterId == -1) {
                errorSemester.setText(R.string.error_pilih_semester);
                errorSemester.setVisibility(View.VISIBLE);
                isValid = false;
            }

            // 4. CheckBox validation
            if (!isAgreed) {
                errorAgreement.setText(R.string.error_agreement);
                errorAgreement.setVisibility(View.VISIBLE);
                isValid = false;
            }

            if (isValid) {
                // Populate result
                resNama.setText(name);
                resEmail.setText(email);
                resAddress.setText(address);
                resJurusan.setText(spinnerJurusan.getSelectedItem().toString());
                
                RadioButton rbSelected = findViewById(selectedSemesterId);
                resSemester.setText(rbSelected.getText().toString());

                // Show result container
                resultContainer.setVisibility(View.VISIBLE);
                Toast.makeText(this, R.string.registration_success, Toast.LENGTH_SHORT).show();
            }
        });
    }
}