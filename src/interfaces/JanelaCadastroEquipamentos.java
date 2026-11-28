package interfaces;

import javax.swing.JOptionPane;

import controles.ControladorCadastroEquipamentos;
import entidades.Equipamento;
import entidades.Equipamento.Status;

public class JanelaCadastroEquipamentos extends javax.swing.JFrame {

    ControladorCadastroEquipamentos controlador;
    Equipamento[] equipamentos_cadastrados;
    PainelBetoneira equipamento_betoneiraPainel;
    PainelFuradeira equipamento_furadeiraPainel;

    public JanelaCadastroEquipamentos(ControladorCadastroEquipamentos controlador) {
        this.controlador = controlador;
        equipamentos_cadastrados = Equipamento.getVisões();
        initComponents();

        alocadoRadioButton.setMnemonic('\u0001');
        manutencaoRadioButton.setMnemonic('\u0002');
        this.setTitle("Cadastrar Equipamentos");
        if (equipamentos_cadastrados != null) {
            equipamentos_cadastradosComboBox.setModel(new javax.swing.DefaultComboBoxModel(equipamentos_cadastrados));
        }
        equipamento_betoneiraPainel = new PainelBetoneira();
        equipamento_furadeiraPainel = new PainelFuradeira();
        especializacao_equipamentoTabbedPane.addTab("Equipamento Betoneira", equipamento_betoneiraPainel);
        especializacao_equipamentoTabbedPane.addTab("Equipamento Furadeira", equipamento_furadeiraPainel);
        limparCampos(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        statusButtonGroup = new javax.swing.ButtonGroup();
        nomeTextField = new javax.swing.JTextField();
        nomeLabel = new javax.swing.JLabel();
        valorLabel = new javax.swing.JLabel();
        valorTextField = new javax.swing.JTextField();
        pesoLabel = new javax.swing.JLabel();
        pesoTextField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        elétricoLabel = new javax.swing.JLabel();
        equipamentos_cadastradosComboBox = new javax.swing.JComboBox();
        consulta = new javax.swing.JButton();
        inserir = new javax.swing.JButton();
        alterar = new javax.swing.JButton();
        remover = new javax.swing.JButton();
        limpar = new javax.swing.JButton();
        disponivelRadioButton = new javax.swing.JRadioButton();
        alocadoRadioButton = new javax.swing.JRadioButton();
        manutencaoRadioButton = new javax.swing.JRadioButton();
        eletricoCheckBox = new javax.swing.JCheckBox();
        especializacao_equipamentoTabbedPane = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        nomeLabel.setText("Nome");

        valorLabel.setText("Valor");

        pesoLabel.setText("Peso");

        statusLabel.setText("Status");

        elétricoLabel.setText("Elétrico");

        consulta.setText("Consultar");
        consulta.addActionListener(this::consultarEquipamento);

        inserir.setText("Inserir");
        inserir.addActionListener(this::inserirEquipamento);

        alterar.setText("Alterar");
        alterar.addActionListener(this::alterarEquipamento);

        remover.setText("Remover");
        remover.addActionListener(this::removerEquipamento);

        limpar.setText("Limpar");
        limpar.addActionListener(this::limparCampos);

        statusButtonGroup.add(disponivelRadioButton);
        disponivelRadioButton.setText("Disponivel");
        disponivelRadioButton.addActionListener(this::disponivelRadioButtonActionPerformed);

        statusButtonGroup.add(alocadoRadioButton);
        alocadoRadioButton.setMnemonic('\u0001');
        alocadoRadioButton.setText("Alocado");

        statusButtonGroup.add(manutencaoRadioButton);
        manutencaoRadioButton.setMnemonic('\u0002');
        manutencaoRadioButton.setText("Manutenção");

        eletricoCheckBox.setText("Elétrico");
        eletricoCheckBox.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        eletricoCheckBox.addActionListener(this::eletricoCheckBoxActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(valorTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 332, Short.MAX_VALUE)
                                .addGap(129, 129, 129))
                            .addComponent(nomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(valorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pesoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nomeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 134, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(consulta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(inserir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(alterar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(remover, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(525, 525, 525))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(elétricoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(pesoTextField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(statusLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 67, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(disponivelRadioButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(alocadoRadioButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(manutencaoRadioButton))
                            .addComponent(equipamentos_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 1013, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(eletricoCheckBox)
                            .addComponent(especializacao_equipamentoTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nomeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(valorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(valorTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pesoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(consulta)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(inserir)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(alterar)
                                .addGap(38, 38, 38))
                            .addComponent(remover))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(limpar)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pesoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(statusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(disponivelRadioButton)
                    .addComponent(alocadoRadioButton)
                    .addComponent(manutencaoRadioButton))
                .addGap(17, 17, 17)
                .addComponent(elétricoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(eletricoCheckBox)
                .addGap(18, 18, 18)
                .addComponent(equipamentos_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(especializacao_equipamentoTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(102, Short.MAX_VALUE))
        );

        especializacao_equipamentoTabbedPane.getAccessibleContext().setAccessibleName("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void consultarEquipamento(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarEquipamento
        Equipamento visão = (Equipamento) equipamentos_cadastradosComboBox.getSelectedItem();
        Equipamento equipamento = null;
        String mensagem_erro = null;

        if (visão != null) {
            equipamento = Equipamento.buscarEquipamento(visão.getNome());
            if (equipamento == null) {
                mensagem_erro = "Equipamento não cadastrado";
            }
        } else {
            mensagem_erro = "Nenhum Equipamento selecionado";
        }

        if (mensagem_erro == null) {
            nomeTextField.setText(equipamento.getNome());
            valorTextField.setText(Double.toString(equipamento.getValor()));
            pesoTextField.setText(Double.toString(equipamento.getPeso()));
            selecionarStatusRadioButton(equipamento.getStatus().ordinal());
            eletricoCheckBox.setSelected(equipamento.isElétrico());

            if (equipamento instanceof entidades.Betoneira) {
                especializacao_equipamentoTabbedPane.setSelectedIndex(0);
                entidades.Betoneira betoneira = (entidades.Betoneira) equipamento;
                equipamento_betoneiraPainel.setCapacidade(Double.toString(betoneira.getCapacidade()));
                equipamento_betoneiraPainel.setVoltagem(betoneira.getVoltagem());
                equipamento_betoneiraPainel.setTipoBetoneira(betoneira.getTipo_betoneira());
            } else if (equipamento instanceof entidades.Furadeira) {
                especializacao_equipamentoTabbedPane.setSelectedIndex(1);
                entidades.Furadeira furadeira = (entidades.Furadeira) equipamento;
                equipamento_furadeiraPainel.setAplicação(furadeira.getAplicação());
                equipamento_furadeiraPainel.setSelectedPerfuração(furadeira.getPerfuração());
            }
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_consultarEquipamento
    private void selecionarStatusRadioButton(int índice_status) {
        switch (índice_status) {
            case 0:
                disponivelRadioButton.setSelected(true);
                break;
            case 1:
                alocadoRadioButton.setSelected(true);
                break;
            case 2:
                manutencaoRadioButton.setSelected(true);
                break;
        }
    }
    private void inserirEquipamento(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirEquipamento
        Equipamento equipamento = obterEquipamentoInformado();
        String mensagem_erro = null;
        if (equipamento != null) {
            mensagem_erro = controlador.inserirEquipamento(equipamento);
        } else {
            mensagem_erro = "Algum atributo do equipamento não foi informado";
        }
        if (mensagem_erro == null) {
            Equipamento visão = equipamento.getVisão();
            equipamentos_cadastradosComboBox.addItem(visão);
            equipamentos_cadastradosComboBox.setSelectedItem(visão);
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_inserirEquipamento

    private void alterarEquipamento(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarEquipamento
        Equipamento equipamento = obterEquipamentoInformado();
        String mensagem_erro = null;

        if (equipamento != null) {
            mensagem_erro = controlador.alterarEquipamento(equipamento);
        } else {
            mensagem_erro = "Algum atributo do equipamento não foi informado";
        }

        if (mensagem_erro == null) {

            Equipamento visão = (Equipamento) equipamentos_cadastradosComboBox.getSelectedItem();

            if (visão != null) {

                visão.setStatus(equipamento.getStatus());

                if (equipamento instanceof entidades.Betoneira) {

                    entidades.Betoneira equip_betoneira = (entidades.Betoneira) equipamento;
                    entidades.Betoneira visão_betoneira = (entidades.Betoneira) visão;

                    visão_betoneira.setTipo_betoneira(equip_betoneira.getTipo_betoneira());

                } else if (equipamento instanceof entidades.Furadeira) {

                    entidades.Furadeira equip_furadeira = (entidades.Furadeira) equipamento;
                    entidades.Furadeira visão_furadeira = (entidades.Furadeira) visão;

                    visão_furadeira.setAplicação(equip_furadeira.getAplicação());
                    visão_furadeira.setPerfuração(equip_furadeira.getPerfuração());
                }

                equipamentos_cadastradosComboBox.updateUI();
            }
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_alterarEquipamento

    private void removerEquipamento(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerEquipamento
        Equipamento visão = (Equipamento) equipamentos_cadastradosComboBox.getSelectedItem();
        String mensagem_erro = null;
        if (visão != null) {
            mensagem_erro = controlador.removerEquipamento(visão.getNome());
        } else {
            mensagem_erro = "Nenhum Equipamento selecionado";
        }
        if (mensagem_erro == null) {
            equipamentos_cadastradosComboBox.removeItem(visão);
            limparCampos(null);
        } else {
            informarErro(mensagem_erro);
        }


    }//GEN-LAST:event_removerEquipamento

    private void limparCampos(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCampos
        nomeTextField.setText("");
        valorTextField.setText("");
        pesoTextField.setText("");
        statusButtonGroup.clearSelection();
        eletricoCheckBox.setSelected(false);
        equipamento_betoneiraPainel.limparCampos();
        equipamento_furadeiraPainel.limparCampos();
    }//GEN-LAST:event_limparCampos

    private void disponivelRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_disponivelRadioButtonActionPerformed

    }//GEN-LAST:event_disponivelRadioButtonActionPerformed

    private void eletricoCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eletricoCheckBoxActionPerformed

    }//GEN-LAST:event_eletricoCheckBoxActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton alocadoRadioButton;
    private javax.swing.JButton alterar;
    private javax.swing.JButton consulta;
    private javax.swing.JRadioButton disponivelRadioButton;
    private javax.swing.JCheckBox eletricoCheckBox;
    private javax.swing.JLabel elétricoLabel;
    private javax.swing.JComboBox equipamentos_cadastradosComboBox;
    private javax.swing.JTabbedPane especializacao_equipamentoTabbedPane;
    private javax.swing.JButton inserir;
    private javax.swing.JButton limpar;
    private javax.swing.JRadioButton manutencaoRadioButton;
    private javax.swing.JLabel nomeLabel;
    private javax.swing.JTextField nomeTextField;
    private javax.swing.JLabel pesoLabel;
    private javax.swing.JTextField pesoTextField;
    private javax.swing.JButton remover;
    private javax.swing.ButtonGroup statusButtonGroup;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel valorLabel;
    private javax.swing.JTextField valorTextField;
    // End of variables declaration//GEN-END:variables

    private Equipamento obterEquipamentoInformado() {
        String nome = nomeTextField.getText();
        if (nome.isEmpty()) {
            return null;
        }
        String valor_str = valorTextField.getText();
        if (valor_str.isEmpty()) {
            return null;
        }
        double valor;
        try {
            valor = Double.parseDouble(valor_str);
        } catch (NumberFormatException e) {
            return null;
        }
        String peso_str = pesoTextField.getText();
        if (peso_str.isEmpty()) {
            return null;
        }
        double peso;
        try {
            peso = Double.parseDouble(peso_str);
        } catch (NumberFormatException e) {
            return null;
        }
        Status status = null;
        if (statusButtonGroup.getSelection() != null) {
            status = Status.values()[statusButtonGroup.getSelection().getMnemonic()];
        } else {
            return null;
        }
        boolean elétrico = eletricoCheckBox.isSelected();
        Equipamento equipamento = null;
        int índice_aba_selecionada = especializacao_equipamentoTabbedPane.getSelectedIndex();
        switch (índice_aba_selecionada) {
            case 0:
                String capacidade_str = equipamento_betoneiraPainel.getCapacidade();
                if (capacidade_str == null || capacidade_str.isEmpty()) {
                    return null;
                }

                double capacidade;
                try {
                    capacidade = Double.parseDouble(capacidade_str);

                } catch (NumberFormatException e) {
                    return null;
                }
                String voltagem = equipamento_betoneiraPainel.getVoltagem();
                if (voltagem == null || voltagem.isEmpty()) {
                    return null;
                }
                entidades.Betoneira.TipoBetoneira tipo = equipamento_betoneiraPainel.getTipoBetoneira();
                if (tipo == null) {
                    return null;
                }
                equipamento = new entidades.Betoneira(nome, valor, peso, status, elétrico, capacidade, voltagem, tipo);
                break;
            case 1:
                String aplicação = equipamento_furadeiraPainel.getAplicação();
                if (aplicação == null) {
                    return null;
                }
                entidades.Furadeira.Perfuração perfuração = equipamento_furadeiraPainel.getSelectedPerfuração();
                if (perfuração == null) {
                    return null;
                }

                equipamento = new entidades.Furadeira(nome, valor, peso, status, elétrico, aplicação, perfuração);
        }
        return equipamento;
    }

    public static Status converteStringParaStatus(String status_str) {
        switch (status_str) {
            case "D":
                return Status.disponível;
            case "A":
                return Status.alocado;
            case "M":
                return Status.manutenção;
            default:
                return null;
        }
    }

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private Equipamento getVisãoAlterada(String nome) {
        for (Equipamento visão : equipamentos_cadastrados) {
            if (visão.getNome().equals(nome)) {
                return visão;
            }
        }
        return null;
    }

}
