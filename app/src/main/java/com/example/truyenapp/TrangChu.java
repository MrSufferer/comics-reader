package com.example.truyenapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

public class TrangChu extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    String email; // Biến này sẽ lưu trạng thái đăng nhập, email != null nghĩa là đã đăng nhập.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.trangchu);

        // Nhận email từ SharedPreferences để kiểm tra trạng thái đăng nhập
        SharedPreferences sharedPreferences = getSharedPreferences("userPrefs", MODE_PRIVATE);
        email = sharedPreferences.getString("email", null); // null là giá trị mặc định nếu không có email

        // Initialize bottom navigation view
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // Set default fragment when the activity is created
        loadFragment(new HomeFragment());

        // Handle navigation item selection
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;

                switch (item.getItemId()) {
                    case R.id.hometrangchu:
                        selectedFragment = new HomeFragment();
                        break;
                    case R.id.thongbao:
                        selectedFragment = new ThongBaoFragment();
                        break;
                    case R.id.truyen:
                        selectedFragment = new TuSachFragment();
                        break;
                    case R.id.thongtin:
                        // Kiểm tra trạng thái đăng nhập từ SharedPreferences
                        SharedPreferences sharedPreferences = getSharedPreferences("loginPrefs", MODE_PRIVATE);
                        boolean isLoggedIn = sharedPreferences.getBoolean("loggedIn", false);
                        String email = sharedPreferences.getString("email", null);

                        if (isLoggedIn && email != null) { // Kiểm tra trạng thái đăng nhập đã được lưu
                            selectedFragment = new TaiKhoanFragment();
                        } else {
                            // Hiển thị thông báo yêu cầu đăng nhập
                            Toast.makeText(TrangChu.this, "Vui lòng đăng nhập để truy cập!", Toast.LENGTH_SHORT).show();
                        }
                        break;

                }

                // Chỉ load fragment khi đã chọn fragment hợp lệ
                if (selectedFragment != null) {
                    loadFragment(selectedFragment);
                }

                return true;
            }
        });
    }

    // Method to load the selected fragment
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frame_layout, fragment)
                .commit();
    }
}
