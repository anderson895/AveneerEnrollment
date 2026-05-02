package enrollment.ui;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;

/** Light-pink palette and shared assets. */
public final class Theme {

    public static final Color BG_LIGHT       = new Color(255, 228, 235); // mistyrose-pink
    public static final Color BG_PANEL       = new Color(255, 240, 245); // lavender blush
    public static final Color PINK_PRIMARY   = new Color(255, 182, 193); // light pink
    public static final Color PINK_DARK      = new Color(231, 84, 128);  // hot pink (accents)
    public static final Color TEXT_DARK      = new Color(70, 30, 50);

    public static final Font H1   = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font H2   = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BTN  = new Font("Segoe UI", Font.BOLD, 14);

    public static final String LOGO_PATH =
            "C:\\Users\\Desktop\\Downloads\\projects\\ShamilleElviñaAmongan\\logo.jpg";

    private Theme() {}

    public static ImageIcon logo(int w, int h) {
        try {
            ImageIcon raw = new ImageIcon(LOGO_PATH);
            if (raw.getIconWidth() <= 0) return null;
            java.awt.Image img = raw.getImage()
                    .getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        } catch (Exception ex) {
            return null;
        }
    }
}
