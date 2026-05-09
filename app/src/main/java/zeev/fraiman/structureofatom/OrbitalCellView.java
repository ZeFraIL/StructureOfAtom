package zeev.fraiman.structureofatom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class OrbitalCellView extends View {

    private Paint boxPaint, arrowPaint;
    private int electronCount = 0; // 0: empty, 1: up, 2: up and down

    public OrbitalCellView(Context context) {
        super(context);
        init();
    }

    public OrbitalCellView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        boxPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        boxPaint.setColor(Color.BLACK);
        boxPaint.setStyle(Paint.Style.STROKE);
        boxPaint.setStrokeWidth(4f);

        arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        arrowPaint.setColor(Color.BLACK);
        arrowPaint.setStyle(Paint.Style.STROKE);
        arrowPaint.setStrokeWidth(4f);
        arrowPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setElectronCount(int count) {
        if (count >= 0 && count <= 2) {
            this.electronCount = count;
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();

        // Draw the box
        canvas.drawRect(2, 2, width - 2, height - 2, boxPaint);

        if (electronCount == 1 || electronCount == 2) {
            // Draw UP arrow
            drawArrow(canvas, width / 4f, height * 0.8f, height * 0.2f);
        }
        if (electronCount == 2) {
            // Draw DOWN arrow
            drawArrow(canvas, width * 3 / 4f, height * 0.2f, height * 0.8f);
        }
    }

    private void drawArrow(Canvas canvas, float x, float y1, float y2) {
        Path path = new Path();
        path.moveTo(x, y1);
        path.lineTo(x, y2);
        float arrowHeadLength = (y2-y1)/4f;
        path.lineTo(x - arrowHeadLength, y2 - arrowHeadLength);
        path.moveTo(x, y2);
        path.lineTo(x + arrowHeadLength, y2 - arrowHeadLength);
        canvas.drawPath(path, arrowPaint);
    }
}
