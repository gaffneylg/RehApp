package com.example.rehapp;

import android.os.Bundle;
import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import androidx.fragment.app.FragmentActivity;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Drag extends FragmentActivity {
    //    setContentView(R.layout.drag);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final Button button = (Button) findViewById(R.id.drag_button);
        final DisplayMetrics displaymetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displaymetrics);
        final Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Random R = new Random();
                        final float dx = R.nextFloat() * displaymetrics.widthPixels;
                        final float dy = R.nextFloat() * displaymetrics.heightPixels;
                        final Timer timer = new Timer();
                        button.animate()
                                .x(dx)
                                .y(dy)
                                .setDuration(0)
                                .start();
                    }
                });
            }
        }, 0, 1000);
    }
//
//
//    begin = (Button) findViewById(R.id.bBegin);
//
//    public boolean onTouch(View view, MotionEvent motionEvent) {
//        if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {
//            ClipData data = ClipData.newPlainText("", "");
//            DragShadowBuilder shadowBuilder = new View.DragShadowBuilder(
//                    view);
//            view.startDrag(data, shadowBuilder, view, 0);
//            view.setVisibility(View.INVISIBLE);
//            return true;
//        } else {
//            return false;
//        }
//    }
}