/**
 * 主菜单
 */


package com.example.digitalPuzzle;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.digitalPuzzle.game.FiveActivity;
import com.example.digitalPuzzle.game.FourActivity;
import com.example.digitalPuzzle.game.ThreeActivity;

public class MenuActivity extends Activity {

    private TextView toThree;
    private TextView toFour;
    private TextView toFive;
    private TextView toSix;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        toThree = (TextView) findViewById(R.id.threeThree);
        toFour = (TextView) findViewById(R.id.fourFour);
        toFive = (TextView) findViewById(R.id.fiveFive);
        toSix = (TextView) findViewById(R.id.sixSix);


        //监听3×3按钮并启动游戏
        toThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ThreeActivity.class);
                startActivity(intent);
            }
        });

        //监听4×4按钮并启动游戏
        toFour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, FourActivity.class);
                startActivity(intent);
            }
        });

        //监听5×5按钮并启动游戏
        toFive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, FiveActivity.class);
                startActivity(intent);
            }
        });

        //监听玩法按钮并并弹出窗口介绍玩法
        toSix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.sixSix)
               showPopupWindow();
            }
        });

    }

    private void showPopupWindow() {
        // 创建弹出窗口的布局视图
        View popupView = getLayoutInflater().inflate(R.layout.activity_player, null);
        // 创建弹出窗口
        PopupWindow popupWindow;
        popupWindow = new PopupWindow(popupView, ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT, true);
        popupWindow.setWidth(800); // 设置宽度为900dp
        popupWindow.setHeight(1300); // 设置高度为1800dp
        popupWindow.setOutsideTouchable(true); // 点击窗口外部可关闭窗口
        View rootView = getWindow().getDecorView().getRootView();
        // 显示弹出窗口
        popupWindow.showAtLocation(rootView, Gravity.CENTER, 0, 0);
    }
}
