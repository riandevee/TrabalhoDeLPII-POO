package interfaces;

import controles.ControladorCadastroAlocações;
import entidades.Obra;
import entidades.Alocação;
import entidades.Equipamento;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class JanelaCadastroAlocações extends javax.swing.JFrame {

    private ControladorCadastroAlocações controlador;
    private JanelaCadastroObras janela_mae;
    private int id_obra;
    private Equipamento[] equipamentos_cadastrados;
    private DefaultListModel<Alocação> modelo_lista_alocacoes;

    public JanelaCadastroAlocações(ControladorCadastroAlocações controlador, JanelaCadastroObras janela_mae, int id_obra) {
        this.controlador = controlador;
        this.janela_mae = janela_mae;
        this.id_obra = id_obra;
        this.equipamentos_cadastrados = Equipamento.getVisões();

        initComponents();

        if (equipamentos_cadastrados != null) {
            equipamentos_cadastradosComboBox.setModel(new DefaultComboBoxModel<>(equipamentos_cadastrados));
        }

        modelo_lista_alocacoes = new DefaultListModel<>();
        equipamentos_obraList.setModel(modelo_lista_alocacoes);

        atualizarTituloObra();
        atualizarListaEquipamentosObra();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inserirButton = new javax.swing.JButton();
        removerButton = new javax.swing.JButton();
        obraLabel = new javax.swing.JLabel();
        equipamentos_cadastradosLabel = new javax.swing.JLabel();
        equipamento_na_obraLabel = new javax.swing.JLabel();
        equipamentos_cadastradosComboBox = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        equipamentos_obraList = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        inserirButton.setText("Inserir");
        inserirButton.addActionListener(this::inserirButtonActionPerformed);

        removerButton.setText("Remover");
        removerButton.addActionListener(this::removerButtonActionPerformed);

        obraLabel.setText("Obra:");

        equipamentos_cadastradosLabel.setText("Equipamentos Cadastrados");

        equipamento_na_obraLabel.setText("Equipamentos na Obra");

        jScrollPane1.setViewportView(equipamentos_obraList);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(obraLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(100, 100, 100)
                                .addComponent(equipamento_na_obraLabel))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(removerButton, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(inserirButton, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(equipamentos_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 976, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(equipamentos_cadastradosLabel)))
                .addContainerGap(510, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(obraLabel)
                .addGap(36, 36, 36)
                .addComponent(equipamentos_cadastradosLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(equipamentos_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(equipamento_na_obraLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(removerButton)
                    .addComponent(inserirButton))
                .addContainerGap(336, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void atualizarTituloObra() {
        Obra obra = Obra.buscarObra(id_obra);
        if (obra != null) {
            obraLabel.setText("Obra: " + obra.getNome() + " (ID: " + id_obra + ")");
        }
    }

    private void atualizarListaEquipamentosObra() {
        modelo_lista_alocacoes.clear();
        Alocação[] alocacoes = Alocação.buscarEquipamentosObra(id_obra);
        if (alocacoes != null) {
            for (Alocação item : alocacoes) {
                modelo_lista_alocacoes.addElement(item);
            }
        }
    }

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private void informarSucesso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }
    private void inserirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirButtonActionPerformed
        Equipamento visao_eq = (Equipamento) equipamentos_cadastradosComboBox.getSelectedItem();
        String mensagem_erro = null;
        Alocação item = null;

        if (visao_eq != null) {
            Obra obra = Obra.buscarObra(id_obra);
            item = new Alocação(0, obra != null ? obra.getVisão() : null, visao_eq);
            mensagem_erro = controlador.inserirAlocacao(item);
        } else {
            mensagem_erro = "Nenhum equipamento foi selecionado";
        }

        if (mensagem_erro == null) {
            int sequencial = Alocação.ultimoSequencial();
            item.setSequencial(sequencial);
            modelo_lista_alocacoes.addElement(item);
            informarSucesso("Equipamento alocado na obra com sucesso!");
        } else {
            informarErro(mensagem_erro);
        }

    }//GEN-LAST:event_inserirButtonActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        if (janela_mae != null) {
            janela_mae.atualizarListaEquipamentosObra(id_obra);
        }
    }//GEN-LAST:event_formWindowClosed

    private void removerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerButtonActionPerformed
        Alocação item = equipamentos_obraList.getSelectedValue();
        String mensagem_erro = null;

        if (item != null) {
            mensagem_erro = controlador.removerAlocacao(item.getSequencial());
        } else {
            mensagem_erro = "Nenhum equipamento foi selecionado na lista";
        }

        if (mensagem_erro == null) {
            modelo_lista_alocacoes.removeElement(item);
            informarSucesso("Equipamento removido da obra com sucesso!");
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_removerButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel equipamento_na_obraLabel;
    private javax.swing.JComboBox<Equipamento> equipamentos_cadastradosComboBox;
    private javax.swing.JLabel equipamentos_cadastradosLabel;
    private javax.swing.JList<Alocação> equipamentos_obraList;
    private javax.swing.JButton inserirButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel obraLabel;
    private javax.swing.JButton removerButton;
    // End of variables declaration//GEN-END:variables
}
