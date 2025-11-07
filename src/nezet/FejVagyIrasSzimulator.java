package nezet;

import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JRadioButton;

public class FejVagyIrasSzimulator extends javax.swing.JFrame {

    private static Random rnd = new Random();
    
    public FejVagyIrasSzimulator() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        pnDobás = new javax.swing.JPanel();
        pnlMegjelenit = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMegjelenit = new javax.swing.JTextArea();
        pnlBeallitas = new javax.swing.JPanel();
        jpanel = new javax.swing.JLabel();
        chbHozzafuz = new javax.swing.JSpinner();
        chbUtolso = new javax.swing.JCheckBox();
        rdbSzokoz = new javax.swing.JRadioButton();
        rdbVesszo = new javax.swing.JRadioButton();
        btnIndit = new javax.swing.JButton();
        pnlJatek = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Fej = new javax.swing.JRadioButton();
        Írás = new javax.swing.JRadioButton();
        jRadioButton1 = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Fej vagy Írás?");
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);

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

        pnlBeallitas.setBorder(javax.swing.BorderFactory.createTitledBorder("Beállítások"));

        jpanel.setText("Dobások száma:");

        chbHozzafuz.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));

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
                            .addComponent(jpanel)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(chbHozzafuz, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(rdbSzokoz)
                    .addComponent(rdbVesszo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlBeallitasLayout.setVerticalGroup(
            pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBeallitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jpanel)
                    .addComponent(chbHozzafuz, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chbUtolso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbSzokoz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbVesszo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnIndit.setText("Indít");
        btnIndit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnDobásLayout = new javax.swing.GroupLayout(pnDobás);
        pnDobás.setLayout(pnDobásLayout);
        pnDobásLayout.setHorizontalGroup(
            pnDobásLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnDobásLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnDobásLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlMegjelenit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnIndit, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        pnDobásLayout.setVerticalGroup(
            pnDobásLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnDobásLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlMegjelenit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnIndit)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Dobás", pnDobás);

        jLabel1.setText("Tippem:");

        Fej.setText("Fej");
        Fej.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FejActionPerformed(evt);
            }
        });

        Írás.setText("Írás");
        Írás.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ÍrásActionPerformed(evt);
            }
        });

        jRadioButton1.setText("jRadioButton1");

        javax.swing.GroupLayout pnlJatekLayout = new javax.swing.GroupLayout(pnlJatek);
        pnlJatek.setLayout(pnlJatekLayout);
        pnlJatekLayout.setHorizontalGroup(
            pnlJatekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlJatekLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlJatekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Fej)
                    .addComponent(jLabel1)
                    .addComponent(Írás)
                    .addComponent(jRadioButton1))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        pnlJatekLayout.setVerticalGroup(
            pnlJatekLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlJatekLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Fej)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Írás)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton1)
                .addContainerGap(215, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Játék", pnlJatek);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
 


    private void btnInditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInditActionPerformed

        String erme = "F";
        int ism = 1;
        int dobasokSzama = (int)chbHozzafuz.getValue();
        if(!chbHozzafuz.isSelected());
         txaMegjelenit.setText("");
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
        
        JFrame ablak = new JFrame("Fej vagy Írás");

        JLabel lblTipp = new JLabel("Tippem:");
        
;
        }
        
    }//GEN-LAST:event_btnInditActionPerformed

    private void FejActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FejActionPerformed
       JRadioButton fej = new JRadioButton("Fej");
    }//GEN-LAST:event_FejActionPerformed
        
    private void ÍrásActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ÍrásActionPerformed
      JRadioButton iras = new JRadioButton("Írás");
    }//GEN-LAST:event_ÍrásActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton Fej;
    private javax.swing.JButton btnIndit;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JSpinner chbHozzafuz;
    private javax.swing.JCheckBox chbUtolso;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel jpanel;
    private javax.swing.JPanel pnDobás;
    private javax.swing.JPanel pnlBeallitas;
    private javax.swing.JPanel pnlJatek;
    private javax.swing.JPanel pnlMegjelenit;
    private javax.swing.JRadioButton rdbSzokoz;
    private javax.swing.JRadioButton rdbVesszo;
    private javax.swing.JTextArea txaMegjelenit;
    private javax.swing.JRadioButton Írás;
    // End of variables declaration//GEN-END:variables
}
