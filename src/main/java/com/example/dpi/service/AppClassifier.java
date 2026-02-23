package com.example.dpi.service;

import com.example.dpi.model.AppType;

public class AppClassifier {

    public static AppType classifyFromSni(String sni) {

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

        if (containsAny(lower, "instagram", "cdninstagram"))
            return AppType.INSTAGRAM;

        if (containsAny(lower, "whatsapp", "wa.me"))
            return AppType.WHATSAPP;

        if (containsAny(lower, "twitter", "twimg", "x.com"))
            return AppType.TWITTER;

        if (containsAny(lower, "netflix", "nflxvideo", "nflximg"))
            return AppType.NETFLIX;

        if (containsAny(lower, "amazon", "amazonaws", "cloudfront", "aws"))
            return AppType.AMAZON;

        if (containsAny(lower, "microsoft", "office", "azure", "live.com", "bing"))
            return AppType.MICROSOFT;

        if (containsAny(lower, "apple", "icloud", "itunes"))
            return AppType.APPLE;

        if (containsAny(lower, "telegram", "t.me"))
            return AppType.TELEGRAM;

        if (containsAny(lower, "tiktok", "bytedance"))
            return AppType.TIKTOK;

        if (containsAny(lower, "spotify", "scdn.co"))
            return AppType.SPOTIFY;

        if (lower.contains("zoom"))
            return AppType.ZOOM;

        if (containsAny(lower, "discord", "discordapp"))
            return AppType.DISCORD;

        if (containsAny(lower, "github", "githubusercontent"))
            return AppType.GITHUB;

        if (containsAny(lower, "cloudflare", "cf-"))
            return AppType.CLOUDFLARE;

        return AppType.HTTPS;
    }

    private static boolean containsAny(String text, String... patterns) {
        for (String p : patterns) {
            if (text.contains(p)) return true;
        }
        return false;
    }
}