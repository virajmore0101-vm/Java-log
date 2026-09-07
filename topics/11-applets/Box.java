import java.applet.*;
import java.awt.*;

public class Box extends Applet
{
    public Box()
    {
    }

    public void paint(Graphics g)
    {
        //drawing of different graphics methods related to Box Object
        g.drawLine(350,100,230,180);
        g.drawLine(230,180,310,180);
        g.drawLine(350,100,430,100);
        g.drawLine(430,100,310,180);
        g.drawLine(230,180,230,330);
        g.drawLine(230,330,310,330);
        g.drawLine(310,330,310,180);
        g.drawLine(310,330,430,210);
        g.drawLine(430,100,430,210);
    }
}