package com.devpro.adr58_nguyenducmanh_day3;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imgCover;
    private ImageView imgAvatar;
    private ImageButton btnBack;
    private ImageButton btnEdit;
    private ImageButton btnSearch;
    private ImageButton btnCameraAvatar;
    private ImageButton btnCameraCover;
    private Button btnDashboard;
    private Button btnReel;
    private Button btnMore;
    private TextView tvName;
    private TextView tvFollowInfo;
    private TextView tabBaiViet;
    private TextView tabGioiThieu;
    private TextView tabReels;
    private TextView tabAnh;
    private LinearLayout layoutIntro;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        imgCover        = findViewById(R.id.imgCover);
        imgAvatar       = findViewById(R.id.imgAvatar);
        btnBack         = findViewById(R.id.btnBack);
        btnEdit         = findViewById(R.id.btnEdit);
        btnSearch       = findViewById(R.id.btnSearch);
        btnCameraAvatar = findViewById(R.id.btnCameraAvatar);
        btnCameraCover  = findViewById(R.id.btnCameraCover);
        btnDashboard    = findViewById(R.id.btnDashboard);
        btnReel         = findViewById(R.id.btnReel);
        btnMore         = findViewById(R.id.btnMore);
        tvName          = findViewById(R.id.tvName);
        tvFollowInfo    = findViewById(R.id.tvFollowInfo);
        tabBaiViet      = findViewById(R.id.tabBaiViet);
        tabGioiThieu    = findViewById(R.id.tabGioiThieu);
        tabReels        = findViewById(R.id.tabReels);
        tabAnh          = findViewById(R.id.tabAnh);
        layoutIntro = findViewById(R.id.layoutIntro);
        // back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // Tab
        tabBaiViet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTabSelected(tabBaiViet);
            }
        });

        tabGioiThieu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTabSelected(tabGioiThieu);
            }
        });

        tabReels.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTabSelected(tabReels);
            }
        });

        tabAnh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setTabSelected(tabAnh);
            }
        });

        //  Dashboard
        btnDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        // Sự kiện Reel
        btnReel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // TODO: tạo thước phim
            }
        });
        layoutIntro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // todo: xem thêm sau

            }
        });    }

    // Hàm đổi màu tab được chọn
    private void setTabSelected(TextView selectedTab) {
        TextView[] tabs = {tabBaiViet, tabGioiThieu, tabReels, tabAnh};
        for (TextView tab : tabs) {
            tab.setTextColor(getResources().getColor(android.R.color.darker_gray));
            tab.setTextSize(15);
        }
        selectedTab.setTextColor(getResources().getColor(R.color.facebook_blue));
        selectedTab.setTextSize(15);
    }
}