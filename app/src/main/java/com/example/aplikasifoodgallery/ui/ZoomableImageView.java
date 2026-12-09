package com.example.aplikasifoodgallery.ui;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/**
 * ImageView kustom yang mendukung pinch-to-zoom (1.0x hingga 4.0x),
 * drag/pan saat diperbesar, dan double-tap untuk zoom cepat atau reset.
 */
public class ZoomableImageView extends AppCompatImageView {

    public interface OnZoomChangeListener {
        void onZoomChanged(float scale);
    }

    private static final float MIN_SCALE = 1.0f;
    private static final float DOUBLE_TAP_SCALE = 2.5f;
    private static final float MAX_SCALE = 4.0f;

    private final Matrix matrix = new Matrix();
    private final float[] matrixValues = new float[9];

    private ScaleGestureDetector scaleDetector;
    private GestureDetector gestureDetector;
    private OnZoomChangeListener zoomChangeListener;

    private float baseScale = 1.0f;
    private float currentScale = MIN_SCALE;
    private float lastTouchX;
    private float lastTouchY;
    private int activePointerId = MotionEvent.INVALID_POINTER_ID;
    private boolean isDragging = false;

    public ZoomableImageView(@NonNull Context context) {
        super(context);
        init(context);
    }

    public ZoomableImageView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ZoomableImageView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        setScaleType(ScaleType.MATRIX);
        scaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDoubleTap(@NonNull MotionEvent e) {
                if (currentScale > MIN_SCALE + 0.05f) {
                    resetZoom();
                } else {
                    applyScale(DOUBLE_TAP_SCALE / currentScale, e.getX(), e.getY());
                }
                return true;
            }
        });
    }

    public void setOnZoomChangeListener(@Nullable OnZoomChangeListener listener) {
        this.zoomChangeListener = listener;
    }

    public void resetZoom() {
        resetToInitialMatrix();
        notifyZoomChanged();
    }

    @Override
    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        post(this::resetToInitialMatrix);
    }

    @Override
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        post(this::resetToInitialMatrix);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w > 0 && h > 0) {
            resetToInitialMatrix();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (getDrawable() == null) {
            return super.onTouchEvent(event);
        }

        gestureDetector.onTouchEvent(event);
        scaleDetector.onTouchEvent(event);

        ViewParent parent = getParent();
        if (parent != null) {
            boolean shouldBlockParentScroll = event.getPointerCount() > 1
                    || scaleDetector.isInProgress()
                    || currentScale > MIN_SCALE + 0.01f;
            parent.requestDisallowInterceptTouchEvent(shouldBlockParentScroll);
        }

        int action = event.getActionMasked();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                activePointerId = event.getPointerId(0);
                lastTouchX = event.getX();
                lastTouchY = event.getY();
                isDragging = currentScale > MIN_SCALE + 0.01f;
                break;

            case MotionEvent.ACTION_MOVE:
                if (isDragging && !scaleDetector.isInProgress() && currentScale > MIN_SCALE + 0.01f) {
                    int pointerIndex = event.findPointerIndex(activePointerId);
                    if (pointerIndex != -1) {
                        float x = event.getX(pointerIndex);
                        float y = event.getY(pointerIndex);
                        float dx = x - lastTouchX;
                        float dy = y - lastTouchY;
                        matrix.postTranslate(dx, dy);
                        clampTranslation();
                        setImageMatrix(matrix);
                        lastTouchX = x;
                        lastTouchY = y;
                    }
                }
                break;

            case MotionEvent.ACTION_POINTER_UP: {
                int pointerIndex = event.getActionIndex();
                int pointerId = event.getPointerId(pointerIndex);
                if (pointerId == activePointerId) {
                    int newIndex = pointerIndex == 0 ? 1 : 0;
                    lastTouchX = event.getX(newIndex);
                    lastTouchY = event.getY(newIndex);
                    activePointerId = event.getPointerId(newIndex);
                }
                break;
            }

            case MotionEvent.ACTION_UP:
                performClick();
                activePointerId = MotionEvent.INVALID_POINTER_ID;
                isDragging = false;
                if (parent != null && currentScale <= MIN_SCALE + 0.01f) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                break;

            case MotionEvent.ACTION_CANCEL:
                activePointerId = MotionEvent.INVALID_POINTER_ID;
                isDragging = false;
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                break;

            default:
                break;
        }

        return true;
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }

    private void resetToInitialMatrix() {
        Drawable drawable = getDrawable();
        int viewWidth = getWidth() - getPaddingLeft() - getPaddingRight();
        int viewHeight = getHeight() - getPaddingTop() - getPaddingBottom();
        if (drawable == null || viewWidth <= 0 || viewHeight <= 0) {
            return;
        }

        float drawableWidth = drawable.getIntrinsicWidth();
        float drawableHeight = drawable.getIntrinsicHeight();
        if (drawableWidth <= 0 || drawableHeight <= 0) {
            return;
        }

        baseScale = Math.max(viewWidth / drawableWidth, viewHeight / drawableHeight);
        currentScale = MIN_SCALE;

        float scaledWidth = drawableWidth * baseScale;
        float scaledHeight = drawableHeight * baseScale;
        float tx = (viewWidth - scaledWidth) / 2f;
        float ty = (viewHeight - scaledHeight) / 2f;

        matrix.reset();
        matrix.postScale(baseScale, baseScale);
        matrix.postTranslate(tx, ty);
        setImageMatrix(matrix);
    }

    private void applyScale(float scaleFactor, float focusX, float focusY) {
        float targetScale = currentScale * scaleFactor;
        if (targetScale < MIN_SCALE) {
            scaleFactor = MIN_SCALE / currentScale;
            currentScale = MIN_SCALE;
        } else if (targetScale > MAX_SCALE) {
            scaleFactor = MAX_SCALE / currentScale;
            currentScale = MAX_SCALE;
        } else {
            currentScale = targetScale;
        }

        matrix.postScale(scaleFactor, scaleFactor, focusX, focusY);
        clampTranslation();
        setImageMatrix(matrix);
        notifyZoomChanged();
    }

    private void clampTranslation() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        int viewWidth = getWidth() - getPaddingLeft() - getPaddingRight();
        int viewHeight = getHeight() - getPaddingTop() - getPaddingBottom();
        float drawableWidth = drawable.getIntrinsicWidth();
        float drawableHeight = drawable.getIntrinsicHeight();
        if (viewWidth <= 0 || viewHeight <= 0 || drawableWidth <= 0 || drawableHeight <= 0) {
            return;
        }

        matrix.getValues(matrixValues);
        float transX = matrixValues[Matrix.MTRANS_X];
        float transY = matrixValues[Matrix.MTRANS_Y];
        float actualScaleX = matrixValues[Matrix.MSCALE_X];
        float actualScaleY = matrixValues[Matrix.MSCALE_Y];

        float contentWidth = drawableWidth * actualScaleX;
        float contentHeight = drawableHeight * actualScaleY;

        float dx = 0f;
        float dy = 0f;

        if (contentWidth <= viewWidth) {
            dx = (viewWidth - contentWidth) / 2f - transX;
        } else if (transX > 0f) {
            dx = -transX;
        } else if (transX < viewWidth - contentWidth) {
            dx = (viewWidth - contentWidth) - transX;
        }

        if (contentHeight <= viewHeight) {
            dy = (viewHeight - contentHeight) / 2f - transY;
        } else if (transY > 0f) {
            dy = -transY;
        } else if (transY < viewHeight - contentHeight) {
            dy = (viewHeight - contentHeight) - transY;
        }

        matrix.postTranslate(dx, dy);
    }

    private void notifyZoomChanged() {
        if (zoomChangeListener != null) {
            zoomChangeListener.onZoomChanged(currentScale);
        }
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override
        public boolean onScale(@NonNull ScaleGestureDetector detector) {
            applyScale(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY());
            return true;
        }
    }
}

