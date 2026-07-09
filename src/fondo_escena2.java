import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.io.File;
import java.io.IOException;

public class fondo_escena2 extends JPanel {
    boolean ver=false;
    int cg;
    int ck;
    int t=0;
    Clip clip;
    Clip clip2;
    Image groudon;
    Image kyogre;
    Image nube1;
    Image nube2;
    Image nube3;

    public void update(){
        t++;
        if (t==300){
            ver=true;
            try {
                // Cargar archivo WAV
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("src/groudonSound.wav").getAbsoluteFile());
                AudioInputStream audioInputStream1=AudioSystem.getAudioInputStream(new File("src/kyogreSound.wav").getAbsoluteFile());
                clip = AudioSystem.getClip();
                clip2=AudioSystem.getClip();
                clip.open(audioInputStream);
                clip2.open(audioInputStream1);
                // Reproducir
                FloatControl volumen = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                volumen.setValue(-10);
                FloatControl volumen2 = (FloatControl) clip2.getControl(FloatControl.Type.MASTER_GAIN);
                volumen2.setValue(-10);
                clip.start();
                clip2.start();
                // Esperar a que el sonido termine antes de cerrar
            } catch (Exception e) {
                System.out.println("Error al reproducir: " + e.getMessage());
            }
        }
        if (t>300&&t<600){
            if (cg<280){
                cg++;
            }
            if (ck<223){
                ck++;
            }
        }
        if (t==719){
            ver=false;
        }
    }

    public void draw(Graphics2D g2){
        if (ver){
            Rectangle2D atras=new Rectangle2D.Double(0,0,1920,1080);
            g2.setPaint(Color.darkGray);
            g2.fill(atras);

            //color de fondo
            Rectangle2D fondo=new Rectangle2D.Double(0,540,1920,400);
            g2.setPaint(new GradientPaint(0,960,new Color(200, 112, 0),0,670,new Color(0, 48, 64)));
            g2.fill(fondo);

            //nubes
            try {
                nube1= ImageIO.read(new File("src/nube1.png"));
                nube2=ImageIO.read(new File("src/nube2.png"));
                nube3=ImageIO.read(new File("src/nube3.png"));
                groudon=ImageIO.read(new File("src/groudon2.png"));
                kyogre=ImageIO.read(new File("src/kyogre2.png"));
            } catch (IOException e) {
                System.out.println(e);
            }


            int ancho=nube2.getWidth(null);
            int alto=nube2.getHeight(null);

            for (int i = 0; i < 8; i++) {
                if (i%2==0){
                    for (int j = 0; j < 11; j++) {
                        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) .8));
                        g2.drawImage(nube2,(ancho* j)-70*(j +1),90+(alto*i)-(60*i),null);
                        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,  1));
                    }
                }else {
                    for (int j = 0; j < 12; j++) {
                        g2.drawImage(nube2,(ancho* j)-90*(j +1),90+(alto*i)-(60*i),null);
                    }
                }
            }
            //pokemones
            g2.drawImage(kyogre,800+ck,400,897,700,null);
            g2.drawImage(groudon,280-cg,370,763,700,null);

            //bandas
            Rectangle2D bandatop=new Rectangle2D.Double(0,0,1920,140);
            Rectangle2D bandadown=new Rectangle2D.Double(0,940,1920,140);
            g2.setPaint(new Color(26, 26, 26));
            g2.fill(bandatop);
            g2.fill(bandadown);
        }
    }
}
