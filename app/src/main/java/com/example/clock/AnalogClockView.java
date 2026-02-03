package com.example.clock;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;

import java.util.Calendar;

public class AnalogClockView extends View {

    private Paint circlePaint;
    private Paint hourPaint;
    private Paint minutePaint;
    private Paint secondPaint;
    private Paint centerPaint;

    public AnalogClockView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        circlePaint.setStyle(Paint.Style.STROKE);
        circlePaint.setStrokeWidth(8);
        circlePaint.setColor(Color.WHITE);

        hourPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        hourPaint.setStrokeWidth(12);
        hourPaint.setColor(Color.WHITE);

        minutePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        minutePaint.setStrokeWidth(8);
        minutePaint.setColor(Color.WHITE);

        secondPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        secondPaint.setStrokeWidth(4);
        secondPaint.setColor(Color.RED);

        centerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerPaint.setColor(Color.WHITE);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        int radius = Math.min(w, h) / 2 - 16;

        int cx = w / 2;
        int cy = h / 2;

        // Clock circle
        canvas.drawCircle(cx, cy, radius, circlePaint);

        Calendar cal = Calendar.getInstance();

        float seconds = cal.get(Calendar.SECOND);
        float minutes = cal.get(Calendar.MINUTE) + seconds / 60f;
        float hours = cal.get(Calendar.HOUR) + minutes / 60f;

        float secAngle = seconds * 6;
        float minAngle = minutes * 6;
        float hourAngle = hours * 30;

        drawHand(canvas, cx, cy, hourAngle, radius * 0.5f, hourPaint);
        drawHand(canvas, cx, cy, minAngle, radius * 0.7f, minutePaint);
        drawHand(canvas, cx, cy, secAngle, radius * 0.85f, secondPaint);

        // Center dot
        canvas.drawCircle(cx, cy, 10, centerPaint);

        // Refresh every second
        postInvalidateDelayed(1000);
    }

    private void drawHand(Canvas canvas, int cx, int cy, float angle, float length, Paint paint) {
        double rad = Math.toRadians(angle - 90);
        float x = (float) (cx + length * Math.cos(rad));
        float y = (float) (cy + length * Math.sin(rad));
        canvas.drawLine(cx, cy, x, y, paint);
    }
}
