package gui;

import logic.Burung;
import logic.Pipa;
import logic.SistemGame;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class MainFrame extends javax.swing. JFrame {
    
    private Burung bird;
    private Pipa rintanganAtas;
    private Pipa rintanganBawah;
    private Timer gameTimer;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    
    public MainFrame() {
        initComponents();
        
        jPanel1.setLayout(null); 
        
        bird = new Burung(labelBurung);
        rintanganAtas = new Pipa(labelPipaAtas);
        rintanganBawah = new Pipa(labelPipaBawah);
        
        mulaiGame();
        
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
                    bird.lompat();
                }
            }
        });
    }
    
    private void mulaiGame() {
        gameTimer = new Timer(25, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                bird.perbaruiPosisi(); 
                rintanganAtas.perbaruiPosisi();
                rintanganBawah.perbaruiPosisi();
                
                
                if (labelPipaAtas.getX() < -80) { 
                    int posisiUjungKanan = jPanel1.getWidth(); 
                    
                    
                    int nilaiAcak = new java.util.Random().nextInt(140) - 70; 

                    int yBaruAtas = -250 + nilaiAcak; 
                    int yBaruBawah = 350 + nilaiAcak;
                    
                    rintanganAtas.resetPosisi(posisiUjungKanan, yBaruAtas);
                    rintanganBawah.resetPosisi(posisiUjungKanan, yBaruBawah);
                    
                    int skorSaatIni = Integer.parseInt(labelSkor.getText());
                    labelSkor.setText(String.valueOf(skorSaatIni + 1));
                }
                
                boolean nabrakAtas = SistemGame.cekTabrakan(labelBurung, labelPipaAtas);
                boolean nabrakBawah = SistemGame.cekTabrakan(labelBurung, labelPipaBawah);
                boolean jatuh = SistemGame.cekJatuh(labelBurung, jPanel1.getHeight());
                
                
                if (nabrakAtas || nabrakBawah || jatuh) {
                    gameTimer.stop();  
                    
                    String skorAkhir = labelSkor.getText();
                    
                    new LayarGameOver(skorAkhir).setVisible(true);
                    
                    MainFrame.this.dispose(); 
                }
            }
        });
        
        gameTimer.start();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        labelBurung = new javax.swing.JLabel();
        labelPipaBawah = new javax.swing.JLabel();
        labelPipaAtas = new javax.swing.JLabel();
        labelSkor = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelBurung.setIcon(new javax.swing.ImageIcon(getClass().getResource("/asset/bird.png"))); // NOI18N
        jPanel1.add(labelBurung, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        labelPipaBawah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/asset/pipaBawahh.png"))); // NOI18N
        jPanel1.add(labelPipaBawah, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 60, 500));

        labelPipaAtas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/asset/pipaAtass.png"))); // NOI18N
        jPanel1.add(labelPipaAtas, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, -380, -1, -1));

        labelSkor.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        labelSkor.setForeground(new java.awt.Color(0, 0, 0));
        labelSkor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelSkor.setText("0");
        jPanel1.add(labelSkor, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 110, 80));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelBurung;
    private javax.swing.JLabel labelPipaAtas;
    private javax.swing.JLabel labelPipaBawah;
    private javax.swing.JLabel labelSkor;
    // End of variables declaration//GEN-END:variables
}
