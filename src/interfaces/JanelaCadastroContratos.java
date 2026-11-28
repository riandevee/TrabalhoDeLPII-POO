package interfaces;

import controles.ControladorCadastroContratos;
import entidades.Contrato;
import entidades.Empreiteiro;
import entidades.Obra;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class JanelaCadastroContratos extends javax.swing.JFrame {

    ControladorCadastroContratos controlador;
    DefaultListModel modelo_lista_contratos;
    Empreiteiro[] empreiteiros_cadastrados;
    Obra[] obras_cadastradas;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaCadastroContratos.class.getName());

    public JanelaCadastroContratos(ControladorCadastroContratos controlador) {
        this.controlador = controlador;
        empreiteiros_cadastrados = Empreiteiro.getVisões();
        obras_cadastradas = Obra.getVisões();
        initComponents();
        precoUnitarioRadioButton.setMnemonic('\u0000');
        empreitadaGlobalRadioButton.setMnemonic('\u0001');
        obras_cadastradasComboBox.setModel(new javax.swing.DefaultComboBoxModel(obras_cadastradas));
        empreiteiros_cadastradosComboBox.setModel(new javax.swing.DefaultComboBoxModel(empreiteiros_cadastrados));
        nivel_exigenciaComboBox.setModel(new javax.swing.DefaultComboBoxModel(Contrato.NívelExigência.values()));
        modelo_lista_contratos = (DefaultListModel) contratos_cadastradosList.getModel();
        inicializarListaContratos();
        limparCampos();
    }

    private void inicializarListaContratos() {
        modelo_lista_contratos.clear();
        Contrato[] visões = Contrato.getVisões();
        for (Contrato visão : visões) {
            modelo_lista_contratos.addElement(visão);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tipo_contratoButtonGroup = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        contratos_cadastradosList = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        sequencialTextField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        obras_cadastradasComboBox = new javax.swing.JComboBox<>();
        empreiteiros_cadastradosComboBox = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        nivel_exigenciaComboBox = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        precoUnitarioRadioButton = new javax.swing.JRadioButton();
        empreitadaGlobalRadioButton = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        data_assinaturaTextField = new javax.swing.JTextField();
        inserirButton = new javax.swing.JButton();
        consultarButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        alterarButton = new javax.swing.JButton();
        limparCamposButton = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cadastrar Contratos");

        contratos_cadastradosList.setModel(new DefaultListModel());
        jScrollPane2.setViewportView(contratos_cadastradosList);

        jScrollPane1.setViewportView(jScrollPane2);

        jLabel1.setText("Ordem do Contrato");

        sequencialTextField.setEditable(false);
        sequencialTextField.addActionListener(this::sequencialTextFieldActionPerformed);

        jLabel2.setText("Empreiteiros Cadastrados");

        jLabel3.setText("Obras Cadastradas");

        obras_cadastradasComboBox.addActionListener(this::obras_cadastradasComboBoxActionPerformed);

        empreiteiros_cadastradosComboBox.addActionListener(this::empreiteiros_cadastradosComboBoxActionPerformed);

        jLabel4.setText("Nível de Exigência");

        nivel_exigenciaComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Flexível", "Padrão", "Rigorosa" }));
        nivel_exigenciaComboBox.addActionListener(this::nivel_exigenciaComboBoxActionPerformed);

        jLabel5.setText("Tipo de Contrato");

        tipo_contratoButtonGroup.add(precoUnitarioRadioButton);
        precoUnitarioRadioButton.setMnemonic('0');
        precoUnitarioRadioButton.setText("Empreitada Global");

        tipo_contratoButtonGroup.add(empreitadaGlobalRadioButton);
        empreitadaGlobalRadioButton.setMnemonic('1');
        empreitadaGlobalRadioButton.setText("Preço Unitário");
        empreitadaGlobalRadioButton.addActionListener(this::empreitadaGlobalRadioButtonActionPerformed);

        jLabel6.setText("Data e Hora da Assinatura");

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(this::inserirButtonActionPerformed);

        consultarButton.setText("Consultar");
        consultarButton.addActionListener(this::consultarButtonActionPerformed);

        removerButton.setText("Remover");
        removerButton.addActionListener(this::removerButtonActionPerformed);

        alterarButton.setText("Alterar");
        alterarButton.addActionListener(this::alterarButtonActionPerformed);

        limparCamposButton.setText("Limpar");
        limparCamposButton.addActionListener(this::limparCamposButtonActionPerformed);

        jLabel7.setText("Contratos Cadastrados");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(precoUnitarioRadioButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(empreitadaGlobalRadioButton))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(data_assinaturaTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(inserirButton)
                        .addGap(18, 18, 18)
                        .addComponent(consultarButton)
                        .addGap(18, 18, 18)
                        .addComponent(removerButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(alterarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(limparCamposButton))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(sequencialTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(obras_cadastradasComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(empreiteiros_cadastradosComboBox, 0, 160, Short.MAX_VALUE)
                            .addComponent(nivel_exigenciaComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(685, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jLabel7)))
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(sequencialTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(obras_cadastradasComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(empreiteiros_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(nivel_exigenciaComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(precoUnitarioRadioButton)
                    .addComponent(empreitadaGlobalRadioButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(data_assinaturaTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inserirButton)
                    .addComponent(consultarButton)
                    .addComponent(removerButton)
                    .addComponent(alterarButton)
                    .addComponent(limparCamposButton))
                .addContainerGap(275, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sequencialTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sequencialTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sequencialTextFieldActionPerformed

    private void empreiteiros_cadastradosComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_empreiteiros_cadastradosComboBoxActionPerformed

    }//GEN-LAST:event_empreiteiros_cadastradosComboBoxActionPerformed

    private void nivel_exigenciaComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nivel_exigenciaComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nivel_exigenciaComboBoxActionPerformed

    private void empreitadaGlobalRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_empreitadaGlobalRadioButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_empreitadaGlobalRadioButtonActionPerformed

    private void inserirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirButtonActionPerformed
        Contrato contrato = obtémContratoInformado();
        String mensagem_erro = null;

        if (contrato != null) {
            mensagem_erro = controlador.inserirContrato(contrato);
        } else {
            mensagem_erro = "Algum atributo do contrato não foi informado";
        }

        if (mensagem_erro == null) {
            int sequencial = Contrato.ultimoSequencial();
            contrato.setSequencial(sequencial);
            modelo_lista_contratos.addElement(contrato.getVisão());
            contratos_cadastradosList.setSelectedIndex(modelo_lista_contratos.size() - 1);
            sequencialTextField.setText("" + sequencial);
            data_assinaturaTextField.setText(Contrato.formatarDataHora(contrato.getData_assinatura().toString()));
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_inserirButtonActionPerformed

    private void alterarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarButtonActionPerformed
        Contrato contrato = obtémContratoInformado();
        String mensagem_erro = null;

        if (contrato != null) {
            mensagem_erro = controlador.alterarContrato(contrato);
        } else {
            mensagem_erro = "Algum atributo do contrato não foi informado";
        }
        if (mensagem_erro != null) {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_alterarButtonActionPerformed

    private void consultarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarButtonActionPerformed
        Contrato visão_contrato = (Contrato) (Object) contratos_cadastradosList.getSelectedValue();
        Contrato contrato = null;
        String mensagem_erro = null;
        if (visão_contrato != null) {
            contrato = Contrato.buscarContrato(visão_contrato.getSequencial());
            if (contrato == null) {
                mensagem_erro = "Contrato não cadastrado";
            }

        } else {
            mensagem_erro = "Nenhum contrato selecionado";
        }
        if (mensagem_erro == null) {
            sequencialTextField.setText(contrato.getSequencial() + "");

            obras_cadastradasComboBox.setSelectedItem(getVisãoObraSelecionada(contrato));
            empreiteiros_cadastradosComboBox.setSelectedItem(getVisãoEmpreiteiroSelecionado(contrato));
            nivel_exigenciaComboBox.setSelectedItem(contrato.getNível_exigência());
            selecioneTipoContratoRadioButton(contrato.getTipo_contrato());
            data_assinaturaTextField.setText(Contrato.formatarDataHora(contrato.getData_assinatura().toString()));
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_consultarButtonActionPerformed

    private void limparCamposButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCamposButtonActionPerformed
        sequencialTextField.setText("");
        obras_cadastradasComboBox.setSelectedIndex(-1);
        empreiteiros_cadastradosComboBox.setSelectedIndex(-1);
        nivel_exigenciaComboBox.setSelectedIndex(-1);
        tipo_contratoButtonGroup.clearSelection();
        data_assinaturaTextField.setText("");
    }//GEN-LAST:event_limparCamposButtonActionPerformed

    private void obras_cadastradasComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obras_cadastradasComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_obras_cadastradasComboBoxActionPerformed

    private void removerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerButtonActionPerformed
        Contrato visão_contrato = (Contrato)(Object) contratos_cadastradosList.getSelectedValue();
        String mensagem_erro = null;

        if (visão_contrato != null) {
            mensagem_erro = controlador.removerContrato(visão_contrato.getSequencial());
        } else {
            mensagem_erro = "Nenhum contrato selecionado";
        }

        if (mensagem_erro == null) {
            modelo_lista_contratos.removeElement(visão_contrato);
            limparCampos();
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_removerButtonActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new JanelaCadastroContratos(null).setVisible(true));
    }

    private Contrato obtémContratoInformado() {
        String sequencial_str = sequencialTextField.getText();
        int sequencial = 0;
        if (!sequencial_str.isEmpty()) {
            sequencial = Integer.parseInt(sequencial_str);
        }

        Obra visao_obra = (Obra) obras_cadastradasComboBox.getSelectedItem();
        if (visao_obra == null) {
            return null;
        }

        Empreiteiro visao_empreiteiro = (Empreiteiro) empreiteiros_cadastradosComboBox.getSelectedItem();
        if (visao_empreiteiro == null) {
            return null;
        }

        Contrato.NívelExigência nível_exigência = null;
        if (nivel_exigenciaComboBox.getSelectedItem() != null) {

            nível_exigência = Contrato.NívelExigência.valueOf(nivel_exigenciaComboBox.getSelectedItem().toString());
        } else {
            return null;
        }

        Contrato.TipoContrato tipo_contrato = null;
        if (tipo_contratoButtonGroup.getSelection() != null) {
            tipo_contrato = Contrato.TipoContrato.values()[tipo_contratoButtonGroup.getSelection().getMnemonic()];
        } else {
            return null;
        }

        java.sql.Timestamp data_assinatura = new java.sql.Timestamp(java.util.Calendar.getInstance().getTimeInMillis());

        return new Contrato(sequencial, visao_obra, visao_empreiteiro, nível_exigência, tipo_contrato, data_assinatura);
    }

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private Obra getVisãoObraSelecionada(Contrato contrato) {
        for (int i = 0; i < obras_cadastradasComboBox.getItemCount(); i++) {
            Obra visão = (Obra) (Object) obras_cadastradasComboBox.getItemAt(i);
            if (visão.getId_obra() == contrato.getObra().getId_obra()) {
                return visão;
            }
        }
        return null;
    }

    private Empreiteiro getVisãoEmpreiteiroSelecionado(Contrato contrato) {
        for (int i = 0; i < empreiteiros_cadastradosComboBox.getItemCount(); i++) {
            Empreiteiro visão = (Empreiteiro) (Object) empreiteiros_cadastradosComboBox.getItemAt(i);
            if (visão.getNome().equals(contrato.getEmpreiteiro().getNome())) {
                return visão;
            }
        }
        return null;
    }

    private void selecioneTipoContratoRadioButton(Contrato.TipoContrato tipo) {
        if (tipo != null) {
            if (tipo == Contrato.TipoContrato.empreitada_global) {
                precoUnitarioRadioButton.setSelected(true);
            } else if (tipo == Contrato.TipoContrato.preço_unitário) {
                empreitadaGlobalRadioButton.setSelected(true);
            }
        }
    }

    private void limparCampos() {
        limparCamposButtonActionPerformed(null);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterarButton;
    private javax.swing.JButton consultarButton;
    private javax.swing.JList<String> contratos_cadastradosList;
    private javax.swing.JTextField data_assinaturaTextField;
    private javax.swing.JRadioButton empreitadaGlobalRadioButton;
    private javax.swing.JComboBox<String> empreiteiros_cadastradosComboBox;
    private javax.swing.JButton inserirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton limparCamposButton;
    private javax.swing.JComboBox<String> nivel_exigenciaComboBox;
    private javax.swing.JComboBox<String> obras_cadastradasComboBox;
    private javax.swing.JRadioButton precoUnitarioRadioButton;
    private javax.swing.JButton removerButton;
    private javax.swing.JTextField sequencialTextField;
    private javax.swing.ButtonGroup tipo_contratoButtonGroup;
    // End of variables declaration//GEN-END:variables

}
