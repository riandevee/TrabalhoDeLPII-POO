package interfaces;

import entidades.Contrato;
import entidades.Empreiteiro;
import entidades.Equipamento;
import java.util.ArrayList;
import java.sql.Timestamp;

public class JanelaPesquisaContratos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaPesquisaContratos.class.getName());
    PainelFiltrosBetoneira filtros_betoneiraPainel;
    PainelFiltrosFuradeira filtros_furadeiraPainel;

    public JanelaPesquisaContratos() {
        initComponents();
        jRadioButton1.setMnemonic('\u0000');
        jRadioButton2.setMnemonic('\u0001');
        jRadioButton3.setMnemonic('\u0002');

        jRadioButton4.setMnemonic('\u0000');
        jRadioButton5.setMnemonic('\u0001');
        nivel_exigenciaComboBox.setModel(new javax.swing.DefaultComboBoxModel(Contrato.NívelExigência.values()));
        filtros_betoneiraPainel = new PainelFiltrosBetoneira();
        filtros_furadeiraPainel = new PainelFiltrosFuradeira();

        filtros_especificos_equipamentoTabbedPane.addTab(
                "Filtros de Betoneiras",
                filtros_betoneiraPainel
        );

        filtros_especificos_equipamentoTabbedPane.addTab(
                "Filtros de Furadeiras",
                filtros_furadeiraPainel
        );

        limparFiltros();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        porte_empreiteiroButtonGroup = new javax.swing.ButtonGroup();
        equipamento_eletricoButtonGroup = new javax.swing.ButtonGroup();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jRadioButton4 = new javax.swing.JRadioButton();
        jRadioButton5 = new javax.swing.JRadioButton();
        jPanel4 = new javax.swing.JPanel();
        todos_equipamentos_obraCheckBox = new javax.swing.JCheckBox();
        filtros_especificos_equipamentoTabbedPane = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        resultadosTextArea = new javax.swing.JTextArea();
        pesquisarButton = new javax.swing.JButton();
        limparFiltrosButton1 = new javax.swing.JButton();
        LimparPesquisaButton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        JLabel = new javax.swing.JLabel();
        nivel_exigenciaComboBox = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        duracao_minima_obraTextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pesquisar Contratos");

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtros de Empreiteiros"));

        jLabel1.setText("Porte do Empreiteiro:");

        porte_empreiteiroButtonGroup.add(jRadioButton1);
        jRadioButton1.setMnemonic('0');
        jRadioButton1.setText("Pequeno");

        porte_empreiteiroButtonGroup.add(jRadioButton2);
        jRadioButton2.setMnemonic('1');
        jRadioButton2.setText("Médio");

        porte_empreiteiroButtonGroup.add(jRadioButton3);
        jRadioButton3.setMnemonic('2');
        jRadioButton3.setText("Grande");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jRadioButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRadioButton3)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel1)
                .addComponent(jRadioButton1)
                .addComponent(jRadioButton2)
                .addComponent(jRadioButton3))
        );

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtros de  Equipamentos"));

        jLabel4.setText("Equipamento Elétrico:");

        equipamento_eletricoButtonGroup.add(jRadioButton4);
        jRadioButton4.setMnemonic('0');
        jRadioButton4.setText("Sim");

        equipamento_eletricoButtonGroup.add(jRadioButton5);
        jRadioButton5.setMnemonic('1');
        jRadioButton5.setText("Não");

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Abrangência dos Filtros"));

        todos_equipamentos_obraCheckBox.setText("Todos os Equipamentos da Obra");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(todos_equipamentos_obraCheckBox)
                .addContainerGap(65, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(todos_equipamentos_obraCheckBox)
                .addGap(0, 12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jRadioButton4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jRadioButton5)))
                .addGap(18, 18, 18)
                .addComponent(filtros_especificos_equipamentoTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(980, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(filtros_especificos_equipamentoTabbedPane)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jRadioButton4)
                    .addComponent(jRadioButton5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Contratos Selecionados"));

        resultadosTextArea.setColumns(20);
        resultadosTextArea.setLineWrap(true);
        resultadosTextArea.setRows(5);
        resultadosTextArea.setWrapStyleWord(true);
        jScrollPane1.setViewportView(resultadosTextArea);

        pesquisarButton.setText("Pesquisar");
        pesquisarButton.addActionListener(this::pesquisarButtonActionPerformed);

        limparFiltrosButton1.setText("Limpar Filtros");
        limparFiltrosButton1.addActionListener(this::limparFiltrosButton1ActionPerformed);

        LimparPesquisaButton.setText("Limpar Pesquisa");
        LimparPesquisaButton.addActionListener(this::LimparPesquisaButtonActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(pesquisarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(limparFiltrosButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LimparPesquisaButton)
                        .addGap(0, 1303, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pesquisarButton)
                    .addComponent(LimparPesquisaButton)
                    .addComponent(limparFiltrosButton1))
                .addContainerGap(77, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtros de Contratos"));

        JLabel.setText("Nível de Exigência:");
        JLabel.setToolTipText("Nível de Exigência:");

        nivel_exigenciaComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Flexível", "Padrão", "Rigorosa" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nivel_exigenciaComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JLabel)
                    .addComponent(nivel_exigenciaComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtros de Obras"));
        jPanel6.setName("Filtros da Obra"); // NOI18N

        duracao_minima_obraTextField.addActionListener(this::duracao_minima_obraTextFieldActionPerformed);

        jLabel3.setText("Duração Mínima (Meses):");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(duracao_minima_obraTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(duracao_minima_obraTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(242, Short.MAX_VALUE))
        );

        jPanel1.getAccessibleContext().setAccessibleName("Filtros de Equipamentos");
        jPanel6.getAccessibleContext().setAccessibleName("Filtros da Obra");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pesquisarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarButtonActionPerformed
        Empreiteiro.Porte porte_empreiteiro = null;
        if (porte_empreiteiroButtonGroup.getSelection() != null) {
            porte_empreiteiro = Empreiteiro.Porte.values()[porte_empreiteiroButtonGroup.getSelection().getMnemonic()];
        }

        int duracao_minima_obra = getDuracaoMinimaObra();
        char equipamento_eletrico = getEquipamentoEletrico();
        boolean todos_equipamentos_obra = todos_equipamentos_obraCheckBox.isSelected();

        entidades.Betoneira.TipoBetoneira tipo_betoneira = null;
        entidades.Furadeira.Perfuração perfuracao = null;

        int indice_aba_selecionada = filtros_especificos_equipamentoTabbedPane.getSelectedIndex();
        if (indice_aba_selecionada == 0) {
            tipo_betoneira = filtros_betoneiraPainel.getSelectedTipoBetoneira();
        } else if (indice_aba_selecionada == 1) {
            perfuracao = filtros_furadeiraPainel.getSelectedPerfuração();
        }

        Contrato.NívelExigência nivel_exigencia = null;
        if (nivel_exigenciaComboBox.getSelectedItem() != null) {
            nivel_exigencia = (Contrato.NívelExigência) nivel_exigenciaComboBox.getSelectedItem();
        }

        ArrayList<Contrato> contratos = Contrato.pesquisarContratos(
                porte_empreiteiro, duracao_minima_obra, equipamento_eletrico,
                todos_equipamentos_obra, tipo_betoneira, perfuracao, nivel_exigencia
        );

        mostrarContratosSelecionados(contratos);

    }//GEN-LAST:event_pesquisarButtonActionPerformed


    private void LimparPesquisaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LimparPesquisaButtonActionPerformed
        resultadosTextArea.setText("");
    }//GEN-LAST:event_LimparPesquisaButtonActionPerformed

    private void limparFiltrosButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limparFiltrosButton1ActionPerformed

        porte_empreiteiroButtonGroup.clearSelection();
        equipamento_eletricoButtonGroup.clearSelection();
        nivel_exigenciaComboBox.setSelectedIndex(-1);
        duracao_minima_obraTextField.setText("");
        todos_equipamentos_obraCheckBox.setSelected(false);
        filtros_betoneiraPainel.limparFiltros();
        filtros_furadeiraPainel.limparFiltros();
    }//GEN-LAST:event_limparFiltrosButton1ActionPerformed

    private int getDuracaoMinimaObra() {
        int duracao_minima = -1;
        String duracao_str = duracao_minima_obraTextField.getText();
        if (!duracao_str.isEmpty()) {
            try {
                duracao_minima = Integer.parseInt(duracao_str);
            } catch (NumberFormatException e) {
                duracao_minima = -1;
            }
        }
        return duracao_minima;
    }

    private char getEquipamentoEletrico() {
        char equipamento_eletrico = 'X';
        if (equipamento_eletricoButtonGroup.getSelection() != null) {
            switch (equipamento_eletricoButtonGroup.getSelection().getMnemonic()) {
                case 0:
                    equipamento_eletrico = 'T';
                    break;
                case 1:
                    equipamento_eletrico = 'F';
            }
        }
        return equipamento_eletrico;
    }

    private void mostrarContratosSelecionados(ArrayList<Contrato> contratos) {
        String separador = "\n--------------------------------------------------"
                + "------------------------------------------------------------\n";
        boolean primeiro_contrato = true;
        for (Contrato contrato : contratos) {
            if (primeiro_contrato) {
                resultadosTextArea.append(contrato.toStringFull());
                primeiro_contrato = false;
            } else {
                resultadosTextArea.append(separador + contrato.toStringFull());
            }
        }
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new JanelaPesquisaContratos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JLabel;
    private javax.swing.JButton LimparPesquisaButton;
    private javax.swing.JTextField duracao_minima_obraTextField;
    private javax.swing.ButtonGroup equipamento_eletricoButtonGroup;
    private javax.swing.JTabbedPane filtros_especificos_equipamentoTabbedPane;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JRadioButton jRadioButton5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton limparFiltrosButton1;
    private javax.swing.JComboBox<String> nivel_exigenciaComboBox;
    private javax.swing.JButton pesquisarButton;
    private javax.swing.ButtonGroup porte_empreiteiroButtonGroup;
    private javax.swing.JTextArea resultadosTextArea;
    private javax.swing.JCheckBox todos_equipamentos_obraCheckBox;
    // End of variables declaration//GEN-END:variables

    private void duracao_minima_obraTextFieldActionPerformed(java.awt.event.ActionEvent evt) {

    }

    private void data_minimaTextFieldActionPerformed(java.awt.event.ActionEvent evt) {

    }

    private void limparFiltros() {
        limparFiltrosButton1ActionPerformed(null);
    }
}
