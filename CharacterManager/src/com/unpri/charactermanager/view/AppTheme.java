package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;

public class AppTheme {

    public static final Color BACKGROUND = new Color(18, 18, 32);
    public static final Color SURFACE = new Color(30, 30, 50);
    public static final Color TEXT = new Color(245, 245, 255);
    public static final Color TEXT_MUTED = new Color(157, 157, 191);
    public static final Color ACCENT = new Color(120, 100, 255);
    public static final Color ERROR = new Color(255, 90, 100);
    public static final Color SUCCESS = new Color(80, 220, 150);
    public static final Color BG_STATUS = new Color(13, 13, 26);

    public static final Color WARRIOR = new Color(255, 120, 100);
    public static final Color MAGE = new Color(160, 120, 255);
    public static final Color ARCHER = new Color(100, 220, 150);
    public static final Color HEALER = new Color(100, 190, 255);

    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 24);

    public static final Font SUBTITLE_FONT =
            new Font("Segoe UI", Font.PLAIN, 13);

    public static final Font NORMAL_FONT =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font BOLD_FONT =
            new Font("Segoe UI", Font.BOLD, 14);

    public static Color colorFor(CharacterType type) {

        switch (type) {
            case WARRIOR:
                return WARRIOR;

            case MAGE:
                return MAGE;

            case ARCHER:
                return ARCHER;

            case HEALER:
                return HEALER;

            default:
                return TEXT;
        }
    }

    private AppTheme() {
    }
}