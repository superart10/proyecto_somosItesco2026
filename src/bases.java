import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.io.File;
import java.io.IOException;

public class bases extends JPanel {
    int t=0;
    double bgc =-500;
    double bkc=500;
    double gc=0;
    double kc=1670;
    double bb=0;
    boolean ver=true;
    Image groudon1;
    Image kyogre1;
    Image groudon2;
    Image kyogre2;
    Image roca;
    public void update(){
        t++;
        if (t>300){
            ver=false;
        }else {
            if (t<200){
                bb+=2.4;
                bgc +=2.5;
                gc+=2.4;
                bkc-=2.5;
                kc-=2.35;
            }
        }
    }

    public void draw(Graphics2D g2){
        if (ver){
            File rut=new File("src/recursos/groudon1.png");
            File rut2=new File("src/recursos/kyogre1.png");
            File rut3=new File("src/recursos/groudon1_2.png");
            File rut4=new File("src/recursos/kyogre1_2.png");
            try {
                groudon1 = ImageIO.read(rut);
                kyogre1 =ImageIO.read(rut2);
                groudon2=ImageIO.read(rut3);
                kyogre2=ImageIO.read(rut4);
                roca=ImageIO.read(new File("src/recursos/roca.png"));

            } catch (IOException e) {
                System.out.println(e);
            }
            int[] E2X = {889,885,868,846,806,768,714,665,607,545,497,455,418,396,386,385,389,398,422,443,498,546,610,666,714,772,802,844,876,892};
            int[] E2Y = {508,550,575,596,617,626,626,625,626,626,624,614,599,576,536,508,466,444,419,401,390,387,389,388,390,391,399,409,438,481};

            int[] E3X = {836,833,819,801,769,739,696,657,610,561,522,489,459,441,433,433,436,443,462,479,523,561,613,657,696,742,766,800,825,838};
            int[] E3Y = {508,541,561,578,595,602,602,601,602,602,601,593,581,562,530,508,474,457,437,422,413,411,413,412,413,414,421,429,452,486};

            int[] E1X = {1532,1528,1511,1489,1449,1411,1357,1308,1250,1188,1140,1098,1062,1039,1034,1028,1032,1041,1065,1086,1141,1189,1253,1309,1357,1415,1445,1478,1510,1526};
            int[] E1Y = {500,542,567,588,609,618,618,617,618,618,616,606,584,558,525,500,458,436,411,393,382,379,381,380,382,383,391,407,432,475};


            Polygon e1=new Polygon(E2X,E2Y,30);
            Polygon e2=new Polygon(E3X,E3Y,30);
            Polygon e3=new Polygon(E1X,E1Y,30);
            g2.setPaint(new Color(92,67,35,195));
            //g2.fillPolygon(e1);
            AffineTransform movere1=new AffineTransform();
            movere1.translate(bgc,0);
            Shape t1=movere1.createTransformedShape(e1);
            //g2.fill(t1);
            g2.setPaint(new Color(92,67,35));
            //g2.fillPolygon(e2);
            AffineTransform movere2=new AffineTransform();
            movere2.translate(bgc,0);
            Shape t2=movere2.createTransformedShape(e2);
            //g2.fill(t2);

            int h=310;
            double w=h*1.3191489362;
            g2.drawImage(roca,-50+(int) bb,370,(int)w,h,null);

            if (t%40<20){
                g2.drawImage(groudon1,(int)gc ,370,218,200,null);
            }else {
                g2.drawImage(groudon2,(int)gc ,370,218,200,null);
            }

            g2.setPaint(new Color(0,10,145,111));
            //g2.fillPolygon(e3);
            AffineTransform movere3=new AffineTransform();
            movere3.translate(bkc,0);
            Shape t3=movere3.createTransformedShape(e3);
            g2.fill(t3);

            if (t%40<20){
                g2.drawImage(kyogre1,(int)kc,400,250,200,null);
            }else {
                g2.drawImage(kyogre2,(int)kc,400,250,200,null);
            }


        }

    }
}
