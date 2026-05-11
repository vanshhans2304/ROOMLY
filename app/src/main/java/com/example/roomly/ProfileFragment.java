package com.example.roomly;

import android.Manifest;
import android.app.Dialog;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileFragment extends Fragment {

    private TextView nameTv, emailTv;
    private ImageView profileImage;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    if (getContext() != null) {
                        Toast.makeText(getContext(), "Notifications Enabled", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    if (getContext() != null) {
                        Toast.makeText(getContext(), "Notifications Permission Denied", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    private final ActivityResultLauncher<String> storagePermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    pickImage();
                } else {
                    if (getContext() != null) {
                        Toast.makeText(getContext(), "Storage Permission Required", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    private final ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    updateProfileImage(uri);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        nameTv = view.findViewById(R.id.profile_name);
        emailTv = view.findViewById(R.id.profile_email);
        profileImage = view.findViewById(R.id.profile_image);
        MaterialButton editProfileBtn = view.findViewById(R.id.btn_edit_profile);
        MaterialButton notificationsBtn = view.findViewById(R.id.btn_notifications);
        MaterialButton logoutBtn = view.findViewById(R.id.btn_logout);
        MaterialCardView changePhotoBtn = view.findViewById(R.id.btn_change_photo);

        // Load initial profile picture
        Glide.with(this)
                .load("https://images.unsplash.com/photo-1599566150163-29194dcaad36?w=400&q=80")
                .circleCrop()
                .placeholder(android.R.drawable.ic_menu_myplaces)
                .into(profileImage);

        editProfileBtn.setOnClickListener(v -> showEditDialog());
        
        notificationsBtn.setOnClickListener(v -> checkNotificationPermission());

        changePhotoBtn.setOnClickListener(v -> checkStoragePermission());

        logoutBtn.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().finish();
                Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void checkStoragePermission() {
        String permission;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permission = Manifest.permission.READ_MEDIA_IMAGES;
        } else {
            permission = Manifest.permission.READ_EXTERNAL_STORAGE;
        }

        if (ContextCompat.checkSelfPermission(requireContext(), permission) == PackageManager.PERMISSION_GRANTED) {
            pickImage();
        } else {
            storagePermissionLauncher.launch(permission);
        }
    }

    private void pickImage() {
        galleryLauncher.launch("image/*");
    }

    private void updateProfileImage(Uri uri) {
        Glide.with(this)
                .load(uri)
                .circleCrop()
                .into(profileImage);
        Toast.makeText(getContext(), "Profile Photo Updated!", Toast.LENGTH_SHORT).show();
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.POST_NOTIFICATIONS) ==
                    PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(getContext(), "Notifications are already enabled", Toast.LENGTH_SHORT).show();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        } else {
            Toast.makeText(getContext(), "Notifications are enabled by default", Toast.LENGTH_SHORT).show();
        }
    }

    private void showEditDialog() {
        if (getContext() == null) return;
        
        final Dialog dialog = new Dialog(getContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_edit_profile);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        TextInputEditText editName = dialog.findViewById(R.id.edit_name);
        TextInputEditText editEmail = dialog.findViewById(R.id.edit_email);
        MaterialButton btnSave = dialog.findViewById(R.id.btn_save);
        MaterialButton btnCancel = dialog.findViewById(R.id.btn_cancel);

        if (editName != null) editName.setText(nameTv.getText().toString());
        if (editEmail != null) editEmail.setText(emailTv.getText().toString());

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnSave.setOnClickListener(v -> {
            if (editName == null || editEmail == null) return;
            
            String newName = editName.getText() != null ? editName.getText().toString() : "";
            String newEmail = editEmail.getText() != null ? editEmail.getText().toString() : "";

            if (!newName.isEmpty() && !newEmail.isEmpty()) {
                nameTv.setText(newName);
                emailTv.setText(newEmail);
                Toast.makeText(getContext(), "Profile Updated!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } else {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }
}
