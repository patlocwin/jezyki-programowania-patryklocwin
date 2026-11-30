package lab02.zadanie1;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class ColorMapper {
    private final Map<String, Color> colors = new HashMap<>();

    public ColorMapper() {
        colors.put("czerwony", Color.RED);
        colors.put("zielony", Color.GREEN);
        colors.put("niebieski", Color.BLUE);
        colors.put("żółty", Color.YELLOW);
        colors.put("zolty", Color.YELLOW);
        colors.put("czarny", Color.BLACK);
        colors.put("biały", Color.WHITE);
        colors.put("bialy", Color.WHITE);
        colors.put("szary", Color.GRAY);
        colors.put("pomarańczowy", Color.ORANGE);
        colors.put("pomaranczowy", Color.ORANGE);
        colors.put("różowy", Color.PINK);
        colors.put("rozowy", Color.PINK);
        colors.put("fioletowy", new Color(128, 0, 128));
        colors.put("cyjan", Color.CYAN);
        colors.put("magenta", Color.MAGENTA);
    }

    public Color findColor(String name) {
        if (name == null) {
            return null;
        }
        String normalized = name.trim().toLowerCase();
        return colors.get(normalized);
    }
}
