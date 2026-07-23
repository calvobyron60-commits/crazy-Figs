/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 *
 * @author byron
 */
public class DragAndDropUtil {

    public static void hacerFichaInteractiva(JLabel ficha, Component[] casillas,
            int[] estadoTablero, int valorJugador) {

        final Point puntoClic = new Point();
        final Point posicionInicial = new Point();

        //Desactiva la ficha sin ponerla gris para que sea mas facil distinguir el color de las fichas
        final boolean[] yaJugada = {false};

        ficha.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                
                //Desactiva la ficha una vez colocada en el tablero
                if (yaJugada[0]) return;
                

                puntoClic.x = evt.getX();
                puntoClic.y = evt.getY();

                if (posicionInicial.x == 0 && posicionInicial.y == 0) {
                    posicionInicial.setLocation(ficha.getX(), ficha.getY());
                }

                ficha.getParent().setComponentZOrder(ficha, 0);
                ficha.getParent().repaint();
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                // Si ya fue colocada, ignoramos el ecento de soltar
                if (yaJugada[0]) return;
                

                boolean encajo = false;

                for (int i = 0; i < casillas.length; i++) {
                    if (casillas[i] == null) {
                        continue;
                    }

                    // Convierte el rectángulo de la casilla para comparar coordenadas reales
                    Rectangle areaCasilla = SwingUtilities.convertRectangle(
                            casillas[i].getParent(),
                            casillas[i].getBounds(),
                            ficha.getParent()
                    );

                    if (ficha.getBounds().intersects(areaCasilla) && estadoTablero[i] == 0) {

                        //  Calcula el margen para que la ficha quede en el puro centro
                        int xCentrada = areaCasilla.x + (casillas[i].getWidth() - ficha.getWidth()) / 2;
                        int yCentrada = areaCasilla.y + (casillas[i].getHeight() - ficha.getHeight()) / 2;

                        // Coloca la ficha centrada en la casilla 
                        ficha.setLocation(xCentrada, yCentrada);

                        estadoTablero[i] = valorJugador;

                        //Bloquea la ficha con nuestra variable para que mantenga sus colores raeles
                        yaJugada[0] = true;

                        encajo = true;
                        break;
                    }
                }

                if (!encajo) {
                    ficha.setLocation(posicionInicial.x, posicionInicial.y);
                }
            }
        });

        ficha.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                //Solo permite arrastrar si la ficha NO ha sido jugada
                if (!yaJugada[0]) {
                    // Arrastre fluido sin parpadeos usando coordenadas globales
                    Point posicionPantalla = evt.getLocationOnScreen();
                    SwingUtilities.convertPointFromScreen(posicionPantalla, ficha.getParent());

                    ficha.setLocation(
                            posicionPantalla.x - puntoClic.x,
                            posicionPantalla.y - puntoClic.y
                    );
                }
            }
        });
    }
}
