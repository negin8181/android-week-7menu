
package com.example.project;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;

import java.util.Locale;

public class ColorSetting {

    private final Context context;
    private final ActionBar actionBar;

    private final int[] color = {0, 255, 0};

    public ColorSetting(Context context, ActionBar actionBar) {
        this.context = context;
        this.actionBar = actionBar;
    }

    public void setColor() {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.color_dialog, null);

        TextView textView1 =
                view.findViewById(R.id.redText);

        TextView textView2 =
                view.findViewById(R.id.greenText);

        TextView textView3 =
                view.findViewById(R.id.blueText);

        Button button =
                view.findViewById(R.id.button);

        SeekBar seekBar1 =
                view.findViewById(R.id.redBar);

        SeekBar seekBar2 =
                view.findViewById(R.id.greenBar);

        SeekBar seekBar3 =
                view.findViewById(R.id.blueBar);

        // 현재 RGB 값
        seekBar1.setProgress(color[0]);
        seekBar2.setProgress(color[1]);
        seekBar3.setProgress(color[2]);

        // 선택 중인 색상
        final int[] selectedColor = color.clone();

        // Red SeekBar
        seekBar1.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        selectedColor[0] = progress;

                        changeColor(
                                button,
                                textView1,
                                textView2,
                                textView3,
                                selectedColor
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );

        // Green SeekBar
        seekBar2.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        selectedColor[1] = progress;

                        changeColor(
                                button,
                                textView1,
                                textView2,
                                textView3,
                                selectedColor
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );

        // Blue SeekBar
        seekBar3.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        selectedColor[2] = progress;

                        changeColor(
                                button,
                                textView1,
                                textView2,
                                textView3,
                                selectedColor
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );

        // AlertDialog 생성
        AlertDialog.Builder dialog =
                new AlertDialog.Builder(context);

        dialog.setTitle(
                "ActionBar 배경색을 선택해주세요"
        );

        dialog.setView(view);

        // 확인 버튼
        dialog.setPositiveButton(
                "확인",
                (dialogInterface, which) -> {

                    System.arraycopy(
                            selectedColor,
                            0,
                            color,
                            0,
                            3
                    );

                    int current = Color.rgb(
                            color[0],
                            color[1],
                            color[2]
                    );

                    if (actionBar != null) {
                        actionBar.setBackgroundDrawable(
                                new ColorDrawable(current)
                        );
                    }
                }
        );

        // 취소 버튼
        dialog.setNegativeButton(
                "취소",
                (dialogInterface, which) -> {
                    dialogInterface.dismiss();
                }
        );

        dialog.setCancelable(false);

        // 초기 미리보기 색상 적용
        changeColor(
                button,
                textView1,
                textView2,
                textView3,
                selectedColor
        );

        dialog.show();
    }

    // RGB 색상 변경 및 미리보기
    private void changeColor(
            Button button,
            TextView textView1,
            TextView textView2,
            TextView textView3,
            int[] values) {

        int current = Color.rgb(
                values[0],
                values[1],
                values[2]
        );

        // RGB 숫자 표시
        textView1.setText(
                String.format(
                        Locale.US,
                        "Red : %d (%02X)",
                        values[0],
                        values[0]
                )
        );

        textView2.setText(
                String.format(
                        Locale.US,
                        "Green : %d (%02X)",
                        values[1],
                        values[1]
                )
        );

        textView3.setText(
                String.format(
                        Locale.US,
                        "Blue : %d (%02X)",
                        values[2],
                        values[2]
                )
        );

        // 미리보기 버튼 색상 변경
        button.setBackgroundTintList(
                ColorStateList.valueOf(current)
        );

        // 버튼 글자 색상 자동 조절
        double brightness =
                0.299 * values[0]
                        + 0.587 * values[1]
                        + 0.114 * values[2];

        if (brightness > 150) {
            button.setTextColor(Color.BLACK);
        } else {
            button.setTextColor(Color.WHITE);
        }
    }
}
