import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.util.Random;


public class animacionMar extends JPanel {
    int c=0;
    int t=0;
    boolean ver=true;
    Toolkit herramienta=Toolkit.getDefaultToolkit();
    Dimension pantalla=herramienta.getScreenSize();
    int w=pantalla.width;
    int h=pantalla.height;
    Random r=new Random();

    public animacionMar(){
    }
    public void update(){
        t++;
        if (t>300){
            ver=false;
        }else {
            c++;
            if (c>28){
                c=0;
            }
        }
        //repaint();
    }

    public void draw(Graphics2D g2){
        //primera escena
        //fondo
        if (ver){
            Rectangle2D fondomar=new Rectangle2D.Double(0,0,w,h);
            g2.setPaint(new Color(45, 75, 120));
            g2.fill(fondomar);
            g2.setStroke(new BasicStroke(10));
            for (int i = 0; i < 75; i++) {
                double x = (i * 27.5)+c;
                Path2D ola = new Path2D.Double();
                ola.moveTo(x, 0);
                ola.curveTo(x + 20, 135 / 3, x - 20, (135 / 3) * 2, x, 135);
                ola.curveTo(x + 20, (135 / 3) * 4, x - 20, (135 / 3) * 5, x, 270);
                ola.curveTo(x + 20, (135 / 3) * 7, x - 20, (135 / 3) * 8, x, 405);
                ola.curveTo(x + 20, (135 / 3) * 10, x - 20, (135 / 3) * 11, x, 540);
                ola.curveTo(x + 20, (135 / 3) * 13, x - 20, (135 / 3) * 14, x, 675);
                ola.curveTo(x + 20, (135 / 3) * 16, x - 20, (135 / 3) * 17, x, 810);
                ola.curveTo(x + 20, (135 / 3) * 19, x - 20, (135 / 3) * 20, x, 945);
                ola.curveTo(x + 20, (135 / 3) * 22, x - 20, (135 / 3) * 23, x, h);
                g2.setPaint(new Color(120, 170, 220, 80));
                g2.draw(ola);
            }
        }




        //g2.dispose();
    }
}
