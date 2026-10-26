
package com.example.project;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.ToggleButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private Button popupButton;
    private ColorSetting colorSetting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ActionBar actionBar = getSupportActionBar();

        colorSetting = new ColorSetting(this, actionBar);

        // Status Bar
        CheckBox checkBox = findViewById(R.id.checkBox);

        checkBox.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {
                        checkBox.setText("StatusBar 보이기");

                        getWindow().clearFlags(
                                WindowManager.LayoutParams.FLAG_FULLSCREEN
                        );

                    } else {
                        checkBox.setText("StatusBar 감추기");

                        getWindow().setFlags(
                                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                                WindowManager.LayoutParams.FLAG_FULLSCREEN
                        );
                    }
                }
        );

        // Toolbar
        ToggleButton toggleButton =
                findViewById(R.id.toggleButton);

        toggleButton.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (actionBar != null) {
                        if (isChecked) {
                            actionBar.show();
                        } else {
                            actionBar.hide();
                        }
                    }
                }
        );

        toggleButton.performClick();

        // Context Menu
        textView = findViewById(R.id.textView);
        registerForContextMenu(textView);

        // Popup Menu
        popupButton = findViewById(R.id.button);
        popupButton.setOnClickListener(
                v -> showPopupMenu(v)
        );
    }

    // Options Menu 생성
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(
                R.menu.optionmenu,
                menu
        );
        return true;
    }

    // Options Menu 선택
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.add) {
            Toast.makeText(
                    this, "추가 선택", Toast.LENGTH_SHORT
            ).show();
            return true;

        } else if (id == R.id.reset) {
            Toast.makeText(
                    this, "초기화 선택", Toast.LENGTH_SHORT
            ).show();
            return true;

        } else if (id == R.id.about) {

            // RGB 색상 설정 창 열기
            colorSetting.setColor();
            return true;

        } else if (id == R.id.exit) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu 생성
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        if (v.getId() == R.id.textView) {
            getMenuInflater().inflate(
                    R.menu.contextmenu,
                    menu
            );

            menu.setHeaderTitle("글자 색상 선택");
        }
    }

    // Context Menu 선택
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.red) {
            textView.setTextColor(Color.RED);
            return true;

        } else if (id == R.id.green) {
            textView.setTextColor(Color.GREEN);
            return true;

        } else if (id == R.id.blue) {
            textView.setTextColor(Color.BLUE);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Popup Menu
    private void showPopupMenu(View anchor) {

        PopupMenu popupMenu = new PopupMenu(this, anchor);

        popupMenu.getMenuInflater().inflate(
                R.menu.popupmenu,
                popupMenu.getMenu()
        );

        popupMenu.setOnMenuItemClickListener(item -> {

            int id = item.getItemId();

            if (id == R.id.popup_red) {
                popupButton.setBackgroundTintList(
                        ColorStateList.valueOf(Color.RED)
                );

            } else if (id == R.id.popup_green) {
                popupButton.setBackgroundTintList(
                        ColorStateList.valueOf(Color.GREEN)
                );

            } else if (id == R.id.popup_blue) {
                popupButton.setBackgroundTintList(
                        ColorStateList.valueOf(Color.BLUE)
                );

            } else {
                return false;
            }

            item.setChecked(true);
            return true;
        });

        popupMenu.show();
    }
}
