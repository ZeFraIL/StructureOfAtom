package zeev.fraiman.structureofatom;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class AtomView extends View {

    private Paint nucleusPaint, electronPaint, orbitPaint, protonPaint, neutronPaint, transitionPaint;
    private Map<String, Integer> electronConfiguration;
    private int atomicNumber;
    private int neutronCount;
    private int nucleusRadius = 60;
    private Random random = new Random();
    private ValueAnimator animator;
    private float currentAngle = 0;
    private boolean showTransitions = false;

    private List<PointF> protonPositions = new ArrayList<>();
    private List<PointF> neutronPositions = new ArrayList<>();


    public AtomView(Context context) {
        super(context);
        init();
    }

    public AtomView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        nucleusPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        nucleusPaint.setColor(Color.parseColor("#FFDDAA"));
        nucleusPaint.setStyle(Paint.Style.FILL);

        protonPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        protonPaint.setColor(Color.RED);
        protonPaint.setStyle(Paint.Style.FILL);

        neutronPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        neutronPaint.setColor(Color.DKGRAY);
        neutronPaint.setStyle(Paint.Style.FILL);

        electronPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        electronPaint.setColor(Color.BLUE);
        electronPaint.setStyle(Paint.Style.FILL);

        orbitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        orbitPaint.setColor(Color.GRAY);
        orbitPaint.setStyle(Paint.Style.STROKE);
        orbitPaint.setStrokeWidth(2f);

        transitionPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        transitionPaint.setColor(Color.GREEN);
        transitionPaint.setStyle(Paint.Style.STROKE);
        transitionPaint.setStrokeWidth(5f);
        transitionPaint.setAlpha(150);

        animator = ValueAnimator.ofFloat(0, 360);
        animator.setDuration(10000);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(animation -> {
            currentAngle = (float) animation.getAnimatedValue();
            invalidate();
        });
    }

    public void toggleTransitions() {
        showTransitions = !showTransitions;
        invalidate();
    }

    public void setAtomicNumber(int atomicNumber) {
        this.atomicNumber = atomicNumber;
        ElementData.Element element = ElementData.getInstance().getElement(atomicNumber);
        if (element != null) {
            this.neutronCount = (int) Math.round(element.getMass()) - atomicNumber;
        }
        this.electronConfiguration = ElectronConfigurator.configure(atomicNumber);

        generateNucleonPositions();
        invalidate();
    }

    private void generateNucleonPositions() {
        protonPositions.clear();
        neutronPositions.clear();
        int radius = nucleusRadius - 5;

        for (int i = 0; i < atomicNumber; i++) {
            protonPositions.add(getRandomPointInCircle(radius));
        }
        for (int i = 0; i < neutronCount; i++) {
            neutronPositions.add(getRandomPointInCircle(radius));
        }
    }

    private PointF getRandomPointInCircle(int radius) {
        double angle = random.nextDouble() * 2 * Math.PI;
        double r = Math.sqrt(random.nextDouble()) * radius;
        return new PointF((float) (r * Math.cos(angle)), (float) (r * Math.sin(angle)));
    }


    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        canvas.drawCircle(centerX, centerY, nucleusRadius, nucleusPaint);

        for (PointF point : protonPositions) {
            canvas.drawCircle(centerX + point.x, centerY + point.y, 8, protonPaint);
        }
        for (PointF point : neutronPositions) {
            canvas.drawCircle(centerX + point.x, centerY + point.y, 8, neutronPaint);
        }

        if (electronConfiguration == null) {
            return;
        }

        Map<Integer, Integer> electronsPerLayer = getElectronsPerLayer();
        List<Integer> orbitRadii = new ArrayList<>();
        int currentRadius = 100;

        for (Map.Entry<Integer, Integer> entry : electronsPerLayer.entrySet()) {
            int layerNumber = entry.getKey();
            canvas.drawCircle(centerX, centerY, currentRadius, orbitPaint);
            orbitRadii.add(currentRadius);

            if (!showTransitions) {
                int electronCount = entry.getValue();
                for (int i = 0; i < electronCount; i++) {
                    float layerSpeedFactor = 3f / layerNumber;
                    double baseAngle = 2 * Math.PI * i / electronCount;
                    double animatedAngle = Math.toRadians(currentAngle * layerSpeedFactor);
                    double finalAngle = baseAngle + animatedAngle;

                    float electronX = centerX + (float) (currentRadius * Math.cos(finalAngle));
                    float electronY = centerY + (float) (currentRadius * Math.sin(finalAngle));
                    canvas.drawCircle(electronX, electronY, 15, electronPaint);
                }
            }
            currentRadius += 60;
        }

        if (showTransitions) {
            drawTransitions(canvas, centerX, centerY, orbitRadii, electronsPerLayer);
        }
    }

    private void drawTransitions(Canvas canvas, int centerX, int centerY, List<Integer> orbitRadii, Map<Integer, Integer> electronsPerLayer) {
        if(orbitRadii.size() < 2) return; // Need at least two layers for a transition

        // Example: Transition from the outermost layer to the next one up (if space allows)
        // This is a simplification. Real transitions are more complex.
        int outerLayerIndex = orbitRadii.size() - 1;
        int innerLayerIndex = orbitRadii.size() - 2;

        // Emission: from outer to inner
        drawArrowBetweenOrbits(canvas, centerX, centerY, orbitRadii.get(outerLayerIndex), orbitRadii.get(innerLayerIndex), 45);

        // Absorption: from inner to outer
        drawArrowBetweenOrbits(canvas, centerX, centerY, orbitRadii.get(innerLayerIndex), orbitRadii.get(outerLayerIndex), -45);

    }

    private void drawArrowBetweenOrbits(Canvas canvas, float cx, float cy, float r1, float r2, float angleDegrees) {
        float angleRad = (float) Math.toRadians(angleDegrees);
        float startX = cx + (float) (r1 * Math.cos(angleRad));
        float startY = cy + (float) (r1 * Math.sin(angleRad));
        float endX = cx + (float) (r2 * Math.cos(angleRad));
        float endY = cy + (float) (r2 * Math.sin(angleRad));

        Path path = new Path();
        path.moveTo(startX, startY);
        path.lineTo(endX, endY);

        float arrowHeadLength = 20;
        float dx = endX - startX;
        float dy = endY - startY;
        float len = (float) Math.sqrt(dx*dx + dy*dy);
        float arrowAngle = (float) Math.atan2(dy, dx);

        path.moveTo(endX, endY);
        path.lineTo((float)(endX - arrowHeadLength * Math.cos(arrowAngle - Math.PI / 6)), (float)(endY - arrowHeadLength * Math.sin(arrowAngle - Math.PI / 6)));
        path.moveTo(endX, endY);
        path.lineTo((float)(endX - arrowHeadLength * Math.cos(arrowAngle + Math.PI / 6)), (float)(endY - arrowHeadLength * Math.sin(arrowAngle + Math.PI / 6)));

        canvas.drawPath(path, transitionPaint);
    }


    private Map<Integer, Integer> getElectronsPerLayer() {
        Map<Integer, Integer> perLayer = new java.util.LinkedHashMap<>();
        if (electronConfiguration == null) return perLayer;

        for (Map.Entry<String, Integer> entry : electronConfiguration.entrySet()) {
            int layerNumber = Integer.parseInt(entry.getKey().substring(0, 1));
            perLayer.put(layerNumber, perLayer.getOrDefault(layerNumber, 0) + entry.getValue());
        }
        return perLayer;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!showTransitions) {
            animator.start();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        animator.cancel();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            float x = event.getX();
            float y = event.getY();
            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            double distance = Math.sqrt(Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2));

            if (distance < nucleusRadius) {
                animator.pause();
                showNucleusInfo();
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    private void showNucleusInfo() {
        String message = "Protons: " + atomicNumber + "\n"
                + "Neutrons: " + neutronCount;

        new AlertDialog.Builder(getContext())
                .setTitle("Nucleus Composition")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> animator.resume())
                .setOnCancelListener(dialog -> animator.resume())
                .show();
    }
}
