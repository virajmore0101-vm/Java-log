import java.applet.*;
import java.awt.*;

public class FontApplet extends Applet
{
    //three different objects of Font class with different specification
    Font f1 = new Font("MS Serif", Font.BOLD, 50); //font MS Serif, bold and size 50
    Font f2 = new Font("MS Outlook", Font.BOLD|Font.ITALIC, 40);
    //font MS Outlook, italicized and size 40
    Font f3 = new Font("Garamond", Font.BOLD|Font.ITALIC, 40);
    //font Garamond, bold and size 40

    public void paint(Graphics g)
    {
        g.setFont(f1);
        g.setColor(Color.magenta);
        g.drawString("UNIVERSITY OF MUMBAI", 100, 100);
        g.setFont(f2);
        g.setColor(Color.red);
        g.drawString("S.Y.B.Sc.[Computer Science]", 100, 150);
        g.setFont(f3);
        g.setColor(Color.pink);
        g.drawString("COMPUTER PROGRAMMING", 100, 200);
    }
}