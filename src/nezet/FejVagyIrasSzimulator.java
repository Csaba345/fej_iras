package nezet;

import java.util.Random;

public class FejVagyIrasSzimulator extends javax.swing.JFrame {

    private static Random rnd = new Random();
    
    public FejVagyIrasSzimulator() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        pnlBeallitas = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        numDobasokSzama = new javax.swing.JSpinner();
        chbUtolso = new javax.swing.JCheckBox();
        rdbSzokoz = new javax.swing.JRadioButton();
        rdbVesszo = new javax.swing.JRadioButton();
        pnlMegjelenit = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMegjelenit = new javax.swing.JTextArea();
        btnIndit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Fej vagy Írás?");
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);

        pnlBeallitas.setBorder(javax.swing.BorderFactory.createTitledBorder("Beállítások"));

        jLabel1.setText("Dobások száma:");

        numDobasokSzama.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));

        chbUtolso.setSelected(true);
        chbUtolso.setText("Újat hozzáfűzi");

        buttonGroup1.add(rdbSzokoz);
        rdbSzokoz.setSelected(true);
        rdbSzokoz.setText("Szóközzel választ");

        buttonGroup1.add(rdbVesszo);
        rdbVesszo.setText("Vesszővel választ");

        javax.swing.GroupLayout pnlBeallitasLayout = new javax.swing.GroupLayout(pnlBeallitas);
        pnlBeallitas.setLayout(pnlBeallitasLayout);
        pnlBeallitasLayout.setHorizontalGroup(
            pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBeallitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(chbUtolso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlBeallitasLayout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(numDobasokSzama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(rdbSzokoz)
                    .addComponent(rdbVesszo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlBeallitasLayout.setVerticalGroup(
            pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBeallitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(numDobasokSzama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chbUtolso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbSzokoz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbVesszo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlMegjelenit.setBorder(javax.swing.BorderFactory.createTitledBorder("Megjelenítés"));

        txaMegjelenit.setColumns(10);
        txaMegjelenit.setFont(new java.awt.Font("Consolas", 0, 14)); // NOI18N
        txaMegjelenit.setRows(5);
        jScrollPane1.setViewportView(txaMegjelenit);

        javax.swing.GroupLayout pnlMegjelenitLayout = new javax.swing.GroupLayout(pnlMegjelenit);
        pnlMegjelenit.setLayout(pnlMegjelenitLayout);
        pnlMegjelenitLayout.setHorizontalGroup(
            pnlMegjelenitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMegjelenitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlMegjelenitLayout.setVerticalGroup(
            pnlMegjelenitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMegjelenitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        btnIndit.setText("Indít");
        btnIndit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlMegjelenit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnIndit, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlMegjelenit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnIndit)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnInditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInditActionPerformed
        String erme = "F";
        int ism = 1;
        int dobasokSzama = (int)numDobasokSzama.getValue();
        while(ism <= dobasokSzama){
            /* dobás */
            boolean dobas = rnd.nextBoolean();//[0;1[
            
            /* ellenőrzés */
            if(dobas){
                erme = "I";
            }   

            
            /* korábbi és aktuális kimenet */
            String korabbi = txaMegjelenit.getText() + "\n";
            txaMegjelenit.setText(korabbi + dobas + ": " + erme);
            
            /* ciklus kilépő feltételének beállítása */
            ism = ism + 1;
        }
    }//GEN-LAST:event_btnInditActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FejVagyIrasSzimulator().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIndit;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox chbUtolso;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner numDobasokSzama;
    private javax.swing.JPanel pnlBeallitas;
    private javax.swing.JPanel pnlMegjelenit;
    private javax.swing.JRadioButton rdbSzokoz;
    private javax.swing.JRadioButton rdbVesszo;
    private javax.swing.JTextArea txaMegjelenit;
    // End of variables declaration//GEN-END:variables
}
