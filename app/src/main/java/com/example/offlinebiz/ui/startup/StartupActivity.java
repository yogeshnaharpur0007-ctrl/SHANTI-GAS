package com.example.offlinebiz.ui.startup;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.offlinebiz.R;
import com.example.offlinebiz.ui.MainActivity;
import com.google.android.material.textfield.TextInputEditText;

public class StartupActivity extends AppCompatActivity {

    private SharedPreferences prefs;
    private static final String PREF_NAME = "BizAppPrefs";
    private static final String KEY_IS_SETUP = "is_setup";
    private static final String KEY_PIN = "user_pin";
    
    // UI Elements
    private TextInputEditText etPin, etUsername, etPassword;
    private Button btnAction;
    private TextView tvTitle, tvSwitch;
    private LinearLayout layoutSignup;
    
    private boolean isSetupMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_startup);

        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        
        // Check if app is already setup
        boolean isAppSetup = prefs.getBoolean(KEY_IS_SETUP, false);

        etPin = findViewById(R.id.et_pin);
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnAction = findViewById(R.id.btn_action);
        tvTitle = findViewById(R.id.tv_title);
        tvSwitch = findViewById(R.id.tv_switch_mode);
        layoutSignup = findViewById(R.id.layout_signup);

        if (!isAppSetup) {
            // First run, force setup
            setSetupMode();
            tvSwitch.setVisibility(View.GONE);
        } else {
            setLoginMode();
        }

        btnAction.setOnClickListener(v -> handleAction());
    }

    private void setSetupMode() {
        isSetupMode = true;
        tvTitle.setText("Setup Offline Account");
        layoutSignup.setVisibility(View.VISIBLE);
        btnAction.setText("Create Account");
    }

    private void setLoginMode() {
        isSetupMode = false;
        tvTitle.setText("Login");
        layoutSignup.setVisibility(View.GONE);
        btnAction.setText("Unlock");
    }

    private void handleAction() {
        String pin = etPin.getText().toString();
        
        if (pin.length() != 4) {
            Toast.makeText(this, "PIN must be 4 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isSetupMode) {
            String user = etUsername.getText().toString();
            String pass = etPassword.getText().toString();
            
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save credentials (mock hashing for demo, use EncryptedSharedPreferences in prod)
            prefs.edit()
                .putBoolean(KEY_IS_SETUP, true)
                .putString(KEY_PIN, pin)
                .apply();
                
            Toast.makeText(this, "Setup Complete!", Toast.LENGTH_SHORT).show();
            startMain();
        } else {
            // Login Check
            String savedPin = prefs.getString(KEY_PIN, "");
            if (pin.equals(savedPin)) {
                startMain();
            } else {
                Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void startMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
