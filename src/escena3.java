import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.IOException;

public class escena3  extends JPanel {
    boolean ver=false;
    int t=0;
    Clip clip;
    double xn=0;
    double yn=0;
    double yr=0;
    double tamano =0;
    double velocidad=2;
    Image cielo;
    Image nube;
    Image ryquaza;
    public void update(){
        t++;
        if (t==720){
            ver=true;
            try {
                // Cargar archivo WAV
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("src/sonidoviento.wav").getAbsoluteFile());
                clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                // Reproducir
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();

            } catch (Exception e) {
                System.out.println("Error al reproducir: " + e.getMessage());
            }
        }
        //ryquaza
        if (t>720&&t<1200){
            //moviento ryquaza
            if (t<1080){
                if (yr<30&&yr>0){
                    yr+=velocidad;
                }
                if (yr==30){
                    velocidad=velocidad*-1;
                    yr=28;
                }
                if (yr==0){
                    velocidad=velocidad*-1;
                    yr=2;
                }
            }else {
                //salida rayquaza
                if (tamano<500){
                    tamano +=4.1;
                }
            }

            //moviento nubes
            if (xn<1089){
                xn+=108.9;
            }else {
                xn=0;
            }
            if (yn<461){
                yn+=46.1;
            }else {
                yn=0;
            }

        }
        if (t==1200){
            clip.stop();
            ver=false;
        }

    }

    public void draw(Graphics2D g2){
        if (ver){
            try {
                cielo= ImageIO.read(new File("src/fondonube.png"));
                nube=ImageIO.read(new File("src/nube2.png"));
                ryquaza=ImageIO.read(new File("src/ryquaza1.png"));
            } catch (IOException e) {
                System.out.println(e);
            }
            //fondo
            g2.drawImage(cielo,0,0,null);

            //animacion nubes
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) .2));
            //izquierda
            g2.drawImage(nube,831-(int) xn,481,null);
            g2.drawImage(nube,900-(int) xn,380,null);
            //derecha
            g2.drawImage(nube,831+(int) xn,481,null);
            //arriba
            g2.drawImage(nube,831,481-(int)yn,null);
            g2.drawImage(nube,700,550-(int)yn,null);
            //abajo
            g2.drawImage(nube,831,481+(int)yn,null);
            //diagonal abajo izquierda
            g2.drawImage(nube,831-(int) xn,481+(int)yn,null);
            //diagonal arriba derecha
            g2.drawImage(nube,831+(int) xn,481-(int)yn,null);
            g2.drawImage(nube,1000+(int) xn,400-(int)yn,null);
            //diagonal
            g2.drawImage(nube,831-(int) xn,481-(int)yn,null);
            g2.drawImage(nube,831+(int) xn,481+(int)yn,null);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) 1));

            //ryquaza
            int w=900-(int)tamano;
            double h=w*1.201438849;
            g2.drawImage(ryquaza,960-(w/2),350-(int)yr,w,(int) h,null);
            //System.out.println((int) h);

            //bandas
            Rectangle2D bandatop=new Rectangle2D.Double(0,0,1920,140);
            Rectangle2D bandadown=new Rectangle2D.Double(0,940,1920,140);
            g2.setPaint(new Color(26, 26, 26));
            g2.fill(bandatop);
            g2.fill(bandadown);
        }
    }
}
