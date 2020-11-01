package com.example.rehapp;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

public class MainActivity extends Activity {

    Button begin;
    TextView display, display2;

    //	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        begin = (Button) findViewById(R.id.bBegin);
        display = (TextView) findViewById(R.id.welcome);
        display2 = (TextView) findViewById(R.id.begin);

        //begin.setOnClickListener(this);
        //display.setOnClickListener(this);
        //display2.setOnClickListener(this);

        //Called when user clicks Begin
        begin.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View MainMenu) {
                setContentView(R.layout.menu);

            }
        });

    }

//	public void buttonBegin (Menu view) {
//		Intent intent = new Intent (this, activity_main.class);
//	}

//	@Override
//	public boolean onCreateOptionsMenu(Menu menu) {
//		// Inflate the menu; this adds items to the action bar if it is present.
//		getMenuInflater().inflate(R.menu.main, menu);
//		return true;
//		}

}