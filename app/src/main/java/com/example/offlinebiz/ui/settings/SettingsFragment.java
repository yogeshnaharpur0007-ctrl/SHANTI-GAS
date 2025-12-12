package com.example.offlinebiz.ui.settings;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.offlinebiz.R;
import com.example.offlinebiz.utils.BackupManager;

public class SettingsFragment extends Fragment {

    private ActivityResultLauncher<Intent> exportLauncher;
    private ActivityResultLauncher<Intent> importLauncher;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        exportLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    BackupManager.exportBackup(getContext(), uri, new BackupManager.Callback() {
                        @Override public void onSuccess() { Toast.makeText(getContext(), "Backup Successful", Toast.LENGTH_SHORT).show(); }
                        @Override public void onError(String error) { Toast.makeText(getContext(), "Error: " + error, Toast.LENGTH_SHORT).show(); }
                    });
                }
            }
        );

        importLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    BackupManager.importBackup(getContext(), uri, new BackupManager.Callback() {
                        @Override public void onSuccess() { Toast.makeText(getContext(), "Restore Successful", Toast.LENGTH_SHORT).show(); }
                        @Override public void onError(String error) { Toast.makeText(getContext(), "Error: " + error, Toast.LENGTH_SHORT).show(); }
                    });
                }
            }
        );

        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        Button btnBackup = view.findViewById(R.id.btn_backup);
        Button btnRestore = view.findViewById(R.id.btn_restore);
        
        btnBackup.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            intent.putExtra(Intent.EXTRA_TITLE, "biz_backup_" + System.currentTimeMillis() + ".json");
            exportLauncher.launch(intent);
        });

        btnRestore.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("application/json");
            importLauncher.launch(intent);
        });
    }
}
