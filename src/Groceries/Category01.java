
package Groceries;

import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class Category01 extends javax.swing.JFrame {
    private JFrame frame;


    public Category01() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btneditdb = new javax.swing.JButton();
        btnview = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        btnreporttable = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(null);

        btneditdb.setFont(new java.awt.Font("STXihei", 1, 24)); // NOI18N
        btneditdb.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/new product.png"))); // NOI18N
        btneditdb.setText("Edit");
        btneditdb.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btneditdb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditdbActionPerformed(evt);
            }
        });
        jPanel1.add(btneditdb);
        btneditdb.setBounds(160, 180, 230, 60);

        btnview.setFont(new java.awt.Font("STXihei", 1, 24)); // NOI18N
        btnview.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/details product.png"))); // NOI18N
        btnview.setText("List of Streets");
        btnview.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnviewActionPerformed(evt);
            }
        });
        jPanel1.add(btnview);
        btnview.setBounds(160, 260, 230, 60);

        btnexit.setFont(new java.awt.Font("STXihei", 1, 18)); // NOI18N
        btnexit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/exit_1.png"))); // NOI18N
        btnexit.setText("Exit");
        btnexit.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexitActionPerformed(evt);
            }
        });
        jPanel1.add(btnexit);
        btnexit.setBounds(220, 420, 100, 60);

        btnreporttable.setFont(new java.awt.Font("STXihei", 1, 24)); // NOI18N
        btnreporttable.setText("Reported Issues");
        btnreporttable.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnreporttable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnreporttableActionPerformed(evt);
            }
        });
        jPanel1.add(btnreporttable);
        btnreporttable.setBounds(160, 340, 230, 60);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/newbg.png"))); // NOI18N
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 0, 540, 560);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 539, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 559, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexitActionPerformed
        frame = new JFrame("Cancel");
         if (JOptionPane.showConfirmDialog(frame, "Confirm If You want to Exit", "Category",
                 JOptionPane.YES_NO_OPTION)==JOptionPane.YES_NO_OPTION) {
             System.exit(0);
         }
    }//GEN-LAST:event_btnexitActionPerformed

    private void btneditdbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditdbActionPerformed
                   
        Groceries gb = new Groceries();
        gb.setVisible(true);
        dispose();
    }//GEN-LAST:event_btneditdbActionPerformed

    private void btnviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnviewActionPerformed
        
        View vw = new View();
        vw.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnviewActionPerformed

    private void btnreporttableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnreporttableActionPerformed
        
        ReportTable rt = new ReportTable();
        rt.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_btnreporttableActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Category01.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Category01.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Category01.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Category01.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Category01().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btneditdb;
    private javax.swing.JButton btnexit;
    private javax.swing.JButton btnreporttable;
    private javax.swing.JButton btnview;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
