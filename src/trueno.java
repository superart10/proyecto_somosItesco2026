import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.File;

public class trueno extends JPanel {
    double c=0;
    boolean ver=false;
    int t=0;
    Clip clip;
    Clip clip2;

    public trueno(){

    }

    public  void update(){
        t++;
        if (t==360){
            ver=true;
            c=200;
            //clip.start();
            sonido();
        }
        if (t>=360&&t<480){
            apagar();
        }
        if (t==480){
            ver=false;
            //clip.stop();
        }

        //dos
        if (t==540){
            ver=true;
            c=200;
            sonido();
        }
        if (t>=540&&t<660){
            apagar();

        }
        if (t==660){
            ver=false;

        }
    }

    public void sonido(){
        try {
            // Cargar archivo WAV
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("src/trueno.wav").getAbsoluteFile());
            clip = AudioSystem.getClip();
            clip2=AudioSystem.getClip();
            clip.open(audioInputStream);
            clip2.open(audioInputStream);
            // Reproducir
            clip.start();
            // Esperar a que el sonido termine antes de cerrar
        } catch (Exception e) {
            System.out.println("Error al reproducir: " + e.getMessage());
        }
    }

    public void apagar(){
        if (c>0){
            c-=1.6;
        }
    }

    public void draw(Graphics2D g2){
        if (ver){
            Rectangle2D luz=new Rectangle2D.Double(0,140,1920,800);
            g2.setPaint(new Color(255,255,255,(int)c));
            g2.fill(luz);
        }
    }
}
