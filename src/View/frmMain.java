/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package View;

import Models.Game;
// Cambios importar clases del puente Piece [se agregan los imports necesarios para usar findPiece]
import Models.Piece;
import Models.Player;
import Exptions.PieceNoFindException;
import Exptions.StartedGameException;
// Fin cambios importar clases del puente Piece
import Utils.DragAndDropUtil;
import java.awt.Component;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author byron
 */
public class frmMain extends javax.swing.JFrame {

    // Cambios ultimo ganador [se reemplaza contWinner, que nunca se actualizaba, por el nombre real del ultimo ganador]
    private String ultimoGanador = null;
    // Fin cambios ultimo ganador
    private Game game = new Game();
    private final Component[] Panels = new Component[16];
    private final int[] tableroStatus = new int[16];

    //las 16 fichas de la bandeja y la posicion que tenian al abrir la ventana.
    //Se guardan para poder devolverlas a su lugar cuando se reinicie la partida.
    private final JLabel[] Fichas = new JLabel[16];
    private final Rectangle[] posicionesOriginales = new Rectangle[16];

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmMain.class.getName());

    /**
     * Creates new form dlgInProgressGame
     */
    public frmMain() {
        initComponents();
        this.setIconImage(getIconImage());
        setLocationRelativeTo(this);

        Panels[0] = PnlTable1A;
        Panels[1] = PnlTable1B;
        Panels[2] = PnlTable1C;
        Panels[3] = PnlTable1D;
        Panels[4] = PnlTable2A;
        Panels[5] = PnlTable2B;
        Panels[6] = PnlTable2C;
        Panels[7] = PnlTable2D;
        Panels[8] = PnlTable3A;
        Panels[9] = PnlTable3B;
        Panels[10] = PnlTable3C;
        Panels[11] = PnlTable3D;
        Panels[12] = PnlTable4A;
        Panels[13] = PnlTable4B;
        Panels[14] = PnlTable4C;
        Panels[15] = PnlTable4D;

        game.crearFichas();
// Cambios puente JLabel-Piece [cada llamada ahora busca su ficha real con findPiece y la pasa a hacerFichaInteractiva]
// Círculos naranjas
        DragAndDropUtil.hacerFichaInteractiva(LblCircleOrangeSmallHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Naranja", "Circulo", true));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleOrangeBigHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Naranja", "Circulo", true));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleOrangeSmallSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Naranja", "Circulo", false));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleOrangeBigSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Naranja", "Circulo", false));

// Cuadrados naranjas
        DragAndDropUtil.hacerFichaInteractiva(LblSquareOrangeSmallHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Naranja", "Cuadrado", true));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareOrangeBigHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Naranja", "Cuadrado", true));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareOrangeSmallSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Naranja", "Cuadrado", false));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareOrangeBigSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Naranja", "Cuadrado", false));

// Círculos cyan
        DragAndDropUtil.hacerFichaInteractiva(LblCircleCyanSmallHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Cyan", "Circulo", true));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleCyanBigHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Cyan", "Circulo", true));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleCyanSmallSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Cyan", "Circulo", false));
        DragAndDropUtil.hacerFichaInteractiva(LblCircleCyanBigSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Cyan", "Circulo", false));

// Cuadrados cyan
        DragAndDropUtil.hacerFichaInteractiva(LblSquareCyanSmallHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Cyan", "Cuadrado", true));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareCyanBigHollow, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Cyan", "Cuadrado", true));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareCyanSmallSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Pequeno", "Cyan", "Cuadrado", false));
        DragAndDropUtil.hacerFichaInteractiva(LblSquareCyanBigSolid, Panels, tableroStatus, 1, game, this, buscarPiezaSegura("Grande", "Cyan", "Cuadrado", false));
