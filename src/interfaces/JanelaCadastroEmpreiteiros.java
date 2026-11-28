package interfaces;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

import controles.ControladorCadastroEmpreiteiros;
import entidades.Empreiteiro;
import entidades.Empreiteiro.Porte;

public class JanelaCadastroEmpreiteiros extends javax.swing.JFrame {

    Empreiteiro[] empreiteiros_cadastrados;

    ControladorCadastroEmpreiteiros controlador;

    public JanelaCadastroEmpreiteiros(ControladorCadastroEmpreiteiros controlador) {
        this.controlador = controlador;
        empreiteiros_cadastrados = Empreiteiro.getVisões();
        initComponents();
        limparCampos(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        porteButtonGroup = new javax.swing.ButtonGroup();
        nomeLabel = new javax.swing.JLabel();
        nomeTextField = new javax.swing.JTextField();
        telefoneLabel = new javax.swing.JLabel();
        telefoneTextField = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        emailTextField = new javax.swing.JTextField();
        endereçoLabel = new javax.swing.JLabel();
        endereçoTextField = new javax.swing.JTextField();
        porteLabel = new javax.swing.JLabel();
        seguradoLabel = new javax.swing.JLabel();
        empreiteiros_cadastradosComboBox = new javax.swing.JComboBox();
        consultar = new javax.swing.JButton();
        inserir = new javax.swing.JButton();
        alterar = new javax.swing.JButton();
        remover = new javax.swing.JButton();
        limpar = new javax.swing.JButton();
        pequenoRadioButton = new javax.swing.JRadioButton();
        medioRadioButton = new javax.swing.JRadioButton();
        grandeRadioButton = new javax.swing.JRadioButton();
        seguradoCheckBox = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastrar Empreiteiros");

        nomeLabel.setText("Nome");

        nomeTextField.setPreferredSize(new java.awt.Dimension(456, 20));

        telefoneLabel.setText("Telefone");

        telefoneTextField.setPreferredSize(new java.awt.Dimension(456, 20));

        emailLabel.setText("Email");

        emailTextField.setToolTipText("");
        emailTextField.setPreferredSize(new java.awt.Dimension(456, 20));

        endereçoLabel.setText("Endereço");

        endereçoTextField.setPreferredSize(new java.awt.Dimension(456, 20));

        porteLabel.setText("Porte");

        seguradoLabel.setText("Segurado");

        empreiteiros_cadastradosComboBox.setMaximumRowCount(8);
        empreiteiros_cadastradosComboBox.setModel(new DefaultComboBoxModel (empreiteiros_cadastrados));

        consultar.setText("Consultar");
        consultar.addActionListener(this::consultarEmpreiteiro);

        inserir.setText("Inserir");
        inserir.addActionListener(this::inserirEmpreiteiro);

        alterar.setText("Alterar");
        alterar.addActionListener(this::alterarEmpreiteiro);

        remover.setText("Remover");
        remover.addActionListener(this::removerEmpreiteiro);

        limpar.setText("Limpar");
        limpar.addActionListener(this::limparCampos);

        porteButtonGroup.add(pequenoRadioButton);
        pequenoRadioButton.setMnemonic('\u0001');
        pequenoRadioButton.setText("Pequeno");
        pequenoRadioButton.addActionListener(this::pequenoRadioButtonActionPerformed);

        porteButtonGroup.add(medioRadioButton);
        medioRadioButton.setMnemonic('\u0002');
        medioRadioButton.setText("Médio");
        medioRadioButton.addActionListener(this::medioRadioButtonActionPerformed);

        porteButtonGroup.add(grandeRadioButton);
        grandeRadioButton.setMnemonic('\u0003');
        grandeRadioButton.setText("Grande");
        grandeRadioButton.addActionListener(this::grandeRadioButtonActionPerformed);

        seguradoCheckBox.setText("Segurado");
        seguradoCheckBox.addActionListener(this::seguradoCheckBoxActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(empreiteiros_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(telefoneLabel)
                            .addComponent(seguradoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(endereçoLabel)
                            .addComponent(emailLabel)
                            .addComponent(porteLabel)
                            .addComponent(telefoneTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nomeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(remover, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(alterar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(inserir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(consultar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pequenoRadioButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(medioRadioButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(grandeRadioButton))
                    .addComponent(seguradoCheckBox)
                    .addComponent(endereçoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(209, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(nomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nomeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(telefoneLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(telefoneTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(emailLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(emailTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(endereçoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(consultar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(inserir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(alterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(remover)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(limpar)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(endereçoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(porteLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pequenoRadioButton)
                    .addComponent(medioRadioButton)
                    .addComponent(grandeRadioButton))
                .addGap(14, 14, 14)
                .addComponent(seguradoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(seguradoCheckBox)
                .addGap(33, 33, 33)
                .addComponent(empreiteiros_cadastradosComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void removerEmpreiteiro(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removerEmpreiteiro
        Empreiteiro visão = (Empreiteiro) empreiteiros_cadastradosComboBox.getSelectedItem();
        if (visão == null) {
            return;
        }
        String mensagem_erro = controlador.removerEmpreiteiro(visão.getNome());
        if (mensagem_erro == null) {
            empreiteiros_cadastradosComboBox.removeItem(visão);
            limparCampos(null);
        } else {
            informarErro(mensagem_erro);
        }

    }//GEN-LAST:event_removerEmpreiteiro

    private void inserirEmpreiteiro(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inserirEmpreiteiro
        Empreiteiro empreiteiro = obterEmpreiteiroInformado();
        String mensagem_erro = null;
        if (empreiteiro != null) {
            mensagem_erro = controlador.inserirEmpreiteiro(empreiteiro);
        } else {
            mensagem_erro = "Algum atributo do empreiteiro não foi informado";
        }
        if (mensagem_erro == null) {
            Empreiteiro visão = empreiteiro.getVisão();
            empreiteiros_cadastradosComboBox.addItem(visão);
            empreiteiros_cadastradosComboBox.setSelectedItem(visão);
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_inserirEmpreiteiro

    private void consultarEmpreiteiro(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultarEmpreiteiro
        Empreiteiro visão = (Empreiteiro) empreiteiros_cadastradosComboBox.getSelectedItem();
        Empreiteiro empreiteiro = null;
        String mensagem_erro = null;

        if (visão != null) {
            empreiteiro = Empreiteiro.buscarEmpreiteiro(visão.getNome());
            if (empreiteiro == null) {
                mensagem_erro = "Empreiteiro não cadastrado";
            }
        } else {
            mensagem_erro = "Nenhum Empreiteiro selecionado";
        }

        if (mensagem_erro == null) {
            nomeTextField.setText(empreiteiro.getNome());
            telefoneTextField.setText(empreiteiro.getTelefone());
            emailTextField.setText(empreiteiro.getEmail());
            endereçoTextField.setText(empreiteiro.getEndereço());
            selecionarPorteRadioButton(empreiteiro.getPorte().ordinal());
            seguradoCheckBox.setSelected(empreiteiro.isSegurado());
        } else {
            informarErro(mensagem_erro);
        }

    }//GEN-LAST:event_consultarEmpreiteiro
    private void selecionarPorteRadioButton(int índice_porte) {
        switch (índice_porte) {
            case 0:
                pequenoRadioButton.setSelected(true);
                break;
            case 1:
                medioRadioButton.setSelected(true);
                break;
            case 2:
                grandeRadioButton.setSelected(true);
                break;
        }
    }
    private void alterarEmpreiteiro(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarEmpreiteiro
        Empreiteiro empreiteiro = obterEmpreiteiroInformado();
        String mensagem_erro = null;
        if (empreiteiro != null) {
            mensagem_erro = controlador.alterarEmpreiteiro(empreiteiro);
        } else {
            mensagem_erro = "Algum atributo do Empreiteiro não foi informado";
        }
        if (mensagem_erro == null) {
            Empreiteiro visão = getVisãoAlterada(empreiteiro.getNome());
            if (visão != null) {
                visão.setTelefone(empreiteiro.getTelefone());
                visão.setPorte(empreiteiro.getPorte());
                empreiteiros_cadastradosComboBox.updateUI();
                empreiteiros_cadastradosComboBox.setSelectedItem(visão);
            }
        } else {
            informarErro(mensagem_erro);
        }
    }//GEN-LAST:event_alterarEmpreiteiro

    private void limparCampos(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparCampos
        nomeTextField.setText("");
        telefoneTextField.setText("");
        emailTextField.setText("");
        endereçoTextField.setText("");
        porteButtonGroup.clearSelection();
        seguradoCheckBox.setSelected(false);
    }//GEN-LAST:event_limparCampos

    private void pequenoRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pequenoRadioButtonActionPerformed

    }//GEN-LAST:event_pequenoRadioButtonActionPerformed

    private void medioRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medioRadioButtonActionPerformed

    }//GEN-LAST:event_medioRadioButtonActionPerformed

    private void grandeRadioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grandeRadioButtonActionPerformed

    }//GEN-LAST:event_grandeRadioButtonActionPerformed

    private void seguradoCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seguradoCheckBoxActionPerformed

    }//GEN-LAST:event_seguradoCheckBoxActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterar;
    private javax.swing.JButton consultar;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTextField;
    private javax.swing.JComboBox empreiteiros_cadastradosComboBox;
    private javax.swing.JLabel endereçoLabel;
    private javax.swing.JTextField endereçoTextField;
    private javax.swing.JRadioButton grandeRadioButton;
    private javax.swing.JButton inserir;
    private javax.swing.JButton limpar;
    private javax.swing.JRadioButton medioRadioButton;
    private javax.swing.JLabel nomeLabel;
    private javax.swing.JTextField nomeTextField;
    private javax.swing.JRadioButton pequenoRadioButton;
    private javax.swing.ButtonGroup porteButtonGroup;
    private javax.swing.JLabel porteLabel;
    private javax.swing.JButton remover;
    private javax.swing.JCheckBox seguradoCheckBox;
    private javax.swing.JLabel seguradoLabel;
    private javax.swing.JLabel telefoneLabel;
    private javax.swing.JTextField telefoneTextField;
    // End of variables declaration//GEN-END:variables

    public static Porte converteStringParaPorte(String porte_str) {
        switch (porte_str) {
            case "P":
                return Porte.pequeno;
            case "M":
                return Porte.médio;
            case "G":
                return Porte.grande;
            default:
                return null;
        }
    }

    private Empreiteiro obterEmpreiteiroInformado() {
        String nome = nomeTextField.getText();
        if (nome.isEmpty()) {
            return null;
        }
        String telefone = telefoneTextField.getText();
        if (telefone.isEmpty()) {
            return null;
        }
        String email = emailTextField.getText();
        if (email.isEmpty()) {
            return null;
        }
        String endereço = endereçoTextField.getText();
        if (endereço.isEmpty()) {
            return null;
        }
        Porte porte = null;
        if (porteButtonGroup.getSelection() != null) {
            porte = Porte.values()[porteButtonGroup.getSelection().getMnemonic() - 1];
        } else {
            return null;
        }

        boolean segurado = seguradoCheckBox.isSelected();

        return new Empreiteiro(nome, telefone, email, endereço, porte, segurado);
    }

    private void informarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private Empreiteiro getVisãoAlterada(String nome) {
        for (int i = 0; i < empreiteiros_cadastradosComboBox.getItemCount(); i++) {
            Empreiteiro visão = (Empreiteiro) empreiteiros_cadastradosComboBox.getItemAt(i);
            if (visão.getNome().equals(nome)) {
                return visão;
            }
        }
        return null;
    }

}
