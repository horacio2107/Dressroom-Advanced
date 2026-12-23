package dev.denver.dressroomadvanced;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;

import org.json.JSONObject;

final class MediaCardStyle {
    static final String KEY = "mediaCardCustom";
    static final String RADIUS = "mediaCardRadius";
    static final String TINT_ALPHA = "mediaCardTintAlpha";
    static final String TINT_COLOR = "mediaCardTintColor";
    static final String BORDER_WIDTH = "mediaCardBorderWidth";
    static final String BORDER_ALPHA = "mediaCardBorderAlpha";
    static final String ART_RADIUS = "mediaCardArtRadius";
    static final String ART_SCALE = "mediaCardArtScale";
    static final String ART_LAYOUT = "mediaCardArtLayout";

    static final int DEFAULT_RADIUS = 28;
    static final int DEFAULT_TINT_ALPHA = 0;
    static final int DEFAULT_TINT_COLOR = 0;
    static final int DEFAULT_BORDER_WIDTH = 0;
    static final int DEFAULT_BORDER_ALPHA = 40;
    static final int DEFAULT_ART_RADIUS = 12;
    static final int DEFAULT_ART_SCALE = 100;
    static final int DEFAULT_ART_LAYOUT = 0;

    static final int[] TINT_COLORS = {
        Color.rgb(0, 0, 0),
        Color.rgb(255, 255, 255),
        Color.rgb(30, 100, 220),
        Color.rgb(29, 185, 84),
        Color.rgb(220, 45, 65),
        Color.rgb(138, 60, 220),
        Color.rgb(235, 160, 25)
    };

    private static final int OVERLAY_TAG = 0x5d41a001;

    private MediaCardStyle() {}

