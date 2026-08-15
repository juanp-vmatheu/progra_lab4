import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Animacion extends JPanel {

    private int erroresA;   //errores actuales   
    private int erroresMostrados;  //errores ya dibujados
    private Timer timer;

    public Animacion(){
        setPreferredSize(new Dimension(220, 300));
        setMinimumSize(new Dimension(200, 300));
        setBackground(Color.WHITE);

        timer = new Timer(300, new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if(erroresMostrados < erroresA){
                    erroresMostrados++;
                    repaint();
                } else {
                    timer.stop();
                }
            }
        });
    }

    public void seterroresA(int errores){
        this.erroresA = errores;
        timer.start();
    }

    public void reiniciar(){
        timer.stop();
        erroresA = 0;
        erroresMostrados = 0;
        repaint();
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D dibujo = (Graphics2D) g;
        dibujo.setStroke(new BasicStroke(3));
        dibujo.setColor(Color.BLACK);

        dibujo.drawLine(20, 220, 130, 220);//base
        dibujo.drawLine(45, 220, 45, 30);//palo vertical
        dibujo.drawLine(45, 30, 120, 30);//palo horizontal
        dibujo.drawLine(120, 30, 120, 55); // cuerda

        if(erroresMostrados >= 1){
            dibujo.drawOval(100, 55, 40, 40); // cabeza
        }
        if(erroresMostrados >= 2){
            dibujo.drawLine(120, 95, 120, 145); // cuerpo
        }
        if(erroresMostrados >= 3){
            dibujo.drawLine(120, 105, 145, 125); // brazo derecho
        }
        if(erroresMostrados >= 4){
            dibujo.drawLine(120, 105, 95, 125); // brazo izquierdo
        }
        if(erroresMostrados >= 5){
            dibujo.drawLine(120, 145, 140, 190); // pierna derecha
            dibujo.drawLine(120, 145, 100, 190); // pierna izquierda
        }
    }
}
