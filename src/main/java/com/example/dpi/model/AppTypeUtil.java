package com.example.dpi.model;

public class AppTypeUtil {

    public static AppType classifyBySni(String sni) {
        if (sni == null || sni.isEmpty()) {
            return AppType.UNKNOWN;
        }

        String lower = sni.toLowerCase();

        if (containsAny(lower, "google", "gstatic", "googleapis", "ggpht", "gvt1"))
            return AppType.GOOGLE;

        if (containsAny(lower, "youtube", "ytimg", "youtu.be"))
            return AppType.YOUTUBE;

        if (containsAny(lower, "facebook", "fbcdn", "meta.com"))
            return AppType.FACEBOOK;

        if (containsAny(lower, "instagram"))
            return AppType.INSTAGRAM;

        if (containsAny(lower, "whatsapp", "wa.me"))
            return AppType.WHATSAPP;

        if (containsAny(lower, "twitter", "x.com", "t.co"))
            return AppType.TWITTER;

        if (containsAny(lower, "netflix", "nflxvideo"))
            return AppType.NETFLIX;

        if (containsAny(lower, "amazon", "amazonaws", "cloudfront"))
            return AppType.AMAZON;

        if (containsAny(lower, "microsoft", "azure", "outlook", "bing"))
            return AppType.MICROSOFT;

        if (containsAny(lower, "apple", "icloud", "itunes"))
            return AppType.APPLE;

        if (containsAny(lower, "telegram", "t.me"))
            return AppType.TELEGRAM;

        if (containsAny(lower, "tiktok", "bytedance"))
            return AppType.TIKTOK;

        if (containsAny(lower, "spotify"))
            return AppType.SPOTIFY;

        if (containsAny(lower, "zoom"))
            return AppType.ZOOM;

        if (containsAny(lower, "discord"))
            return AppType.DISCORD;

        if (containsAny(lower, "github"))
            return AppType.GITHUB;

        if (containsAny(lower, "cloudflare"))
            return AppType.CLOUDFLARE;

        return AppType.HTTPS;
    }

    private static boolean containsAny(String value, String... keywords) {
        for (String k : keywords) {
            if (value.contains(k)) return true;
        }
        return false;
    }
}