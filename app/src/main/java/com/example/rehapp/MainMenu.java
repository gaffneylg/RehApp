package com.example.rehapp;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.gesture.Gesture;

public class MainMenu extends MainActivity {

//    Button drag = (Button) Activity.findViewById(R.id.drag);
//    Button gesture = (Button) findViewById(R.id.gesture);
//    Button match = (Button) findViewById(R.id.match);

    public void buttonDrag (Activity view) {
//        Intent intentDrag = new Intent(this, Drag.class);
        setContentView(R.layout.menu);

        Button drag = (Button) findViewById(R.id.drag);

        //Called when user clicks Begin
        drag.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View Drag) {
                setContentView(R.layout.drag);

            }
        });

    }

//    public void buttonGesture (Activity view) {
//        Intent intentGesture = new Intent(this, Gesture.class);
//
//    }
//
//    public void buttonMatch (Activity view) {
//        Intent intentGesture = new Intent(this, Match.class);
//
//    }



}