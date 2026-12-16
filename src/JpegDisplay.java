import java.awt.image.BufferedImage;
import java.util.List;

public class JpegDisplay extends JpegDisplayDemo {
    @Override
    BufferedImage setTransparency(BufferedImage back, BufferedImage foreground, List<Integer> list) {
        for (int i = 0; i < list.size(); i++)
        {
            int startY = list.get(i) * 16;
            int endY = Math.min(startY + 16, foreground.getHeight());

            for (int y = startY; y < endY ; y++)
            {
                for (int x = 0; x < foreground.getWidth(); x++)
                {
                    int pixel = back.getRGB(x, y);
                    foreground.setRGB(x, y, pixel);
                }
            }
        }

        return foreground;
    }
}
