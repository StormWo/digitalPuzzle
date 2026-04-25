/**
 * 5×5的数字华容道
 */

package com.example.digitalPuzzle.game;


import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;

//import android.support.v7.app.AppCompatActivity;

import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.digitalPuzzle.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FiveActivity extends AppCompatActivity {
    private static final String TAG = "FourActivity";

    private static int BOARD_SIZE = 5;

    String puzzleColor = "#D6974A";     //棋子颜色

    private static final int[][] dir = new int[][] {{1,0}, {-1,0}, {0,1}, {0,-1}};

    private List<Button> tiles;
    private GridLayout board;//棋盘
    private Button restartBtn;//刷新按钮
    private TextView tvEnd;

    private Button helpBtn;//帮助按钮
    private Dialog helpDialog;

    private TextView stepTextView;//步数显示
    private int steps;//步数

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        //隐藏标题框
        getSupportActionBar().hide();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_five);

        board = findViewById(R.id.board);
        restartBtn = findViewById(R.id.restart);

        //用于关闭窗口
        Button backButton = findViewById(R.id.back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // 关闭当前活动
            }
        });

        //用于弹出帮助窗口
        helpBtn = findViewById(R.id.help);
        helpDialog = new Dialog(this);

        //计时
        stepTextView = findViewById(R.id.stepTextView);
        steps = 0;


        restartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initBoard();
            }
        });
        tvEnd = findViewById(R.id.tvEnd);
        initBoard();
    }

    @SuppressLint("ResourceAsColor")
    public void initBoard() {

        //计时计步
        steps = 0;
        stepTextView.setText("步数: 0");

        tiles = new ArrayList<>();//拼图
        board.removeAllViews();
        List<Integer> tileList = new ArrayList<>();

        for(int i = 0; i < BOARD_SIZE * BOARD_SIZE; i++) {
            tileList.add(i);
        }

        int verification; //逆序数与空格行数相加的验证值

        Collections.shuffle(tileList);  //  打乱顺序


        //奇数阶数字华容道和偶数阶数字华容道的校验方式不同
        int inversionCount;
        do{
            Collections.shuffle(tileList); //  打乱顺序
            inversionCount = calculateInversionCount(tileList);
        } while(inversionCount % 2 != 0);



        //给帮助按钮添加监听
        helpBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.help) {
                    showPopupWindow();
                }

            }
        });


        for(int i = 0; i < BOARD_SIZE * BOARD_SIZE; i++) {

            //每一块拼图样式，在styles.xml里以及设置了buttonTil的样式，但在这里新建变量时，部分属性发生冲突，所以要使用layoutParams类新设定部分属性。
            Button tileBtn = new Button(new ContextThemeWrapper(this,R.style.buttonTil));

            // 创建一个新的 GridLayout.LayoutParams 对象
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();

// 设置按钮之间的间距
            int margin = getResources().getDimensionPixelSize(R.dimen.tile_margin);
            layoutParams.setMargins(margin, margin, margin, margin);

// 计算按钮的宽度和高度
            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int buttonSize =  (screenWidth - (BOARD_SIZE * 2) * margin ) / BOARD_SIZE;
            layoutParams.width = buttonSize;
            layoutParams.height = buttonSize;

// 应用布局参数到按钮
            tileBtn.setLayoutParams(layoutParams);

//             设置按钮的背景颜色
            tileBtn.setBackgroundColor(Color.parseColor(puzzleColor));


            if(tileList.get(i) == BOARD_SIZE*BOARD_SIZE - 1) {
                tileBtn.setText("");
                // 设置背景为透明
                tileBtn.setBackgroundColor(Color.TRANSPARENT);
            } else {
                tileBtn.setText(Integer.toString(tileList.get(i)+1));
                tileBtn.setBackgroundColor(Color.parseColor(puzzleColor)); // 设置背景颜色
            }
            tileBtn.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("ResourceType")
                @Override
                public void onClick(View view) {
                    Button btn = (Button) view;

                    if(btn.getText().toString().equals("")) {
                        return;
                    }
                    for(int i = 0; i < BOARD_SIZE * BOARD_SIZE; i++) {
                        if(view == tiles.get(i)) {
                            Log.d(TAG, "click on: " + btn.getText());
                            int x = i / BOARD_SIZE;
                            int y = i % BOARD_SIZE;
                            Log.d(TAG, "pos: " + x + "," + y);
                            moveTile(x, y);
                            checkFinish();
                        }
                    }
                }
            });


            tiles.add(tileBtn);
            board.addView(tileBtn);
            setBoardEnable(true);
            setFinishText(false);
        }
    }


    private void moveTile(int x, int y) {
        int tileToMove = x * BOARD_SIZE + y;
        for(int i = 0; i < dir.length; i++) {
            int x1 = x + dir[i][0];
            int y1 = y + dir[i][1];
            if(x1 < 0 || x1 >= BOARD_SIZE || y1 < 0 || y1 >= BOARD_SIZE) {
                continue;
            }
            int index = x1 * BOARD_SIZE + y1;
            if(tiles.get(index).getText().toString().equals("")) {
                //步数加一
                steps++;
                stepTextView.setText("步数: " + steps);

                Log.d(TAG, "Empty: " + dir[i][0] + "," + dir[i][1]);
                // swap
                String num = tiles.get(tileToMove).getText().toString();
                tiles.get(index).setText(num);
                tiles.get(tileToMove).setText("");

                tiles.get(tileToMove).setBackgroundColor(Color.TRANSPARENT); // 设置移动前的按钮背景为透明

                tiles.get(index).setBackgroundColor(Color.parseColor(puzzleColor)); // 设置移动后的按钮背景颜色


                break;
            }
        }
    }

    private void checkFinish() {
        boolean finish = true;
        for(int i = 0; i < tiles.size()-1; i++) {
            String num = tiles.get(i).getText().toString();
            if(num.equals("") || Integer.parseInt(num) != i+1) {
                finish = false;
            }
        }

        if(finish) {
            Log.d(TAG, "还原成功！");
            setFinishText(true);//设置胜利页面
            setBoardEnable(false);//设置棋盘不能操作
        }
    }

    private void setFinishText(boolean enable) {
        if(enable) {
            tvEnd.setVisibility(View.VISIBLE);
        } else {
            tvEnd.setVisibility(View.INVISIBLE);
        }
    }

    private void setBoardEnable(boolean enable) {
        for(int i = 0; i < tiles.size(); i++) {
            tiles.get(i).setEnabled(enable);
        }
    }

