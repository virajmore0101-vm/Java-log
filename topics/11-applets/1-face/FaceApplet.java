import java.applet.*;
import java.awt.*;

public class FaceApplet extends Applet
{
    public void paint(Graphics g)
    {
        //drawing of different graphics methods related to Face Object
        g.drawOval(40,40,120,150);
        g.drawOval(57,75,30,20);
        g.drawOval(110,75,30,20);
        g.drawLine(100,100,100,150);
        g.drawOval(100,140,20,14);
        g.drawArc(60,125,80,40,180,180);
        g.drawOval(25,92,15,30);
        g.drawOval(160,92,15,30);
    }
}