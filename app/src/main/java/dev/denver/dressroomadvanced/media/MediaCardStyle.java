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
    static final String DYNAMIC_COLOR = "mediaCardDynamicColor";
    static final String GRADIENT = "mediaCardGradient";
    static final String GLOW_ALPHA = "mediaCardGlowAlpha";
    static final String TEXT_COLOR = "mediaCardTextColor";
    static final String COMPACT_MODE = "mediaCardCompact";
    static final String CARD_SCALE = "mediaCardScale";
    static final String CARD_OFFSET_Y = "mediaCardOffsetY";

    static final int DEFAULT_RADIUS = 28;
    static final int DEFAULT_TINT_ALPHA = 0;
    static final int DEFAULT_TINT_COLOR = 0;
    static final int DEFAULT_BORDER_WIDTH = 0;
    static final int DEFAULT_BORDER_ALPHA = 40;
    static final int DEFAULT_ART_RADIUS = 12;
    static final int DEFAULT_ART_SCALE = 100;
    static final int DEFAULT_ART_LAYOUT = 0;
    static final int DEFAULT_GLOW_ALPHA = 0;
    static final int DEFAULT_TEXT_COLOR = 0;
    static final int DEFAULT_CARD_SCALE = 100;
    static final int DEFAULT_CARD_OFFSET_Y = 0;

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
        out.putBoolean(DYNAMIC_COLOR, input != null && input.getBoolean(DYNAMIC_COLOR));
        out.putBoolean(GRADIENT, input != null && input.getBoolean(GRADIENT));
        out.putInt(GLOW_ALPHA, clamp(input == null ? DEFAULT_GLOW_ALPHA : input.getInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA), 0, 100));
        out.putInt(TEXT_COLOR, clamp(input == null ? DEFAULT_TEXT_COLOR : input.getInt(TEXT_COLOR, DEFAULT_TEXT_COLOR), 0, 2));
        out.putBoolean(COMPACT_MODE, input != null && input.getBoolean(COMPACT_MODE));
        out.putInt(CARD_SCALE, clamp(input == null ? DEFAULT_CARD_SCALE : input.getInt(CARD_SCALE, DEFAULT_CARD_SCALE), 80, 120));
        out.putInt(CARD_OFFSET_Y, clamp(input == null ? DEFAULT_CARD_OFFSET_Y : input.getInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y), -60, 60));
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
        json.put(DYNAMIC_COLOR, b.getBoolean(DYNAMIC_COLOR));
        json.put(GRADIENT, b.getBoolean(GRADIENT));
        json.put(GLOW_ALPHA, b.getInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA));
        json.put(TEXT_COLOR, b.getInt(TEXT_COLOR, DEFAULT_TEXT_COLOR));
        json.put(COMPACT_MODE, b.getBoolean(COMPACT_MODE));
        json.put(CARD_SCALE, b.getInt(CARD_SCALE, DEFAULT_CARD_SCALE));
        json.put(CARD_OFFSET_Y, b.getInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y));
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
        b.putBoolean(DYNAMIC_COLOR, json.optBoolean(DYNAMIC_COLOR));
        b.putBoolean(GRADIENT, json.optBoolean(GRADIENT));
        b.putInt(GLOW_ALPHA, clamp(json.optInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA), 0, 100));
        b.putInt(TEXT_COLOR, clamp(json.optInt(TEXT_COLOR, DEFAULT_TEXT_COLOR), 0, 2));
        b.putBoolean(COMPACT_MODE, json.optBoolean(COMPACT_MODE));
        b.putInt(CARD_SCALE, clamp(json.optInt(CARD_SCALE, DEFAULT_CARD_SCALE), 80, 120));
        b.putInt(CARD_OFFSET_Y, clamp(json.optInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y), -60, 60));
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
                && a.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT) == b.getInt(ART_LAYOUT, DEFAULT_ART_LAYOUT)
                && a.getBoolean(DYNAMIC_COLOR) == b.getBoolean(DYNAMIC_COLOR)
                && a.getBoolean(GRADIENT) == b.getBoolean(GRADIENT)
                && a.getInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA) == b.getInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA)
                && a.getInt(TEXT_COLOR, DEFAULT_TEXT_COLOR) == b.getInt(TEXT_COLOR, DEFAULT_TEXT_COLOR)
                && a.getBoolean(COMPACT_MODE) == b.getBoolean(COMPACT_MODE)
                && a.getInt(CARD_SCALE, DEFAULT_CARD_SCALE) == b.getInt(CARD_SCALE, DEFAULT_CARD_SCALE)
                && a.getInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y) == b.getInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y);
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
        boolean useGradient = extras.getBoolean(GRADIENT);
        int glowAlpha = clamp(extras.getInt(GLOW_ALPHA, DEFAULT_GLOW_ALPHA), 0, 100);
        int textColorMode = clamp(extras.getInt(TEXT_COLOR, DEFAULT_TEXT_COLOR), 0, 2);
        float cardScale = clamp(extras.getInt(CARD_SCALE, DEFAULT_CARD_SCALE), 80, 120) / 100f;
        float offsetYPx = dp(context, clamp(extras.getInt(CARD_OFFSET_Y, DEFAULT_CARD_OFFSET_Y), -60, 60));
        int borderDp = clamp(extras.getInt(BORDER_WIDTH, DEFAULT_BORDER_WIDTH), 0, 4);
        int borderAlpha = clamp(extras.getInt(BORDER_ALPHA, DEFAULT_BORDER_ALPHA), 0, 100);

        mediaCard.setScaleX(cardScale);
        mediaCard.setScaleY(cardScale);
        mediaCard.setTranslationY(offsetYPx);
        if (glowAlpha > 0) {
            mediaCard.setElevation(dp(context, glowAlpha * 0.16f));
        }
        if (textColorMode > 0 && mediaCard instanceof android.view.ViewGroup vg) {
            int fg = textColorMode == 1 ? Color.WHITE : Color.BLACK;
            tintTextViews(vg, fg);
        }

        try {
            Reflect.call(mediaCard, "setCurrentRadius", radiusPx);
        } catch (ReflectiveOperationException | RuntimeException ignored) {
        }

        if (tintAlpha > 0 || borderDp > 0) {
            GradientDrawable overlay;
            int fill = Color.argb(
                    Math.round(tintAlpha * 2.55f),
                    Color.red(baseColor),
                    Color.green(baseColor),
                    Color.blue(baseColor));
            if (useGradient && tintAlpha > 0) {
                overlay = new GradientDrawable(
                        GradientDrawable.Orientation.TOP_BOTTOM,
                        new int[] {Color.TRANSPARENT, fill});
            } else {
                overlay = new GradientDrawable();
                overlay.setColor(tintAlpha > 0 ? fill : Color.TRANSPARENT);
            }
            overlay.setShape(GradientDrawable.RECTANGLE);
            overlay.setCornerRadius(radiusPx);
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

    private static void tintTextViews(android.view.ViewGroup group, int color) {
        for (int i = 0; i < group.getChildCount(); i++) {
            View child = group.getChildAt(i);
            if (child instanceof android.widget.TextView tv) {
                tv.setTextColor(color);
            } else if (child instanceof android.view.ViewGroup nested) {
                tintTextViews(nested, color);
            }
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
