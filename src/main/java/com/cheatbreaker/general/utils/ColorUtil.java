/**
 * The LGPL License
 * <p>
 * Copyright (C) 2019-2025 CheatBreaker.net
 * <p>
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License along with this program.
 * If not, see <http://www.gnu.org/licenses/>.
 */

package com.cheatbreaker.general.utils;

import lombok.experimental.UtilityClass;

import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@UtilityClass
public final class ColorUtil {
    public static final Pattern FORMATTING_CODE_PATTERN = Pattern.compile("(?i)§[0-9A-FR]");
    public static final int WHITE = 0xFFFFFFFF;

    public static String formatColor(final String input) {
        final Matcher matcher = FORMATTING_CODE_PATTERN.matcher(input);
        String group = "";
        while (matcher.find()) {
            group = matcher.group();
        }

        return group;
    }

    public static int clampColorBits(final int bits) {
        return Math.clamp(Math.abs(bits), 0, 255);
    }

    public static int clampColorBits(final float bits) {
        return clampColorBits((int) bits);
    }

    @UtilityClass
    public static final class ARGB {
        public static final int BLACK = 0xFF000000;

        public static float red(final int value) {
            return (float) redBits(value) / 255.0F;
        }

        public static int redBits(final int value) {
            return value >> 16 & 255;
        }

        public static float green(final int value) {
            return (float) greenBits(value) / 255.0F;
        }

        public static int greenBits(final int value) {
            return value >> 8 & 255;
        }

        public static float blue(final int value) {
            return (float) blueBits(value) / 255.0F;
        }

        public static int blueBits(final int value) {
            return value & 255;
        }

        public static float alpha(final int value) {
            return (float) alphaBits(value) / 255.0F;
        }

        public static int alphaBits(final int value) {
            return value >> 24 & 255;
        }

        public static int color(final int red, final int green, final int blue, final int alpha) {
            return (alpha & 255) << 24 | (red & 255) << 16 | (green & 255) << 8 | blue & 255;
        }

        public static int colorFloat(final float red, final float green, final float blue, final float alpha) {
            return color((int) ((double) (red * 255.0F) + 0.5), (int) ((double) (green * 255.0F) + 0.5), (int) ((double) (blue * 255.0F) + 0.5), (int) ((double) (alpha * 255.0F) + 0.5));
        }

        public static int lerp(final float inverse, final float delta, final int start, final int end) {
            return color(
                    clampColorBits(delta * ARGB.redBits(start) + inverse * ARGB.redBits(end)),
                    clampColorBits(delta * ARGB.greenBits(start) + inverse * ARGB.greenBits(end)),
                    clampColorBits(delta * ARGB.blueBits(start) + inverse * ARGB.blueBits(end)),
                    clampColorBits(delta * ARGB.alphaBits(start) + inverse * ARGB.alphaBits(end))
            );
        }

        public static int withAlpha(final int color, final float alpha) {
            return colorFloat(red(color), green(color), blue(color), alpha);
        }

        public static int withAlpha(final int color, final int alpha) {
            return color(redBits(color), greenBits(color), blueBits(color), alpha);
        }

        public static int toRGBA(final int color) {
            return RGBA.colorFloat(red(color), green(color), blue(color), alpha(color));
        }

        public static Color getAwtColor(final int argb) {
            return new Color(red(argb), green(argb), blue(argb), alpha(argb));
        }
    }

    @UtilityClass
    public static final class RGBA {
        public static final int BLACK = 0x000000FF;

        public static float red(final int value) {
            return (float) redBits(value) / 255.0F;
        }

        public static int redBits(final int value) {
            return 0; // TODO
        }

        public static float green(final int value) {
            return (float) greenBits(value) / 255.0F;
        }

        public static int greenBits(final int value) {
            return 0; // TODO
        }

        public static float blue(final int value) {
            return (float) blueBits(value) / 255.0F;
        }

        public static int blueBits(final int value) {
            return 0; // TODO
        }

        public static float alpha(final int value) {
            return (float) alphaBits(value) / 255.0F;
        }

        public static int alphaBits(final int value) {
            return 0; // TODO
        }

        public static int color(final int red, final int green, final int blue, final int alpha) {
            return (red & 255) << 24 | (green & 255) << 16 | (blue & 255) << 8 | alpha & 255;
        }

        public static int colorFloat(final float red, final float green, final float blue, final float alpha) {
            return color((int) ((double) (red * 255.0F) + 0.5), (int) ((double) (green * 255.0F) + 0.5), (int) ((double) (blue * 255.0F) + 0.5), (int) ((double) (alpha * 255.0F) + 0.5));
        }

        public static int lerp(final float inverse, final float delta, final int start, final int end) {
            return color(
                    clampColorBits(delta * ARGB.redBits(start) + inverse * ARGB.redBits(end)),
                    clampColorBits(delta * ARGB.greenBits(start) + inverse * ARGB.greenBits(end)),
                    clampColorBits(delta * ARGB.blueBits(start) + inverse * ARGB.blueBits(end)),
                    clampColorBits(delta * ARGB.alphaBits(start) + inverse * ARGB.alphaBits(end))
            );
        }

        public static int toARGB(final int color) {
            return ARGB.colorFloat(red(color), green(color), blue(color), alpha(color));
        }

        public static Color getAwtColor(final int rgba) {
            return new Color(rgba, true);
        }
    }
}
