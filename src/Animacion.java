import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Animacion extends JPanel {

    private int erroresA;   //errores actuales
    private int erroresMostrados;  //errores ya dibujados completos
    private double progreso;  //0.0 a 1.0, cuanto va dibujado de la parte actual
    private Timer timer;

    public Animacion(){
        setPreferredSize(new Dimension(220, 300));
        setMinimumSize(new Dimension(200, 300));
        setBackground(Color.WHITE);

        timer = new Timer(20, new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if(erroresMostrados < erroresA){
                    progreso = progreso + 0.05; 
                    if(progreso >= 1.0){
                        progreso = 0.0;
                        erroresMostrados++; 
                    }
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
        progreso = 0.0;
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

        //partes ya completas se dibujan enteras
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
        }
        if(erroresMostrados >=6){
            dibujo.drawLine(120, 145, 100, 190); // pierna izquierda
        }

        //crecimiento
        if(erroresMostrados < erroresA){
            int siguienteParte = erroresMostrados + 1;
            if(siguienteParte == 1){
                int angulo = (int)(360 * progreso);
                dibujo.drawArc(100, 55, 40, 40, 90, angulo); // cabeza 
            } else if(siguienteParte == 2){
                dibujarLineaParcial(dibujo, 120, 95, 120, 145);//cuerpo
            } else if(siguienteParte == 3){
                dibujarLineaParcial(dibujo, 120, 105, 145, 125);//brazo derecho
            } else if(siguienteParte == 4){
                dibujarLineaParcial(dibujo, 120, 105, 95, 125); //brazo izquierdo
            } else if(siguienteParte == 5){
                dibujarLineaParcial(dibujo, 120, 145, 140, 190);//pierna derecha
            }else if(siguienteParte==6){
                dibujarLineaParcial(dibujo, 120, 145, 100, 190);//pierna izquierda
            }
        }
    }

    //dibuja en base a progreso
    private void dibujarLineaParcial(Graphics2D dibujo, int x1, int y1, int x2, int y2){
        int xActual = x1 + (int)((x2 - x1) * progreso);
        int yActual = y1 + (int)((y2 - y1) * progreso);
        dibujo.drawLine(x1, y1, xActual, yActual);
    }
}
