package interfaces;

import entidades.Betoneira;

public class PainelBetoneira extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PainelBetoneira.class.getName());

    public PainelBetoneira() {
        initComponents();
    }

    public String getCapacidade() {
        String capacidade = capacidadeTextField.getText();
        if (capacidade.isEmpty()) {
            return null;
        } else {
            return capacidade;
        }
    }

    public void setCapacidade(String capacidade) {
        capacidadeTextField.setText(capacidade);
    }

    public String getVoltagem() {
        String voltagem = voltagemTextField.getText();
        if (voltagem.isEmpty()) {
            return null;
        } else {
            return voltagem;
        }
    }

    public void setVoltagem(String voltagem) {
        voltagemTextField.setText(voltagem);
    }

    public entidades.Betoneira.TipoBetoneira getTipoBetoneira() {
        int indice = tipoBetoneiraComboBox.getSelectedIndex();
        if (indice >= 0) {
            return entidades.Betoneira.TipoBetoneira.values()[indice];
        }
        return null;
    }

    public void setTipoBetoneira(entidades.Betoneira.TipoBetoneira tipo) {
        if (tipo != null) {
            tipoBetoneiraComboBox.setSelectedIndex(tipo.ordinal());
        } else {
            tipoBetoneiraComboBox.setSelectedIndex(-1);
        }
    }

    public void limparCampos() {
        capacidadeTextField.setText("");
        voltagemTextField.setText("");
        tipoBetoneiraComboBox.setSelectedIndex(-1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        capacidadeTextField = new javax.swing.JTextField();
        voltagemTextField = new javax.swing.JTextField();
        tipoBetoneiraComboBox = new javax.swing.JComboBox<>();

        jLabel1.setText("Capacidade");

        jLabel2.setText("Voltagem");

        jLabel3.setText("Tipo  da Betoneira");

        capacidadeTextField.addActionListener(this::capacidadeTextFieldActionPerformed);

        voltagemTextField.addActionListener(this::voltagemTextFieldActionPerformed);

        tipoBetoneiraComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hobby", "Semi_profissional", "Profissional" }));
        tipoBetoneiraComboBox.addActionListener(this::tipoBetoneiraComboBoxActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tipoBetoneiraComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(capacidadeTextField, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(voltagemTextField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(capacidadeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(7, 7, 7)
                .addComponent(voltagemTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tipoBetoneiraComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void capacidadeTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_capacidadeTextFieldActionPerformed

    }//GEN-LAST:event_capacidadeTextFieldActionPerformed

    private void voltagemTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voltagemTextFieldActionPerformed

    }//GEN-LAST:event_voltagemTextFieldActionPerformed

    private void tipoBetoneiraComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipoBetoneiraComboBoxActionPerformed

    }//GEN-LAST:event_tipoBetoneiraComboBoxActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField capacidadeTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JComboBox<String> tipoBetoneiraComboBox;
    private javax.swing.JTextField voltagemTextField;
    // End of variables declaration//GEN-END:variables
}
