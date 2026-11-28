package interfaces;

public class PainelFuradeira extends javax.swing.JPanel {

    public PainelFuradeira() {
        initComponents();
    }

    public entidades.Furadeira.Perfuração getSelectedPerfuração() {
        int indice = perfuraçãoComboBox.getSelectedIndex();

        if (indice >= 0) {
            return entidades.Furadeira.Perfuração.values()[indice];
        }
        return null;
    }

    public void setSelectedPerfuração(entidades.Furadeira.Perfuração perfuração) {
        if (perfuração != null) {
            perfuraçãoComboBox.setSelectedIndex(perfuração.ordinal());
        } else {
            perfuraçãoComboBox.setSelectedIndex(-1);
        }
    }

    public String getAplicação() {
        String aplicação_str = aplicaçãoTextField.getText();
        if (!aplicação_str.isEmpty()) {
            return aplicação_str;
        } else {
            return null;
        }
    }

    public void setAplicação(String aplicação) {
        aplicaçãoTextField.setText(aplicação);
    }

    public void limparCampos() {
        perfuraçãoComboBox.setSelectedIndex(-1);
        aplicaçãoTextField.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        aplicaçãoTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        perfuraçãoComboBox = new javax.swing.JComboBox<>();

        jLabel1.setText("Aplicação");

        jLabel2.setText("Perfuração");

        perfuraçãoComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Metal", "Madeira", "Alvenaria" }));
        perfuraçãoComboBox.addActionListener(this::perfuraçãoComboBoxActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(aplicaçãoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(perfuraçãoComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(280, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(aplicaçãoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(perfuraçãoComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(265, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void perfuraçãoComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_perfuraçãoComboBoxActionPerformed

    }//GEN-LAST:event_perfuraçãoComboBoxActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField aplicaçãoTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JComboBox<String> perfuraçãoComboBox;
    // End of variables declaration//GEN-END:variables
}
