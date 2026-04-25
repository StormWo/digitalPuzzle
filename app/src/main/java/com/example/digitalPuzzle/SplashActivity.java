/**
 * 启动动画
 */

package com.example.digitalPuzzle;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;


public class SplashActivity extends AppCompatActivity {
    private static final int SPLASH_DELAY = 3000; // 延迟3秒
    Handler mHandler = new Handler();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        // 使用延迟启动动画
        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // 在延迟后跳转到游戏主界面
                Intent intent = new Intent();
                intent.setClass(SplashActivity.this, MenuActivity.class);
                startActivity(intent);
                finish(); // 关闭启动动画的活动
            }
        }, SPLASH_DELAY);
    }
}
