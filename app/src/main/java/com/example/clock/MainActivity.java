package com.example.clock;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    AnalogClockView analogClock;

    boolean chatOpened = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        analogClock = findViewById(R.id.analogClock);

        analogClock.setOnClickListener(v -> openTimePicker());
    }

    private void openTimePicker() {

        TimePickerDialog dialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {

                    if (hourOfDay == 11 && minute == 11 && !chatOpened) {

                        chatOpened = true;

                        Intent intent = new Intent(MainActivity.this, ChatActivity.class);

                        // ✅ UNIQUE USER NAME (AUTO)
                        String deviceName = android.os.Build.MODEL;
                        intent.putExtra("USER_NAME", deviceName);

                        startActivity(intent);
                    }

                },
                10, 10, false
        );

        dialog.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        chatOpened = false;
    }
}