// Fin cambios puente JLabel-Piece

        guardarFichasYPosiciones();
    }

    @Override
    public Image getIconImage() {
        // Usar getClass().getResource es la forma estándar recomendada en Swing
        java.net.URL url = getClass().getResource("/img/AppIcon.png");
        if (url != null) {
            return Toolkit.getDefaultToolkit().getImage(url);
        }
        return super.getIconImage();
    }

    /**
     * Guarda las 16 fichas de la bandeja junto con la posicion y el tamano que
     * tienen al abrir la ventana. Esas posiciones son las que se usan para
     * devolver cada ficha a su lugar cuando se reinicia la partida.
     */
    private void guardarFichasYPosiciones() {

        Fichas[0] = LblCircleOrangeSmallHollow;
        Fichas[1] = LblCircleOrangeBigHollow;
        Fichas[2] = LblCircleOrangeSmallSolid;
        Fichas[3] = LblCircleOrangeBigSolid;
        Fichas[4] = LblSquareOrangeSmallHollow;
        Fichas[5] = LblSquareOrangeBigHollow;
        Fichas[6] = LblSquareOrangeSmallSolid;
        Fichas[7] = LblSquareOrangeBigSolid;
        Fichas[8] = LblCircleCyanSmallHollow;
        Fichas[9] = LblCircleCyanBigHollow;
        Fichas[10] = LblCircleCyanSmallSolid;
        Fichas[11] = LblCircleCyanBigSolid;
        Fichas[12] = LblSquareCyanSmallHollow;
        Fichas[13] = LblSquareCyanBigHollow;
        Fichas[14] = LblSquareCyanSmallSolid;
        Fichas[15] = LblSquareCyanBigSolid;

        for (int i = 0; i < Fichas.length; i++) {
            posicionesOriginales[i] = Fichas[i].getBounds();
        }
    }

    public frmMain(Game game) {
        initComponents();
        this.game = game;

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtContador = new javax.swing.JTextArea();
        BtnSalir = new javax.swing.JButton();
        lblFiguresText = new javax.swing.JLabel();
        lblTableText = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        LblFiguresTbl = new javax.swing.JLabel();
        LblCircleOrangeSmallHollow = new javax.swing.JLabel();
        LblCircleCyanBigHollow = new javax.swing.JLabel();
        LblCircleOrangeBigSolid = new javax.swing.JLabel();
        LblCircleCyanSmallSolid = new javax.swing.JLabel();
        LblCircleOrangeSmallSolid = new javax.swing.JLabel();
        LblCircleOrangeBigHollow = new javax.swing.JLabel();
        LblSquareOrangeBigHollow = new javax.swing.JLabel();
        LblSquareOrangeSmallHollow = new javax.swing.JLabel();
        LblCircleCyanBigSolid = new javax.swing.JLabel();
        LblCircleCyanSmallHollow = new javax.swing.JLabel();
        LblSquareOrangeSmallSolid = new javax.swing.JLabel();
        LblSquareCyanSmallHollow = new javax.swing.JLabel();
        LblSquareOrangeBigSolid = new javax.swing.JLabel();
        LblSquareCyanBigSolid = new javax.swing.JLabel();
        LblSquareCyanBigHollow = new javax.swing.JLabel();
        LblSquareCyanSmallSolid = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        PnlTable2C = new javax.swing.JPanel();
        PnlTable1A = new javax.swing.JPanel();
        PnlTable1C = new javax.swing.JPanel();
        PnlTable1B = new javax.swing.JPanel();
        PnlTable2B = new javax.swing.JPanel();
        PnlTable2A = new javax.swing.JPanel();
        PnlTable3A = new javax.swing.JPanel();
        PnlTable4A = new javax.swing.JPanel();
        PnlTable4B = new javax.swing.JPanel();
        PnlTable3B = new javax.swing.JPanel();
        PnlTable4C = new javax.swing.JPanel();
        PnlTable3C = new javax.swing.JPanel();
        PnlTable4D = new javax.swing.JPanel();
        PnlTable3D = new javax.swing.JPanel();
        PnlTable2D = new javax.swing.JPanel();
        PnlTable1D = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        mntIniciar = new javax.swing.JMenuItem();
        mntReiniciar = new javax.swing.JMenuItem();
        mntAbortar = new javax.swing.JMenuItem();
        mntUltimoGanador = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 203, 216));

        txtContador.setBackground(new java.awt.Color(106, 114, 169));
        txtContador.setColumns(20);
        txtContador.setRows(5);
        txtContador.setText("Seleccione en el tablero la casilla donde desea colocar la ficha \nindiada por su oponente.");
        jScrollPane1.setViewportView(txtContador);

        BtnSalir.setBackground(new java.awt.Color(81, 126, 145));
        BtnSalir.setFont(new java.awt.Font("CaskaydiaCove NF", 0, 18)); // NOI18N
        BtnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/SalirImg.png"))); // NOI18N
        BtnSalir.setText("Salir");
        BtnSalir.addActionListener(this::BtnSalirActionPerformed);

        lblFiguresText.setBackground(new java.awt.Color(35, 8, 0));
        lblFiguresText.setFont(new java.awt.Font("CaskaydiaCove NF", 0, 14)); // NOI18N
        lblFiguresText.setForeground(new java.awt.Color(7, 82, 158));
        lblFiguresText.setText("Name Player");

        lblTableText.setFont(new java.awt.Font("CaskaydiaCove NF", 0, 18)); // NOI18N
        lblTableText.setForeground(new java.awt.Color(7, 82, 158));
        lblTableText.setText("Name Player");

        jPanel4.setBackground(new java.awt.Color(148, 207, 248));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LblFiguresTbl.setText("Tablero");
        jPanel4.add(LblFiguresTbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 580, -1, -1));

        LblCircleOrangeSmallHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleCircle.png"))); // NOI18N
        jPanel4.add(LblCircleOrangeSmallHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 30, 66, -1));

        LblCircleCyanBigHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleCircleBigNColor.png"))); // NOI18N
        jPanel4.add(LblCircleCyanBigHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 110, 97, -1));

        LblCircleOrangeBigSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneCircleBig.png"))); // NOI18N
        jPanel4.add(LblCircleOrangeBigSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 320, 85, -1));

        LblCircleCyanSmallSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneCircleColor.png"))); // NOI18N
        jPanel4.add(LblCircleCyanSmallSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 250, -1, -1));

        LblCircleOrangeSmallSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneCircle.png"))); // NOI18N
        jPanel4.add(LblCircleOrangeSmallSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 240, -1, -1));

        LblCircleOrangeBigHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleCricleBig.png"))); // NOI18N
        jPanel4.add(LblCircleOrangeBigHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 110, -1, -1));

        LblSquareOrangeBigHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleFrameBig.png"))); // NOI18N
        jPanel4.add(LblSquareOrangeBigHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 430, -1, -1));

        LblSquareOrangeSmallHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleFrame.png"))); // NOI18N
        jPanel4.add(LblSquareOrangeSmallHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 550, -1, -1));

        LblCircleCyanBigSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneCircleBigNColor.png"))); // NOI18N
        jPanel4.add(LblCircleCyanBigSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 340, -1, -1));

        LblCircleCyanSmallHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleCircleColor.png"))); // NOI18N
        jPanel4.add(LblCircleCyanSmallHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 30, 63, -1));

        LblSquareOrangeSmallSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneFrame.png"))); // NOI18N
        jPanel4.add(LblSquareOrangeSmallSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 20, -1, -1));

        LblSquareCyanSmallHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleFrameColor .png"))); // NOI18N
        jPanel4.add(LblSquareCyanSmallHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 550, -1, -1));

        LblSquareOrangeBigSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneFrameBig.png"))); // NOI18N
        jPanel4.add(LblSquareOrangeBigSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 120, -1, -1));

        LblSquareCyanBigSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneFrameColorBig.png"))); // NOI18N
        jPanel4.add(LblSquareCyanBigSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 330, -1, -1));

        LblSquareCyanBigHollow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/HoleFrameBigNColor.png"))); // NOI18N
        jPanel4.add(LblSquareCyanBigHollow, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 430, -1, -1));

        LblSquareCyanSmallSolid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/PlaneFrameColor.png"))); // NOI18N
        jPanel4.add(LblSquareCyanSmallSolid, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 240, -1, -1));

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));

        PnlTable2C.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable2CLayout = new javax.swing.GroupLayout(PnlTable2C);
        PnlTable2C.setLayout(PnlTable2CLayout);
        PnlTable2CLayout.setHorizontalGroup(
            PnlTable2CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable2CLayout.setVerticalGroup(
            PnlTable2CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable1A.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable1ALayout = new javax.swing.GroupLayout(PnlTable1A);
        PnlTable1A.setLayout(PnlTable1ALayout);
        PnlTable1ALayout.setHorizontalGroup(
            PnlTable1ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable1ALayout.setVerticalGroup(
            PnlTable1ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable1C.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable1CLayout = new javax.swing.GroupLayout(PnlTable1C);
        PnlTable1C.setLayout(PnlTable1CLayout);
        PnlTable1CLayout.setHorizontalGroup(
            PnlTable1CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable1CLayout.setVerticalGroup(
            PnlTable1CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable1B.setBackground(new java.awt.Color(49, 119, 116));

        javax.swing.GroupLayout PnlTable1BLayout = new javax.swing.GroupLayout(PnlTable1B);
        PnlTable1B.setLayout(PnlTable1BLayout);
        PnlTable1BLayout.setHorizontalGroup(
            PnlTable1BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable1BLayout.setVerticalGroup(
            PnlTable1BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable2B.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable2BLayout = new javax.swing.GroupLayout(PnlTable2B);
        PnlTable2B.setLayout(PnlTable2BLayout);
        PnlTable2BLayout.setHorizontalGroup(
            PnlTable2BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable2BLayout.setVerticalGroup(
            PnlTable2BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable2A.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable2ALayout = new javax.swing.GroupLayout(PnlTable2A);
        PnlTable2A.setLayout(PnlTable2ALayout);
        PnlTable2ALayout.setHorizontalGroup(
            PnlTable2ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable2ALayout.setVerticalGroup(
            PnlTable2ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable3A.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable3ALayout = new javax.swing.GroupLayout(PnlTable3A);
        PnlTable3A.setLayout(PnlTable3ALayout);
        PnlTable3ALayout.setHorizontalGroup(
            PnlTable3ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable3ALayout.setVerticalGroup(
            PnlTable3ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable4A.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable4ALayout = new javax.swing.GroupLayout(PnlTable4A);
        PnlTable4A.setLayout(PnlTable4ALayout);
        PnlTable4ALayout.setHorizontalGroup(
            PnlTable4ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable4ALayout.setVerticalGroup(
            PnlTable4ALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable4B.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable4BLayout = new javax.swing.GroupLayout(PnlTable4B);
        PnlTable4B.setLayout(PnlTable4BLayout);
        PnlTable4BLayout.setHorizontalGroup(
            PnlTable4BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable4BLayout.setVerticalGroup(
            PnlTable4BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable3B.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable3BLayout = new javax.swing.GroupLayout(PnlTable3B);
        PnlTable3B.setLayout(PnlTable3BLayout);
        PnlTable3BLayout.setHorizontalGroup(
            PnlTable3BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable3BLayout.setVerticalGroup(
            PnlTable3BLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable4C.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable4CLayout = new javax.swing.GroupLayout(PnlTable4C);
        PnlTable4C.setLayout(PnlTable4CLayout);
        PnlTable4CLayout.setHorizontalGroup(
            PnlTable4CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable4CLayout.setVerticalGroup(
            PnlTable4CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable3C.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable3CLayout = new javax.swing.GroupLayout(PnlTable3C);
        PnlTable3C.setLayout(PnlTable3CLayout);
        PnlTable3CLayout.setHorizontalGroup(
            PnlTable3CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable3CLayout.setVerticalGroup(
            PnlTable3CLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable4D.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable4DLayout = new javax.swing.GroupLayout(PnlTable4D);
        PnlTable4D.setLayout(PnlTable4DLayout);
        PnlTable4DLayout.setHorizontalGroup(
            PnlTable4DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable4DLayout.setVerticalGroup(
            PnlTable4DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable3D.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable3DLayout = new javax.swing.GroupLayout(PnlTable3D);
        PnlTable3D.setLayout(PnlTable3DLayout);
        PnlTable3DLayout.setHorizontalGroup(
            PnlTable3DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable3DLayout.setVerticalGroup(
            PnlTable3DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable2D.setBackground(new java.awt.Color(24, 87, 77));

        javax.swing.GroupLayout PnlTable2DLayout = new javax.swing.GroupLayout(PnlTable2D);
        PnlTable2D.setLayout(PnlTable2DLayout);
        PnlTable2DLayout.setHorizontalGroup(
            PnlTable2DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable2DLayout.setVerticalGroup(
            PnlTable2DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        PnlTable1D.setBackground(new java.awt.Color(0, 51, 51));

        javax.swing.GroupLayout PnlTable1DLayout = new javax.swing.GroupLayout(PnlTable1D);
        PnlTable1D.setLayout(PnlTable1DLayout);
        PnlTable1DLayout.setHorizontalGroup(
            PnlTable1DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        PnlTable1DLayout.setVerticalGroup(
            PnlTable1DLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable1A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable1B, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2B, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3B, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4B, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable1C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable1D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable1A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable1B, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable1C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable1D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable2A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2B, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable2D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable3A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3B, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable3D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTable4A, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4B, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4C, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PnlTable4D, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
        );

        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 12, 530, 510));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 586, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(104, 104, 104)
                .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(lblTableText, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblFiguresText, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 22, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 1273, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFiguresText, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTableText))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 667, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(71, Short.MAX_VALUE))
        );

        jMenu1.setText("Juego");

        mntIniciar.setText("Iniciar");
        mntIniciar.addActionListener(this::mntIniciarActionPerformed);
        jMenu1.add(mntIniciar);

        mntReiniciar.setText("Reiniciar");
        mntReiniciar.addActionListener(this::mntReiniciarActionPerformed);
        jMenu1.add(mntReiniciar);

        mntAbortar.setText("Abortar");
        mntAbortar.addActionListener(this::mntAbortarActionPerformed);
        jMenu1.add(mntAbortar);

        mntUltimoGanador.setText("Ultimo Ganador");
        mntUltimoGanador.addActionListener(this::mntUltimoGanadorActionPerformed);
        jMenu1.add(mntUltimoGanador);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Ver");
        jMenuBar1.add(jMenu2);

        jMenu3.setText("Acerca de...");
        jMenu3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu3MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenu3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu3MouseClicked

        ImageIcon icon = new ImageIcon(getClass().getResource("/img/acerca.png"));
        JOptionPane.showMessageDialog(this, """
                                            Table - Figs 
                                            Proyecto programado I - Programacion I 
                                            Integrantes 
                                             1 - Byron Calvo Arana 
                                             2 - Daniel Rosales Contreras 
                                             3 - Jeremy Paniagua Fallas""", "Acerca de...", JOptionPane.INFORMATION_MESSAGE, icon);

    }//GEN-LAST:event_jMenu3MouseClicked

    private void mntIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mntIniciarActionPerformed
        try {
            IniciarGame();
        } catch (StartedGameException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

    }//GEN-LAST:event_mntIniciarActionPerformed

    /**
     * Reinicia la partida en curso: vacia la matriz oculta, libera las 16
     * fichas, las devuelve a su posicion original en la bandeja, pone los
     * puntos en cero y sortea de nuevo quien empieza. Los nombres de los
     * jugadores se mantienen, por eso no vuelve a pedirlos.
     */
    public void reiniciarJuego() {

        //no tiene sentido reiniciar algo que todavia no empezo
        if (!game.isIniciado()) {
            JOptionPane.showMessageDialog(this,
                    "Debe iniciar una partida antes de poder reiniciarla.",
                    "Reiniciar", JOptionPane.WARNING_MESSAGE);
            return;
        }

        //se pide confirmacion porque se pierde el avance de la partida actual
        int respuesta = JOptionPane.showConfirmDialog(this,
                "Se perdera la partida actual. Desea reiniciar?",
                "Reiniciar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        //1. se deja el tablero y las fichas como al empezar
        limpiarTablero();

        //2. los puntos de la partida vuelven a cero
        game.getPlayers()[0].setPuntos(0);
        game.getPlayers()[1].setPuntos(0);

        //3. se sortea otra vez quien tiene el primer turno
        if (game.ranPlayer() == 1) {
            game.getPlayers()[0].setTurno(true);
            game.getPlayers()[1].setTurno(false);
        } else {
            game.getPlayers()[0].setTurno(false);
            game.getPlayers()[1].setTurno(true);
        }

        //4. el tablero queda habilitado para la nueva partida
        game.setIniciado(true);

        SetTableTitleText();
    }

    /**
     * Aborta la partida en curso y deja la aplicacion igual que al abrirla: sin
     * jugadores, sin fichas colocadas y con el tablero bloqueado hasta que se
     * vuelva a usar la opcion Iniciar. A diferencia de Reiniciar, aqui tambien
     * se pierden los nombres de los jugadores.
     */
    public void abortarJuego() {

        //no tiene sentido abortar una partida que nunca empezo
        if (!game.isIniciado()) {
            JOptionPane.showMessageDialog(this,
                    "No hay ninguna partida en curso para abortar.",
                    "Abortar", JOptionPane.WARNING_MESSAGE);
            return;
        }

        //se pide confirmacion porque se pierde todo, incluidos los nombres
        int respuesta = JOptionPane.showConfirmDialog(this,
                "Se perdera la partida completa, incluidos los nombres de los "
                + "jugadores. Desea abortar?",
                "Abortar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        //1. se deja el tablero y las fichas como al empezar
        limpiarTablero();

        //2. los dos jugadores vuelven a su estado inicial: sin nombre, sin
        //numero, sin turno y sin puntos
        for (Player jugador : game.getPlayers()) {
            jugador.setName("");
            jugador.setNumPlayer(null);
            jugador.setTurno(false);
            jugador.setPuntos(0);
        }

        //3. el tablero queda bloqueado hasta que se use Juego > Iniciar
        game.setIniciado(false);

        //4. los textos vuelven al estado inicial. No se puede usar
        //SetTableTitleText() porque ese metodo lee el nombre y el numero de los
        //jugadores, que en este momento estan vacios.
        lblTableText.setText("Sin partida en curso");
        lblFiguresText.setText("Use el menu Juego > Iniciar para comenzar una partida");

        JOptionPane.showMessageDialog(this,
                "La partida fue abortada. Puede iniciar una nueva desde el menu Juego.",
                "Abortar", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Deja el tablero como al comenzar una partida: vacia la matriz oculta,
     * libera las 16 fichas, borra la ficha elegida y devuelve cada ficha a la
     * posicion que tenia en la bandeja al abrir la ventana.
     *
     * Lo usan tanto Reiniciar como Abortar, para no repetir el mismo codigo en
     * los dos metodos.
     */
    private void limpiarTablero() {

        //modelo: se vacian las 16 casillas y las fichas quedan sin usar
        game.getTable().limpiarCasillas();

        //no queda ninguna ficha pendiente de colocar
        game.setpSelected(null);

        // Cambios reiniciar fin de partida [una partida terminada (ganada o empatada) vuelve a quedar jugable al limpiar el tablero]
        game.setTerminado(false);
        // Fin cambios reiniciar fin de partida

        // Cambios limpiar contador [el marcador de puntos se limpia junto con el resto del tablero]
        txtAreaContador.setText("");
        // Fin cambios limpiar contador

        //se libera el control visual de las casillas del tablero
        for (int i = 0; i < tableroStatus.length; i++) {
            tableroStatus[i] = 0;
        }

        //cada ficha vuelve a la posicion que tenia al abrir la ventana.
        //Se usa remove + add con AbsoluteConstraints porque el AbsoluteLayout
        //guarda la posicion de cada componente y hay que reemplazarla.
        for (int i = 0; i < Fichas.length; i++) {
            java.awt.Container contenedor = Fichas[i].getParent();
            Rectangle original = posicionesOriginales[i];

            contenedor.remove(Fichas[i]);
            contenedor.add(Fichas[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(
                    original.x, original.y, original.width, original.height));

            contenedor.revalidate();
            contenedor.repaint();
        }
    }

    private void mntUltimoGanadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mntUltimoGanadorActionPerformed
        mostrarUltimoGanador();
    }//GEN-LAST:event_mntUltimoGanadorActionPerformed

    private void mntReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mntReiniciarActionPerformed
        reiniciarJuego();
    }//GEN-LAST:event_mntReiniciarActionPerformed

    private void mntAbortarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mntAbortarActionPerformed
        abortarJuego();
    }//GEN-LAST:event_mntAbortarActionPerformed

    public void IniciarGame() throws StartedGameException {
        if (!game.isIniciado()) {
            dlgGameName dGameName = new dlgGameName(this, true, game, this);
            dGameName.setLocationRelativeTo(this);
            dGameName.setVisible(true);
            //al ser modal, la ejecucion sigue aqui hasta que el dialogo se cierra
            if (dGameName.isConfirmado()) {
                game.getPlayers()[0].setNumPlayer(1);
                game.getPlayers()[1].setNumPlayer(2);
                // === INICIO CODIGO AGREGADO   ===
                // Una vez confirmados los nombres de ambos jugadores, se
                // desbloquea el tablero para permitir colocar fichas.
                game.setIniciado(true);
                // === FIN CODIGO AGREGADO ===
                //las 16 fichas ya se crearon en el constructor, antes de asociar
                //cada JLabel con su Piece. Volver a llamar crearFichas() aqui
                //agregaria 16 fichas repetidas a la lista.
                // Fin cambios generar fichas
                SetTableTitleText();
            }
        } else {
            throw new StartedGameException("No se puede iniciar el juego mientras estas en medio de una partida");
        }

    }

    public void mostrarUltimoGanador() {

        // Cambios ultimo ganador [se usa el campo ultimoGanador en vez de la comparacion contWinner == 1, que nunca cambiaba de valor]
        if (ultimoGanador != null) {
            ImageIcon icon1 = new ImageIcon(getClass().getResource("/img/iconLastWinner.png"));
            JOptionPane.showMessageDialog(this, "El ultimo Ganador fue " + ultimoGanador, "Ultimo Ganador", JOptionPane.INFORMATION_MESSAGE, icon1);
        } else {
            JOptionPane.showMessageDialog(this, "todavia no hay Ganador Registrado, Debe Ganar alguien para quedar registrado");
        }
        // Fin cambios ultimo ganador

    }

    private void BtnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSalirActionPerformed
        this.dispose();
    }//GEN-LAST:event_BtnSalirActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            com.formdev.flatlaf.FlatDarkLaf.setup();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> {
            new frmMain().setVisible(true);
        });
    }

    // Cambios metodo buscarPiezaSegura [envuelve game.findPiece() para que las 16 llamadas del constructor no se detengan si aun no hay piezas creadas]
    private Piece buscarPiezaSegura(String size, String color, String forma, boolean agujero) {
        try {
            return game.findPiece(size, color, forma, agujero);
        } catch (PieceNoFindException e) {
            return null;
        }
    }
    // Fin cambios metodo buscarPiezaSegura

    // Cambios mostrar fin de partida [anuncia el ganador o el empate y deja el resultado escrito en pantalla; lo llama DragAndDropUtil justo despues de colocar la ficha numero 16]
    /**
     * Se llama una unica vez, justo cuando se coloca la ficha 16 (el tablero
     * queda completo). Ya no importa quien complete una combinacion primero:
     * el ganador es quien haya sumado mas puntos durante toda la partida; si
     * ambos quedan con los mismos puntos, es empate.
     */
    public void mostrarFinDePartida() {

        Player jugador1 = game.getPlayers()[0];
        Player jugador2 = game.getPlayers()[1];

        Player ganador = null;
        if (jugador1.getPuntos() > jugador2.getPuntos()) {
            ganador = jugador1;
        } else if (jugador2.getPuntos() > jugador1.getPuntos()) {
            ganador = jugador2;
        }
        //si los puntos quedan iguales, ganador se queda en null -> empate

        if (ganador != null) {
            ultimoGanador = ganador.getName();

            lblTableText.setText("Gano " + ganador.getName() + " (Jugador " + ganador.getNumPlayer() + ")");
            lblFiguresText.setText("Puntaje final -> " + jugador1.getName() + ": " + jugador1.getPuntos()
                    + "   " + jugador2.getName() + ": " + jugador2.getPuntos());

            JOptionPane.showMessageDialog(this,
                    "Felicidades, " + ganador.getName() + " (Jugador " + ganador.getNumPlayer() + ") gano la partida "
                    + "con " + ganador.getPuntos() + " punto(s)!",
                    "Fin del juego", JOptionPane.INFORMATION_MESSAGE);
        } else {
            lblTableText.setText("Empate");
            lblFiguresText.setText("Puntaje final -> " + jugador1.getName() + ": " + jugador1.getPuntos()
                    + "   " + jugador2.getName() + ": " + jugador2.getPuntos());

            JOptionPane.showMessageDialog(this,
                    "Empate: las 16 fichas quedaron colocadas y ambos jugadores sumaron "
                    + jugador1.getPuntos() + " punto(s).",
                    "Fin del juego", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    // Fin cambios mostrar fin de partida

    // Cambios contador de puntos [escribe en txtAreaContador el puntaje de cada jugador; se llama tras colocar cada ficha, a partir de la primera]
    /**
     * Escribe en txtAreaContador el puntaje que lleva cada jugador hasta el
     * momento. Se llama despues de colocar cada ficha (a partir de la
     * primera), para que el marcador se vea actualizado durante toda la
     * partida.
     *
     * IMPORTANTE: txtAreaContador debe agregarse como un JTextArea desde el
     * Diseñador grafico de NetBeans (no por codigo), con ese mismo nombre en
     * la propiedad "Variable Name", para que este metodo compile.
     */
    public void actualizarContador() {

        Player jugador1 = game.getPlayers()[0];
        Player jugador2 = game.getPlayers()[1];

        txtAreaContador.setText(
                jugador1.getName() + " (Jugador 1): " + jugador1.getPuntos() + " punto(s)\n"
                + jugador2.getName() + " (Jugador 2): " + jugador2.getPuntos() + " punto(s)");
    }
    // Fin cambios contador de puntos

    /**
     * Actualiza los textos de la pantalla segun la fase del juego: si todavia
     * no hay ficha elegida le pide al rival que elija una, y si ya hay una
     * elegida le indica al jugador en turno que la coloque en el tablero.
     */
    public void SetTableTitleText() {

        Player enTurno = game.getJugadorActual();
        Player rival = game.getJugadorRival();

        lblTableText.setText("Turno: " + enTurno.getName() + " (Jugador " + enTurno.getNumPlayer() + ")");

        if (game.getpSelected() == null) {
            //fase de seleccion: elige el rival, no el jugador en turno
            lblFiguresText.setText(rival.getName() + " (Jugador " + rival.getNumPlayer() + ")" + " elija la ficha para " + enTurno.getName() + " (Jugador " + enTurno.getNumPlayer() + ")");
        } else {
            //fase de colocacion: el jugador en turno ubica la ficha indicada
            lblFiguresText.setText(enTurno.getName() + " (Jugador " + enTurno.getNumPlayer() + ")" + " coloque la ficha que le indico su rival");
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnSalir;
    private javax.swing.JLabel LblCircleCyanBigHollow;
    private javax.swing.JLabel LblCircleCyanBigSolid;
    private javax.swing.JLabel LblCircleCyanSmallHollow;
    private javax.swing.JLabel LblCircleCyanSmallSolid;
    private javax.swing.JLabel LblCircleOrangeBigHollow;
    private javax.swing.JLabel LblCircleOrangeBigSolid;
    private javax.swing.JLabel LblCircleOrangeSmallHollow;
    private javax.swing.JLabel LblCircleOrangeSmallSolid;
    private javax.swing.JLabel LblFiguresTbl;
    private javax.swing.JLabel LblSquareCyanBigHollow;
    private javax.swing.JLabel LblSquareCyanBigSolid;
    private javax.swing.JLabel LblSquareCyanSmallHollow;
    private javax.swing.JLabel LblSquareCyanSmallSolid;
    private javax.swing.JLabel LblSquareOrangeBigHollow;
    private javax.swing.JLabel LblSquareOrangeBigSolid;
    private javax.swing.JLabel LblSquareOrangeSmallHollow;
    private javax.swing.JLabel LblSquareOrangeSmallSolid;
    private javax.swing.JPanel PnlTable1A;
    private javax.swing.JPanel PnlTable1B;
    private javax.swing.JPanel PnlTable1C;
    private javax.swing.JPanel PnlTable1D;
    private javax.swing.JPanel PnlTable2A;
    private javax.swing.JPanel PnlTable2B;
    private javax.swing.JPanel PnlTable2C;
    private javax.swing.JPanel PnlTable2D;
    private javax.swing.JPanel PnlTable3A;
    private javax.swing.JPanel PnlTable3B;
    private javax.swing.JPanel PnlTable3C;
    private javax.swing.JPanel PnlTable3D;
    private javax.swing.JPanel PnlTable4A;
    private javax.swing.JPanel PnlTable4B;
    private javax.swing.JPanel PnlTable4C;
    private javax.swing.JPanel PnlTable4D;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFiguresText;
    private javax.swing.JLabel lblTableText;
    private javax.swing.JMenuItem mntAbortar;
    private javax.swing.JMenuItem mntIniciar;
    private javax.swing.JMenuItem mntReiniciar;
    private javax.swing.JMenuItem mntUltimoGanador;
    private javax.swing.JTextArea txtContador;
    // End of variables declaration//GEN-END:variables
}
