package com.example.estacionambiental;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class HumidityChartView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final List<Float> datos = new ArrayList<>();

    public HumidityChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        // Valores de ejemplo solo para la vista previa del editor XML.
        if (isInEditMode()) {
            datos.add(35f); datos.add(48f); datos.add(42f);
            datos.add(57f); datos.add(51f); datos.add(68f);
        }
    }

    public void addValue(float value) {
        datos.add(value);
        if (datos.size() > 12) datos.remove(0);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float left = 10, right = getWidth() - 10, top = 12, bottom = getHeight() - 12;

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.2f);
        paint.setColor(0xFFE6ECE7);
        for (int i = 1; i <= 3; i++) {
            float y = top + (bottom - top) * i / 4f;
            canvas.drawLine(left, y, right, y, paint);
        }

        if (datos.size() < 2) return;
        Path path = new Path();
        for (int i = 0; i < datos.size(); i++) {
            float x = left + (right - left) * i / (datos.size() - 1f);
            float y = bottom - (Math.max(0, Math.min(100, datos.get(i))) / 100f) * (bottom - top);
            if (i == 0) path.moveTo(x, y); else path.lineTo(x, y);
        }
        paint.setColor(0xFF368568);
        paint.setStrokeWidth(3.5f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        canvas.drawPath(path, paint);
    }
}
