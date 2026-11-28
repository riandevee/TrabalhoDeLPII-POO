package interfaces;

import entidades.Betoneira;
import entidades.Betoneira.TipoBetoneira;

public class PainelFiltrosBetoneira extends javax.swing.JPanel {

    public PainelFiltrosBetoneira() {
        initComponents();
        tipo_betoneiraButtonGroup.add(jRadioButton1);
        tipo_betoneiraButtonGroup.add(jRadioButton2);
        tipo_betoneiraButtonGroup.add(jRadioButton3);
    }

    public Betoneira.TipoBetoneira getSelectedTipoBetoneira() {
        if (jRadioButton1.isSelected()) {
            return Betoneira.TipoBetoneira.hobby;
        }
        if (jRadioButton2.isSelected()) {
            return Betoneira.TipoBetoneira.semi_profissional;
        }
        if (jRadioButton3.isSelected()) {
            return Betoneira.TipoBetoneira.profissional;
        }
        return null;
    }

    public void limparFiltros() {
        if (tipo_betoneiraButtonGroup != null) {
            tipo_betoneiraButtonGroup.clearSelection();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tipo_betoneiraButtonGroup = new javax.swing.ButtonGroup();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();

        jRadioButton1.setMnemonic('0');
        jRadioButton1.setText("Hobby");

        jRadioButton2.setMnemonic('1');
        jRadioButton2.setText("Semi-Profissional");

        jRadioButton3.setMnemonic('2');
        jRadioButton3.setText("Profissional");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton1)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.ButtonGroup tipo_betoneiraButtonGroup;
    // End of variables declaration//GEN-END:variables
}
