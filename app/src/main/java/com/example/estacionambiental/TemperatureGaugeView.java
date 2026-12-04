package com.example.estacionambiental;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class TemperatureGaugeView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float temperature = Float.NaN;

    public TemperatureGaugeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        if (isInEditMode()) temperature = 23.5f;
    }

    public void setTemperature(float value) {
        temperature = value;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float cx = getWidth() / 2f;
        float cy = getHeight() * 0.70f;
        float radius = Math.min(getWidth() * 0.36f, getHeight() * 0.62f);
        RectF arc = new RectF(cx - radius, cy - radius, cx + radius, cy + radius);

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(15f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(0xFFE1E9E3);
        canvas.drawArc(arc, 180, 180, false, paint);

        paint.setColor(0xFF368568);
        float sweep = Float.isNaN(temperature) ? 0 : Math.max(0, Math.min(180, temperature / 50f * 180f));
        canvas.drawArc(arc, 180, sweep, false, paint);

        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(0xFF263B31);
        paint.setTextSize(30f);
        String texto = Float.isNaN(temperature) ? "-- °C" :
                String.format(java.util.Locale.getDefault(), "%.1f °C", temperature);
        canvas.drawText(texto, cx, cy - 8, paint);
    }
}
