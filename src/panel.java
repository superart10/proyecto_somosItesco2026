import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.geom.Rectangle2D;
import java.util.Random;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.*;

public class panel extends JPanel {
    Timer animacion1;
    Toolkit herramienta=Toolkit.getDefaultToolkit();
    Dimension pantalla=herramienta.getScreenSize();
    int w=pantalla.width;
    int h=pantalla.height;
    Random r=new Random();
    int c=0;

    //
    animacionMar fondomar;
    animacionLuvia gotas;
    bases Base;
    transicion pantallan;
    fondo_escena2 fondo2;
    lluviaFuerte gotas2;
    trueno rayo;
    escena3 fondo3;


    public panel(){
        fondomar=new animacionMar();
        gotas=new animacionLuvia();
        Base=new bases();
        pantallan=new transicion();
        fondo2=new fondo_escena2();
        gotas2=new lluviaFuerte();
        rayo=new trueno();
        fondo3=new escena3();
        Timer mar1=new Timer(16,e -> mar());
        mar1.start();
    }

    public void mar(){

        //escena 1
        fondomar.update();
        gotas.update();
        Base.update();
        pantallan.update();

        //escena2
        fondo2.update();
        gotas2.update();
        rayo.update();



        //escena 3
        fondo3.update();
        repaint();
    }



    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D) g;
        fondomar.draw(g2);
        Base.draw(g2);
        fondo2.draw(g2);
        rayo.draw(g2);
        gotas2.draw(g2);
        gotas.draw(g2);
        fondo3.draw(g2);
        pantallan.draw(g2);

        //fondo3.draw(g2);
        g2.dispose();
    }

    class detmar implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            animacion1.stop();
        }
    }


}
