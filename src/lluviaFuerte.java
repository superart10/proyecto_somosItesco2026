import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.io.File;
import java.util.Random;

public class lluviaFuerte extends JPanel {
    Toolkit herramienta=Toolkit.getDefaultToolkit();
    Dimension pantalla=herramienta.getScreenSize();
    int w=pantalla.width;
    int h=pantalla.height;
    Random r=new Random();
    int t=0;
    boolean ver=false;
    Clip clip;
    public lluviaFuerte(){
        try {
            // Cargar archivo WAV
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("src/lluviaL.wav").getAbsoluteFile());
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            // Reproducir
            //clip.start();
            // Esperar a que el sonido termine antes de cerrar
        } catch (Exception e) {
            System.out.println("Error al reproducir: " + e.getMessage());
        }
    }

    public void update(){
        t++;
        if (t==301){
            clip.start();
        }
        if (t>300&&t<720){
            ver=true;
        }else {
            clip.stop();
            ver=false;
        }

    }

    public void draw(Graphics2D g2){
        if (ver){
            g2.setStroke(new BasicStroke(2));
            for (int i = 0; i < 20; i++) {
                int x=r.nextInt(w);
                int y=r.nextInt(750)+190;
                Path2D gota=new Path2D.Double();
                gota.moveTo(x,y);
                gota.lineTo(x+20,y-50);
                g2.setPaint(new GradientPaint(0,0,Color.white,w,h,new Color(161, 239, 255)));
                g2.draw(gota);
            }
        }
    }
}
