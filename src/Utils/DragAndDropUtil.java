/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import Models.Game;
import View.frmMain;
import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// === INICIO CODIGO AGREGADO (Daniel - bloqueo del juego) ===
import Exptions.NotStartedGame;
import javax.swing.JOptionPane;
// === FIN CODIGO AGREGADO ===

/**
 *
 * @author byron
 */
public class DragAndDropUtil {

    public static void hacerFichaInteractiva(JLabel ficha, Component[] casillas,
            int[] estadoTablero, int valorJugador, Game game, frmMain vista) {
        final Point puntoClic = new Point();
        final Point posicionInicial = new Point();

        //Desactiva la ficha sin ponerla gris para que sea mas facil distinguir el color de las fichas
        final boolean[] yaJugada = {false};

        ficha.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {

                //Desactiva la ficha una vez colocada en el tablero
                if (yaJugada[0]) {
                    return;
                }

                // === INICIO CODIGO AGREGADO ===
                // No se permite tomar ninguna ficha si el juego no ha sido
                // iniciado (es decir, si aun no se ingresaron los nombres de
                // ambos jugadores desde el dialogo de inicio).
                try {
                    if (!game.isIniciado()) {
                        throw new NotStartedGame("Debe ingresar los nombres de ambos jugadores "
                                + "y presionar Iniciar en el menu Juego antes de jugar.");
                    }
                } catch (NotStartedGame e) {
                    JOptionPane.showMessageDialog(ficha, e.getMessage(),
                            "Juego no iniciado", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // === FIN CODIGO AGREGADO ===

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
                // Si ya fue colocada, ignoramos el evento de soltar
                if (yaJugada[0]) {
                    return;
                }

                // === INICIO CODIGO AGREGADO  ===
                // Si el juego aun no ha iniciado (nombres no confirmados),
                // no se procesa la colocacion ni se pasa el turno; evita
                // turnos "fantasma" al soltar el mouse sin haber podido
                // arrastrar la ficha (bloqueada desde mousePressed).
                if (!game.isIniciado()) {
                    return;
                }
                // === FIN CODIGO AGREGADO ===

                boolean encajo = false;

                for (int i = 0; i < casillas.length; i++) {
                    if (casillas[i] == null) {
                        continue;
                    }

                    // Convertimos el rectángulo de la casilla para comparar coordenadas reales
                    Rectangle areaCasilla = SwingUtilities.convertRectangle(
                            casillas[i].getParent(),
                            casillas[i].getBounds(),
                            ficha.getParent()
                    );

                    if (ficha.getBounds().intersects(areaCasilla) && estadoTablero[i] == 0) {

                        //  Calcula el margen para que la ficha quede en el puro centro
                        int xCentrada = areaCasilla.x + (casillas[i].getWidth() - ficha.getWidth()) / 2;
                        int yCentrada = areaCasilla.y + (casillas[i].getHeight() - ficha.getHeight()) / 2;

                        // Coloca la ficha centrada en la casilla.
                        // No basta con setLocation: el AbsoluteLayout del panel guarda la
                        // posicion original de cada componente y la vuelve a aplicar en cada
                        // revalidate (por ejemplo cuando se cambia el texto del turno). Por eso
                        // hay que reemplazar la restriccion guardada por la nueva posicion.
                        java.awt.Container contenedor = ficha.getParent();
                        contenedor.remove(ficha);
                        contenedor.add(ficha, new org.netbeans.lib.awtextra.AbsoluteConstraints(
                                xCentrada, yCentrada, ficha.getWidth(), ficha.getHeight()));
                        contenedor.setComponentZOrder(ficha, 0);
                        contenedor.revalidate();
                        contenedor.repaint();

                        estadoTablero[i] = valorJugador;

                        // === INICIO CODIGO AGREGADO  ===
                        // Se traduce el indice plano de la casilla (0-15) a
                        // fila/columna de la matriz oculta 4x4 y se guarda ahi
                        // el valor del jugador que la ocupo.
                        int fila = i / 4;
                        int columna = i % 4;
                        game.getTable().colocarFicha(fila, columna, valorJugador);
                        // === FIN CODIGO AGREGADO ===

                        //Bloqueala ficha con nuestra variable para que mantenga sus colores reales
                        yaJugada[0] = true;

                        encajo = true;

                        if (encajo) {
                            game.pasarturno();
                            vista.SetTableTitleText();
                        }
                        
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
                // === INICIO CODIGO AGREGADO  ===
                // Ademas de no estar ya jugada, el juego debe estar iniciado
                // (nombres ingresados) para poder arrastrar la ficha.
                if (!yaJugada[0] && game.isIniciado()) {
                // === FIN CODIGO AGREGADO ===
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
