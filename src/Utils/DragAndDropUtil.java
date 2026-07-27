/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import Models.Game;
// Cambios import Piece [se agrega el import para poder recibir la ficha real como parametro]
import Models.Piece;
// Fin cambios import Piece
// Cambios import Player [se agrega para poder identificar al ganador de la partida]
import Models.Player;
// Fin cambios import Player
import View.frmMain;
import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
// === INICIO CODIGO AGREGADO (Daniel - bloqueo del juego) ===
import Exptions.NotStartedGame;
import Exptions.PieceSelectedDifferentException;
import javax.swing.JOptionPane;
// === FIN CODIGO AGREGADO ===

/**
 *
 * @author byron
 */
public class DragAndDropUtil {

    // Cambios parametro Piece [se agrega el parametro "piece" para poder guardar la ficha real en la matriz oculta]
    public static void hacerFichaInteractiva(JLabel ficha, Component[] casillas,
            int[] estadoTablero, int valorJugador, Game game, frmMain vista, Piece piece) {
    // Fin cambios parametro Piece
        final Point puntoClic = new Point();
        final Point posicionInicial = new Point();

        //Antes se usaba un arreglo local "yaJugada" para saber si la ficha ya
        //estaba colocada, pero ese dato quedaba encerrado dentro del listener y
        //no se podia reiniciar desde afuera. Ahora se consulta piece.isUsada(),
        //que vive en el modelo y por lo tanto se puede limpiar al reiniciar.

        ficha.addMouseListener(new java.awt.event.MouseAdapter() {

            /**
             * FASE SELECCION. mouseClicked solo se dispara con un clic seco
             * (apretar y soltar sin arrastrar), por eso se usa para que el
             * rival elija la ficha sin que el gesto se confunda con el
             * arrastre que sirve para colocarla.
             */
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                if (piece == null || piece.isUsada()) {
                    return;
                }

                //el aviso de juego no iniciado ya lo muestra mousePressed
                if (!game.isIniciado()) {
                    return;
                }

                //si ya hay una ficha elegida no se puede elegir otra, primero
                //hay que colocar la que indico el rival
                if (game.getpSelected() != null) {
                    return;
                }

                try {
                    game.pieceSelected(piece);
                    vista.SetTableTitleText();
                } catch (PieceSelectedDifferentException e) {
                    JOptionPane.showMessageDialog(vista, e.getMessage(),
                            "No se puede elegir esa ficha", JOptionPane.WARNING_MESSAGE);
                }
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {

                //Desactiva la ficha una vez colocada en el tablero
                if (piece == null || piece.isUsada()) {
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

                //FASE SELECCION: todavia no hay ficha elegida, asi que no se
                //prepara ningun arrastre. La eleccion la resuelve mouseClicked.
                if (game.getpSelected() == null) {
                    return;
                }

                //FASE COLOCACION: solo se puede mover la ficha que eligio el
                //rival. Se comparan referencias porque findPiece devuelve el
                //objeto real de la lista, no una copia.
                if (piece != game.getpSelected()) {
                    JOptionPane.showMessageDialog(vista,
                            "No se puede mover una ficha que no es la seleccionada por el rival",
                            "Ficha incorrecta", JOptionPane.WARNING_MESSAGE);
                    return;
                }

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
                if (piece == null || piece.isUsada()) {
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

                //solo se procesa la colocacion de la ficha que eligio el rival.
                //Si no hay ninguna elegida, o esta no es la elegida, se ignora
                //el evento (asi el clic de seleccion no intenta colocar nada).
                if (game.getpSelected() == null || piece != game.getpSelected()) {
                    return;
                }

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

                        // Cambios matriz oculta con Piece [se guarda la ficha real (piece) en vez del entero de jugador]
                        int fila = i / 4;
                        int columna = i % 4;
                        //se asigna el jugador ANTES de meter la ficha en la
                        //matriz, asi nunca queda una ficha guardada sin saber
                        //quien la coloco. Ademas debe ir antes de pasarturno(),
                        //porque despues getJugadorActual() ya seria el rival.
                        piece.setPlayerPlaced(game.getJugadorActual());

                        game.getTable().colocarFicha(fila, columna, piece);
                        // Fin cambios matriz oculta con Piece

                        //muestra la matriz oculta en la terminal para comprobar
                        //que la ficha quedo guardada en la fila y columna correctas
                        game.getTable().mostrarMatriz();

                        //Bloqueala ficha con nuestra variable para que mantenga sus colores reales

                        //la ficha queda marcada como usada para que no pueda
                        //volver a elegirse en los turnos siguientes
                        piece.setUsada(true);

                        //se limpia la ficha elegida: vuelve la fase de seleccion
                        //y el nuevo rival debera elegir la proxima ficha
                        game.setpSelected(null);

                        encajo = true;

                        // Cambios nueva regla de puntaje [ya no se termina la partida al primer ganador: cada combinacion completada suma un punto y el juego sigue hasta la ficha 16]
                        //si esta jugada completo una fila, columna o diagonal con
                        //un atributo en comun, quien la coloco suma un punto,
                        //pero la partida sigue igual
                        if (game.getTable().hayGanador(fila, columna)) {
                            Player anotador = piece.getPlayerPlaced();
                            anotador.setPuntos(anotador.getPuntos() + 1);
                        }

                        //se actualiza el marcador visible despues de cada ficha
                        //colocada, a partir de la primera
                        vista.actualizarContador();

                        if (game.getTable().estaCompleta()) {
                            //se coloco la ficha numero 16: recien aqui termina
                            //la partida, y gana quien haya sumado mas puntos
                            game.setTerminado(true);
                            vista.mostrarFinDePartida();
                        } else {
                            //el turno cambia recien ahora, cuando la ficha ya quedo
                            //colocada en el tablero
                            game.pasarturno();
                            vista.SetTableTitleText();
                        }
                        // Fin cambios nueva regla de puntaje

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
                // (nombres ingresados) y esta debe ser la ficha que eligio el
                // rival, para que no se pueda arrastrar cualquier otra.
                if (piece != null && !piece.isUsada() && game.isIniciado()
                        && piece == game.getpSelected()) {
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
