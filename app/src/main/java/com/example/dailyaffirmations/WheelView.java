package com.example.dailyaffirmations;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class WheelView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final String[] colors = {
            "#FFD1DC", "#FFE5B4", "#FFF5BA", "#C1E1C1", "#BDE0FE", "#D7C4F2"
    };

    public WheelView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float w = getWidth();
        float h = getHeight();
        float slice = 360f / colors.length;

        for (int i = 0; i < colors.length; i++) {
            paint.setColor(Color.parseColor(colors[i]));
            canvas.drawArc(0, 0, w, h, i * slice, slice, true, paint);
        }

        paint.setColor(Color.WHITE);
        canvas.drawCircle(w / 2, h / 2, w / 12, paint);
    }
}