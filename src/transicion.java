import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public class transicion extends JPanel {
    boolean ver=true;
    double c=0;
    int t=0;
    public void update(){
        t++;
        //primera
        if (t>240&&t<300){
            aparecer();
        }
        if (t>=300&&t<360){
            irse();
        }

        //segunda
        if (t>660&&t<720){
            aparecer();
        }
        if (t>=720&&t<780){
            irse();
        }

        //tercera
        if (t>1140&&t<1200){
            aparecer();
        }
        if (t>=1200&&t<1260){
            irse();
        }
    }

    public void aparecer(){
        if (c<255){
            c+=4.25;
        }
    }
    public void irse(){
        if (c>0){
            c-=4.25;
        }
    }

    public void draw(Graphics2D g2){
        if (ver){
            Rectangle2D telon=new Rectangle2D.Double(0,0,1920,1080);
            g2.setPaint(new Color(0,0,0,(int)c));
            g2.fill(telon);
        }

    }


}
