package com.example.permissions25;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    // Request codes for permission callbacks
    private static final int CAMERA_PERMISSION_CODE = 100;
    private static final int STORAGE_PERMISSION_CODE = 101;

    // UI elements
    private TextView tvStatus;

    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Initialize UI elements ---
        tvStatus = findViewById(R.id.tvStatus);
        Button btnRequestCamera = findViewById(R.id.btnRequestCamera);
        Button btnOpenCamera = findViewById(R.id.btnOpenCamera);
        Button btnRequestStorage = findViewById(R.id.btnRequestStorage);
        Button btnOpenGallery = findViewById(R.id.btnOpenGallery);
        Button btnResetPermissions = findViewById(R.id.btnResetPermissions);

        // --- Button 1: Request Camera Permission ---
        btnRequestCamera.setOnClickListener(v -> {
            // Check if camera permission is already granted
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                // Already granted
                tvStatus.setText("Camera Permission Granted");
            } else {
                // Request camera permission from the user
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA},
                        CAMERA_PERMISSION_CODE);
            }
        });

        // --- Button 2: Open Camera ---
        btnOpenCamera.setOnClickListener(v -> {
            // First check if permission is granted
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                // Permission granted – open the camera using an intent
                tvStatus.setText("Camera Permission Granted");
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                // Make sure there is a camera app to handle the intent
                if (cameraIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(cameraIntent);
                } else {
                    Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Permission not granted
                tvStatus.setText("Permission Not Permitted");
            }
        });

        // --- Button 3: Request Storage Permission ---
        btnRequestStorage.setOnClickListener(v -> {
            // For Android 13+ (API 33), use READ_MEDIA_IMAGES instead of READ_EXTERNAL_STORAGE
            String storagePermission;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                storagePermission = Manifest.permission.READ_MEDIA_IMAGES;
            } else {
                storagePermission = Manifest.permission.READ_EXTERNAL_STORAGE;
            }

            // Check if storage permission is already granted
            if (ContextCompat.checkSelfPermission(this, storagePermission)
                    == PackageManager.PERMISSION_GRANTED) {
                tvStatus.setText("Storage Permission Granted");
            } else {
                // Request storage permission from the user
                ActivityCompat.requestPermissions(this,
                        new String[]{storagePermission},
                        STORAGE_PERMISSION_CODE);
            }
        });

        // --- Button 4: Open Storage / Gallery ---
        btnOpenGallery.setOnClickListener(v -> {
            // Determine which permission to check based on Android version
            String storagePermission;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                storagePermission = Manifest.permission.READ_MEDIA_IMAGES;
            } else {
                storagePermission = Manifest.permission.READ_EXTERNAL_STORAGE;
            }

            // Check if permission is granted
            if (ContextCompat.checkSelfPermission(this, storagePermission)
                    == PackageManager.PERMISSION_GRANTED) {
                // Permission granted – open gallery using an intent
                tvStatus.setText("Storage Permission Granted");
                Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivity(galleryIntent);
            } else {
                // Permission not granted
                tvStatus.setText("Permission Not Permitted");
            }
        });

        // --- Button 5: Reset Permissions ---
        // Opens the App Settings page so the user can manually toggle permissions
        btnResetPermissions.setOnClickListener(v -> {
            Intent settingsIntent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            settingsIntent.setData(uri);
            startActivity(settingsIntent);
            tvStatus.setText("Opened App Settings – Reset permissions manually");
        });
    }

    // --- Handle the result of permission requests ---
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        // Check which permission request this callback is for
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // User granted camera permission
                tvStatus.setText("Camera Permission Granted");
            } else {
                // User denied camera permission
                tvStatus.setText("Camera Permission Denied");
            }
        } else if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // User granted storage permission
                tvStatus.setText("Storage Permission Granted");
            } else {
                // User denied storage permission
                tvStatus.setText("Storage Permission Denied");
            }
        }
    }
}
