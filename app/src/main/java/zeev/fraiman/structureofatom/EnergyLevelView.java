package zeev.fraiman.structureofatom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EnergyLevelView extends View {

    private Paint linePaint, textPaint, arrowPaint;
    private int atomicNumber = 0;
    private Map<Integer, Double> energyLevels = new HashMap<>();
    private final int[] seriesColors = {Color.MAGENTA, Color.CYAN, Color.RED, Color.GREEN, Color.YELLOW};

    public EnergyLevelView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.BLACK);
        linePaint.setStrokeWidth(3f);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(30f);

        arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        arrowPaint.setStyle(Paint.Style.STROKE);
        arrowPaint.setStrokeWidth(4f);
    }

    public void setAtomicNumber(int atomicNumber) {
        this.atomicNumber = atomicNumber;
        generateEnergyLevels();
        invalidate();
    }

    private void generateEnergyLevels() {
        energyLevels.clear();
        if (atomicNumber == 0) return;

        Map<String, Integer> config = ElectronConfigurator.configure(atomicNumber);
        int maxShell = 0;
        for (String shell : config.keySet()) {
            maxShell = Math.max(maxShell, Integer.parseInt(shell.substring(0, 1)));
        }

        // Create illustrative energy levels, up to 7 for better diagrams
        for (int i = 1; i <= Math.max(maxShell + 2, 7); i++) {
            energyLevels.put(i, -13.6 / (i * i)); // Use hydrogen-like model for illustration
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (atomicNumber == 0) return;

        int viewWidth = getWidth();
        int viewHeight = getHeight();
        float margin = 80f;
        float textMargin = 150f;

        double e_min = -14.0;
        double e_max = 0.5; // Give a bit of space at the top
        float y_max = viewHeight - margin;
        float y_min = margin;

        Map<Integer, Float> yPositions = new LinkedHashMap<>();
        List<Integer> sortedKeys = new ArrayList<>(energyLevels.keySet());
        Collections.sort(sortedKeys);

        // Draw energy levels
        for (Integer n : sortedKeys) {
            double energy = energyLevels.get(n);
            float y = (float) (y_max - ((energy - e_min) / (e_max - e_min)) * (y_max - y_min));
            yPositions.put(n, y);

            canvas.drawLine(margin, y, viewWidth - textMargin, y, linePaint);
            String label = String.format("n = %d", n);
            canvas.drawText(label, viewWidth - textMargin + 20, y + 10, textPaint);
        }

        // Draw all emission transitions
        drawAllTransitions(canvas, sortedKeys, yPositions, viewWidth, margin, textMargin);
    }

    private void drawAllTransitions(Canvas canvas, List<Integer> levels, Map<Integer, Float> yPositions, int viewWidth, float margin, float textMargin) {
        float availableWidth = viewWidth - textMargin - margin;
        int seriesCount = levels.size() -1;
        if (seriesCount <= 0) return;
        
        float seriesWidth = availableWidth / seriesCount;

        for (int i = 0; i < levels.size() - 1; i++) {
            int toN = levels.get(i);
            float x_base = margin + seriesWidth * i + seriesWidth / 2;
            int color = seriesColors[i % seriesColors.length];

            float transitionSpacing = 20f; // space between arrows in a series

            for (int j = i + 1; j < levels.size(); j++) {
                int fromN = levels.get(j);
                // Stagger arrows to prevent overlap
                float x = x_base + (j - (i + 1)) * transitionSpacing;
                drawTransition(canvas, fromN, toN, x, color, yPositions);
            }
        }
    }


    private void drawTransition(Canvas canvas, int fromN, int toN, float x, int color, Map<Integer, Float> yPositions) {
        if (!yPositions.containsKey(fromN) || !yPositions.containsKey(toN)) return;

        float startY = yPositions.get(fromN);
        float endY = yPositions.get(toN);

        arrowPaint.setColor(color);
        drawArrow(canvas, arrowPaint, x, startY, x, endY);
    }

    private void drawArrow(Canvas canvas, Paint paint, float x0, float y0, float x1, float y1) {
        Path path = new Path();
        path.moveTo(x0, y0);
        path.lineTo(x1, y1);
        float arrowHeadLength = 20;
        float dx = x1 - x0, dy = y1 - y0;
        float angle = (float) Math.atan2(dy, dx);
        path.moveTo(x1, y1);
        path.lineTo((float) (x1 - arrowHeadLength * Math.cos(angle - Math.PI / 6)), (float) (y1 - arrowHeadLength * Math.sin(angle - Math.PI / 6)));
        path.moveTo(x1, y1);
        path.lineTo((float) (x1 - arrowHeadLength * Math.cos(angle + Math.PI / 6)), (float) (y1 - arrowHeadLength * Math.sin(angle + Math.PI / 6)));
        canvas.drawPath(path, paint);
    }
}
