import java.applet.*;
import java.awt.*;

public class SmileyApplet extends Applet
{
    public void paint(Graphics g)
    {
        g.drawOval(50, 50, 150, 150);
        g.fillOval(90, 100, 15, 15);
        g.fillOval(150, 100, 15, 15);
        g.drawArc(80, 130, 90, 50, 180, 180);
    }
}