//    计算验证值
    private int calculateVerification(List<Integer> list) {
        int index = list.indexOf(15);
        int row = 1 + index / 4; // 因为是四行四列的矩阵，所以行数 = 元素在列表中的索引除以4

        int inversionCount = 0;
        int size = list.size();
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (list.get(i) == 15 || list.get(j) == 15) {
                    continue; // 跳过数值为 15 的元素
                }
                if (list.get(i) > list.get(j)) {
                    inversionCount++;
                }
            }
        }
        return inversionCount + row;
    }


    //计算逆序数
    private int calculateInversionCount(List<Integer> list) {
        int inversionCount = 0;
        int size = list.size();
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (list.get(i) == (BOARD_SIZE*BOARD_SIZE-1) || list.get(j) == (BOARD_SIZE*BOARD_SIZE-1)) {
                    continue; // 跳过数值为 15 的元素
                }
                if (list.get(i) > list.get(j)) {
                    inversionCount++;
                }
            }
        }
        return inversionCount;
    }
    //打开帮助窗口
    private void showPopupWindow() {
        // 创建弹出窗口的布局视图
        View popupView = getLayoutInflater().inflate(R.layout.activity_help, null);

        // 创建弹出窗口
        PopupWindow popupWindow = new PopupWindow(popupView, ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT, true);
        popupWindow.setWidth(600); // 设置宽度为900dp
        popupWindow.setHeight(1200); // 设置高度为1800dp
        popupWindow.setOutsideTouchable(true); // 点击窗口外部可关闭窗口

        // 显示弹出窗口
        popupWindow.showAtLocation(board, Gravity.CENTER, 0, 0);
    }

    //计算dp转换为px
    private int dpToPx(int dp) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, displayMetrics));
    }


}
