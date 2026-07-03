package gui;

public class LayarGameOver extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LayarGameOver.class.getName());

    public LayarGameOver(String skorTerakhir) {
        initComponents();
        labelSkorAkhir.setText("Skor Akhir: " + skorTerakhir);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        labelSkorAkhir = new javax.swing.JLabel();
        btnMainLagi = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("GAME OVER");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        labelSkorAkhir.setForeground(new java.awt.Color(0, 0, 0));
        labelSkorAkhir.setText("Skor Akhir: 0");
        jPanel1.add(labelSkorAkhir, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, -1, -1));

        btnMainLagi.setText("NEW GAME");
        btnMainLagi.addActionListener(this::btnMainLagiActionPerformed);
        jPanel1.add(btnMainLagi, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        btnKeluar.setText("KELUAR");
        btnKeluar.addActionListener(this::btnKeluarActionPerformed);
        jPanel1.add(btnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 100, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnMainLagiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMainLagiActionPerformed
        this.dispose();
        new MainFrame().setVisible(true); 
    }//GEN-LAST:event_btnMainLagiActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new LayarGameOver("0").setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnMainLagi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel labelSkorAkhir;
    // End of variables declaration//GEN-END:variables
}
