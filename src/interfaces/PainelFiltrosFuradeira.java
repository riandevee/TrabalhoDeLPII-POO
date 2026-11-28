package interfaces;

import entidades.Furadeira;
import entidades.Furadeira.Perfuração;

public class PainelFiltrosFuradeira extends javax.swing.JPanel {

    public PainelFiltrosFuradeira() {
        initComponents();
    }

    public Furadeira.Perfuração getSelectedPerfuração() {
        if (jRadioButton2.isSelected()) {
            return Furadeira.Perfuração.Metal;
        }
        if (jRadioButton1.isSelected()) {
            return Furadeira.Perfuração.Madeira;
        }
        if (jRadioButton3.isSelected()) {
            return Furadeira.Perfuração.Alvenaria;
        }
        return null;
    }

    public void limparFiltros() {
        if (perfuracaoButtonGroup != null) {
            perfuracaoButtonGroup.clearSelection();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        perfuracaoButtonGroup = new javax.swing.ButtonGroup();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();

        perfuracaoButtonGroup.add(jRadioButton1);
        jRadioButton1.setMnemonic('1');
        jRadioButton1.setText("Madeira");

        perfuracaoButtonGroup.add(jRadioButton2);
        jRadioButton2.setMnemonic('0');
        jRadioButton2.setText("Metal");
        jRadioButton2.addActionListener(this::jRadioButton2ActionPerformed);

        perfuracaoButtonGroup.add(jRadioButton3);
        jRadioButton3.setMnemonic('2');
        jRadioButton3.setText("Alvenaria");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton1)
                    .addComponent(jRadioButton3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.ButtonGroup perfuracaoButtonGroup;
    // End of variables declaration//GEN-END:variables
}