    static void clean(Bundle input, Bundle out) {
        out.putInt(RADIUS, clamp(input == null ? DEFAULT_RADIUS : input.getInt(RADIUS, DEFAULT_RADIUS), 0, 48));
        out.putInt(TINT_ALPHA, clamp(input == null ? DEFAULT_TINT_ALPHA : input.getInt(TINT_ALPHA, DEFAULT_TINT_ALPHA), 0, 100));
        out.putInt(TINT_COLOR, clamp(input == null ? DEFAULT_TINT_COLOR : input.getInt(TINT_COLOR, DEFAULT_TINT_COLOR), 0, TINT_COLORS.length - 1));
        out.putInt(BORDER_WIDTH, clamp(input == null ? DEFAULT_BORDER_WIDTH : input.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH), 0, 4));
        out.putInt(BORDER_ALPHA, clamp(input == null ? DEFAULT_BORDER_ALPHA : input.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA), 0, 100));
        out.putInt(ART_RADIUS, clamp(input == null ? DEFAULT_ART_RADIUS : input.getInt(ART_RADIUS, DEFAULT_ART_RADIUS), 0, 32));
        out.putInt(ART_SCALE, clamp(input == null ? DEFAULT_ART_SCALE : input.getInt(ART_SCALE, DEFAULT_ART_SCALE), 50, 150));
        out.putInt(ART_LAYOUT, clamp(input == null ? DEFAULT_ART_LAYOUT : input.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT), 0, 1));
    }

    static void write(Bundle b, JSONObject json) throws org.json.JSONException {
        json.put(RADIUS, b.getInt(RADIUS, DEFAULT_RADIUS));
        json.put(TINT_ALPHA, b.getInt(TINT_ALPHA, DEFAULT_TINT_ALPHA));
        json.put(TINT_COLOR, b.getInt(TINT_COLOR, DEFAULT_TINT_COLOR));
        json.put(BORDER_WIDTH, b.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH));
        json.put(BORDER_ALPHA, b.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA));
        json.put(ART_RADIUS, b.getInt(ART_RADIUS, DEFAULT_ART_RADIUS));
        json.put(ART_SCALE, b.getInt(ART_SCALE, DEFAULT_ART_SCALE));
        json.put(ART_LAYOUT, b.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT));
    }

    static void read(JSONObject json, Bundle b) {
        b.putInt(RADIUS, clamp(json.optInt(RADIUS, DEFAULT_RADIUS), 0, 48));
        b.putInt(TINT_ALPHA, clamp(json.optInt(TINT_ALPHA, DEFAULT_TINT_ALPHA), 0, 100));
        b.putInt(TINT_COLOR, clamp(json.optInt(TINT_COLOR, DEFAULT_TINT_COLOR), 0, TINT_COLORS.length - 1));
        b.putInt(BORDER_WIDTH, clamp(json.optInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH), 0, 4));
        b.putInt(BORDER_ALPHA, clamp(json.optInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA), 0, 100));
        b.putInt(ART_RADIUS, clamp(json.optInt(ART_RADIUS, DEFAULT_ART_RADIUS), 0, 32));
        b.putInt(ART_SCALE, clamp(json.optInt(ART_SCALE, DEFAULT_ART_SCALE), 50, 150));
        b.putInt(ART_LAYOUT, clamp(json.optInt(ART_LAYOUT, DEFAULT_ART_LAYOUT), 0, 1));
    }

    static boolean same(Bundle a, Bundle b) {
        if (a == null || b == null) return false;
        return a.getInt(RADIUS, DEFAULT_RADIUS) == b.getInt(RADIUS, DEFAULT_RADIUS)
                && a.getInt(TINT_ALPHA, DEFAULT_TINT_ALPHA) == b.getInt(TINT_ALPHA, DEFAULT_TINT_ALPHA)
                && a.getInt(TINT_COLOR, DEFAULT_TINT_COLOR) == b.getInt(TINT_COLOR, DEFAULT_TINT_COLOR)
                && a.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH) == b.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH)
                && a.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA) == b.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA)
                && a.getInt(ART_RADIUS, DEFAULT_ART_RADIUS) == b.getInt(ART_RADIUS, DEFAULT_ART_RADIUS)
                && a.getInt(ART_SCALE, DEFAULT_ART_SCALE) == b.getInt(ART_SCALE, DEFAULT_ART_SCALE)
                && a.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT) == b.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT);
    }

    static void apply(View mediaCard) {
        if (mediaCard == null) return;
        Context context = mediaCard.getContext();
        if (context == null) return;
        Bundle extras = RuntimeExtras.get(context);
        if (extras == null || !extras.getBoolean(KEY)) {
            if (Boolean.TRUE.equals(mediaCard.getTag(OVERLAY_TAG))) {
                mediaCard.setForeground(null);
                mediaCard.setTag(OVERLAY_TAG, null);
            }
            return;
        }
        float radiusPx = dp(context, clamp(extras.getInt(RADIUS, DEFAULT_RADIUS), 0, 48));
        int tintAlpha = clamp(extras.getInt(TINT_ALPHA, DEFAULT_TINT_ALPHA), 0, 100);
        int tintIdx = clamp(extras.getInt(TINT_COLOR, DEFAULT_TINT_COLOR), 0, TINT_COLORS.length - 1);
        int baseColor = TINT_COLORS[tintIdx];
        int borderDp = clamp(extras.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH), 0, 4);
        int borderAlpha = clamp(extras.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA), 0, 100);

        try {
            Reflect.call(mediaCard, "setCurrentRadius", radiusPx);
        } catch (ReflectiveOperationException | RuntimeException ignored) {
        }

        if (tintAlpha > 0 || borderDp > 0) {
            GradientDrawable overlay = new GradientDrawable();
            overlay.setShape(GradientDrawable.RECTANGLE);
            overlay.setCornerRadius(radiusPx);
            int fill = Color.argb(
                    Math.round(tintAlpha * 2.55f),
                    Color.red(baseColor),
                    Color.green(baseColor),
                    Color.blue(baseColor));
            overlay.setColor(tintAlpha > 0 ? fill : Color.TRANSPARENT);
            if (borderDp > 0) {
                int strokePx = Math.max(1, Math.round(dp(context, borderDp)));
                overlay.setStroke(strokePx, Color.argb(Math.round(borderAlpha * 2.55f), 255, 255, 255));
            }
            mediaCard.setForeground(overlay);
            mediaCard.setTag(OVERLAY_TAG, Boolean.TRUE);
        } else if (Boolean.TRUE.equals(mediaCard.getTag(OVERLAY_TAG))) {
            mediaCard.setForeground(null);
            mediaCard.setTag(OVERLAY_TAG, null);
        }
    }

    static void applyArt(View artView) {
        if (artView == null) return;
        Context context = artView.getContext();
        if (context == null) return;
        Bundle extras = RuntimeExtras.get(context);
        if (extras == null || !extras.getBoolean(KEY)) {
            artView.setScaleX(1f);
            artView.setScaleY(1f);
            artView.setClipToOutline(false);
            return;
        }
        int layout = clamp(extras.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT), 0, 1);
        if (layout == 1) {
            artView.setVisibility(View.GONE);
            return;
        }
        float scale = clamp(extras.getInt(ART_SCALE, DEFAULT_ART_SCALE), 50, 150) / 100f;
        artView.setScaleX(scale);
        artView.setScaleY(scale);
        final float artRadiusPx = dp(context, clamp(extras.getInt(ART_RADIUS, DEFAULT_ART_RADIUS), 0, 32));
        artView.setClipToOutline(true);
        artView.setOutlineProvider(
                new android.view.ViewOutlineProvider() {
                    @Override
                    public void getOutline(View view, android.graphics.Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), artRadiusPx);
                    }
                });
    }

    private static float dp(Context context, float value) {
        return TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, value, context.getResources().getDisplayMetrics());
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
