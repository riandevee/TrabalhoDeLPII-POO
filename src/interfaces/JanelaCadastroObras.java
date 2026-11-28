package interfaces;

import controles.ControladorCadastroObras;
import controles.ControladorCadastroAlocações;
import entidades.Obra;
import entidades.Alocação;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class JanelaCadastroObras extends javax.swing.JFrame {

    private ControladorCadastroObras controlador;
    private Obra[] obras_cadastradas;
    private DefaultListModel<Alocação> modelo_equipamentos_obra;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaCadastroObras.class.getName());

    public JanelaCadastroObras(ControladorCadastroObras controlador_enviado) {
        this.controlador = controlador_enviado;
        obras_cadastradas = Obra.getVisões();
        initComponents();
        this.setTitle("Cadastrar Obras");
        if (obras_cadastradas != null) {
            obras_cadastradasComboBox.setModel(new DefaultComboBoxModel<>(obras_cadastradas));
        }

        modelo_equipamentos_obra = new DefaultListModel<>();
        equipamentosList.setModel(modelo_equipamentos_obra);
        limparObra(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        idLabel = new javax.swing.JLabel();
        idTextField = new javax.swing.JTextField();
        nome_da_obraLabel = new javax.swing.JLabel();
        nome_da_obraTextField = new javax.swing.JTextField();
        obras_cadastradasComboBox = new javax.swing.JComboBox<>();
        consulta = new javax.swing.JButton();
        inserir = new javax.swing.JButton();
        alterar = new javax.swing.JButton();
        remover = new javax.swing.JButton();
        limpar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        equipamentosList = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        Equipamentos_da_Obra = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        DuraçãoTextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        idLabel.setText("ID");

        idTextField.setEditable(false);
        idTextField.addActionListener(this::idTextFieldActionPerformed);

        nome_da_obraLabel.setText("Nome da Obra");

        nome_da_obraTextField.addActionListener(this::nome_da_obraTextFieldActionPerformed);

        consulta.setText("Consultar");
        consulta.addActionListener(this::consultarObra);

        inserir.setText("Inserir");
        inserir.addActionListener(this::inserirObra);

        alterar.setText("Alterar");
        alterar.setToolTipText("");
        alterar.addActionListener(this::alterarObra);

        remover.setText("Remover");
        remover.addActionListener(this::removerObra);

        limpar.setText("Limpar");
        limpar.addActionListener(this::limparObra);

        equipamentosList.setVisibleRowCount(4);
        jScrollPane1.setViewportView(equipamentosList);

        jLabel1.setText("Selecione os Equipamentos");

        Equipamentos_da_Obra.setText("Equipamentos da Obra");
        Equipamentos_da_Obra.addActionListener(this::Equipamentos_da_Obra);

        jLabel2.setText("Duração (Meses):");

        DuraçãoTextField.addActionListener(this::DuraçãoTextFieldActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(idLabel)
                            .addComponent(nome_da_obraLabel)
                            .addComponent(idTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nome_da_obraTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(DuraçãoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(Equipamentos_da_Obra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(inserir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(consulta, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(alterar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(remover, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(limpar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(obras_cadastradasComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(868, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(idLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(consulta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(inserir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(alterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(remover)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(limpar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(idTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(nome_da_obraLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nome_da_obraTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(DuraçãoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Equipamentos_da_Obra))
                .addGap(18, 18, 18)
                .addComponent(obras_cadastradasComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(282, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void idTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idTextFieldActionPerformed

    }//GEN-LAST:event_idTextFieldActionPerformed

    private void nome_da_obraTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nome_da_obraTextFieldActionPerformed
    }//GEN-LAST:event_nome_da_obraTextFieldActionPerformed
    public void atualizarListaEquipamentosObra(int id_obra) {
        modelo_equipamentos_obra.clear();
        Alocação[] alocacoes = Alocação.buscarEquipamentosObra(id_obra);
        if (alocacoes != null) {
            for (Alocação item : alocacoes) {
                modelo_equipamentos_obra.addElement(item);
            }
        }
    }
    private void consultarObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarObra
        Obra visao = (Obra) obras_cadastradasComboBox.getSelectedItem();
        Obra obra = null;
        String mensagem_erro = null;
        int id = -1;
        if (visao != null) {
            id = visao.getId_obra();
            obra = Obra.buscarObra(id);
            if (obra == null) {
                mensagem_erro = "Obra não cadastrada";
            }
        } else {
            mensagem_erro = "Nenhuma obra selecionada";
        }

        if (mensagem_erro == null) {
            idTextField.setText(String.valueOf(id));
            nome_da_obraTextField.setText(obra.getNome());
            DuraçãoTextField.setText(String.valueOf(obra.getDuração()));
            atualizarListaEquipamentosObra(id);
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_consultarObra

    private void inserirObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirObra
        Obra obra = obterObraInformada();
        String mensagem_erro = null;
        if (obra != null) {
            mensagem_erro = controlador.inserirObra(obra);
        } else {
            mensagem_erro = "Algum atributo da obra não foi informado.";
        }
        if (mensagem_erro == null) {
            int id = Obra.ultimoId();
            obra.setId_obra(id);
            Obra visao = obra.getVisão();
            obras_cadastradasComboBox.addItem(visao);
            obras_cadastradasComboBox.setSelectedItem(visao);
            idTextField.setText(String.valueOf(id));
            informarSucesso("Obra inserida com sucesso!");
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_inserirObra

    private void alterarObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarObra
        Obra obra = obterObraInformada();
        String mensagem_erro = null;

        if (obra != null) {
            mensagem_erro = controlador.alterarObra(obra);
        } else {
            mensagem_erro = "Algum atributo da obra não foi informado ou identificador inválido";
        }

        if (mensagem_erro == null) {
            Obra visao = (Obra) obras_cadastradasComboBox.getSelectedItem();
            if (visao != null) {
                visao.setNome(obra.getNome());
                obras_cadastradasComboBox.repaint();
            }
            informarSucesso("Obra alterada com sucesso!");
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_alterarObra

    private void removerObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerObra
        Obra visao = (Obra) obras_cadastradasComboBox.getSelectedItem();
        String mensagem_erro = null;
        if (visao != null) {
            mensagem_erro = controlador.removerObra(visao.getId_obra());
        } else {
            mensagem_erro = "Nenhuma obra selecionada";
        }

        if (mensagem_erro == null) {
            obras_cadastradasComboBox.removeItem(visao);
            limparObra(null);
            informarSucesso("Obra removida com sucesso!");
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_removerObra

    private void limparObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparObra
        idTextField.setText("");
        nome_da_obraTextField.setText("");
        DuraçãoTextField.setText("");
        modelo_equipamentos_obra.clear();
    }//GEN-LAST:event_limparObra

    private void Equipamentos_da_Obra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Equipamentos_da_Obra
        String id_str = idTextField.getText();
        int id_obra = 0;
        if (!id_str.isEmpty()) {
            id_obra = Integer.parseInt(id_str);
        }

        if (id_obra > 0) {
            new ControladorCadastroAlocações(this, id_obra);
        } else {
            informarErro("Nenhuma obra selecionada ou cadastrada para alocar equipamentos.");
        }
    }//GEN-LAST:event_Equipamentos_da_Obra

    private void DuraçãoTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DuraçãoTextFieldActionPerformed

    }//GEN-LAST:event_DuraçãoTextFieldActionPerformed

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new JanelaCadastroObras(null).setVisible(true));
    }

private Obra obterObraInformada() {
        String id_str = idTextField.getText();
        int id_obra = 0;
        if (!id_str.isEmpty()) {
            id_obra = Integer.parseInt(id_str);
        }
        String nome = nome_da_obraTextField.getText();
        if (nome.isEmpty()) {
            return null;
        }
        String duracao_str = DuraçãoTextField.getText();
        if (duracao_str.isEmpty()) {
            return null;
        }
        int duracao = 0;
        try {
            duracao = Integer.parseInt(duracao_str);
        } catch (NumberFormatException e) {
            return null;
        }

        return new Obra(id_obra, nome, duracao);
    }

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private void informarSucesso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField DuraçãoTextField;
    private javax.swing.JButton Equipamentos_da_Obra;
    private javax.swing.JButton alterar;
    private javax.swing.JButton consulta;
    private javax.swing.JList<Alocação> equipamentosList;
    private javax.swing.JLabel idLabel;
    private javax.swing.JTextField idTextField;
    private javax.swing.JButton inserir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton limpar;
    private javax.swing.JLabel nome_da_obraLabel;
    private javax.swing.JTextField nome_da_obraTextField;
    private javax.swing.JComboBox<Obra> obras_cadastradasComboBox;
    private javax.swing.JButton remover;
    // End of variables declaration//GEN-END:variables
}
