import  javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.imageio.*;




public class Main {
    public static void main(String[] args) {
        ventana win=new ventana();
    }
}

class ventana extends JFrame{
    public ventana(){
        panel lamina=new panel();
        setExtendedState(Frame.MAXIMIZED_BOTH);
        setTitle("dibujo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        add(lamina);
        lamina.setBackground(Color.black);
    }
}

