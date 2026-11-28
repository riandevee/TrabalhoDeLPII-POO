package interfaces;

import javax.swing.JOptionPane;
import controles.ControladorCadastroObras;
import controles.ControladorCadastroEmpreiteiros;
import controles.ControladorCadastroEquipamentos;
import controles.ControladorCadastroContratos;
import persistência.BD;

public class JanelaSistema extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JanelaSistema.class.getName());

    public JanelaSistema() {
        BD.criaConexão();
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        empreiteiroMenu = new javax.swing.JMenu();
        cadastrar_empreiteiroItemMenu = new javax.swing.JMenuItem();
        equipamentoMenu = new javax.swing.JMenu();
        cadastrar_equipamentoItemMenu = new javax.swing.JMenuItem();
        obraMenu = new javax.swing.JMenu();
        cadastrar_obraItemMenu = new javax.swing.JMenuItem();
        contratoMenu = new javax.swing.JMenu();
        cadastrar_contratoItemMenu = new javax.swing.JMenuItem();
        pesquisarContratos = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Alocação de Equipamentos em Obras entre Empreiteiros");
        setPreferredSize(new java.awt.Dimension(400, 300));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                terminarSistema(evt);
            }
        });

        empreiteiroMenu.setText("Empreiteiro");

        cadastrar_empreiteiroItemMenu.setText("Cadastrar");
        cadastrar_empreiteiroItemMenu.addActionListener(this::cadastrarEmpreiteiro);
        empreiteiroMenu.add(cadastrar_empreiteiroItemMenu);

        jMenuBar1.add(empreiteiroMenu);

        equipamentoMenu.setText("Equipamento");

        cadastrar_equipamentoItemMenu.setText("Cadastrar");
        cadastrar_equipamentoItemMenu.addActionListener(this::cadastrarEquipamento);
        equipamentoMenu.add(cadastrar_equipamentoItemMenu);

        jMenuBar1.add(equipamentoMenu);

        obraMenu.setText("Obra");

        cadastrar_obraItemMenu.setText("Cadastrar");
        cadastrar_obraItemMenu.addActionListener(this::cadastrarObra);
        obraMenu.add(cadastrar_obraItemMenu);

        jMenuBar1.add(obraMenu);

        contratoMenu.setText("Contrato");

        cadastrar_contratoItemMenu.setText("Cadastrar");
        cadastrar_contratoItemMenu.addActionListener(this::cadastrarContrato);
        contratoMenu.add(cadastrar_contratoItemMenu);

        pesquisarContratos.setText("Pesquisar");
        pesquisarContratos.addActionListener(this::pesquisarContratosActionPerformed);
        contratoMenu.add(pesquisarContratos);

        jMenuBar1.add(contratoMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1332, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 689, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void terminarSistema(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_terminarSistema
        BD.fechaConexão();
        System.exit(0);
    }//GEN-LAST:event_terminarSistema

    private void informarServiçoIndisponível() {
        JOptionPane.showMessageDialog(this, "Serviço Indisponível", "Informação",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void cadastrarEmpreiteiro(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarEmpreiteiro
        new ControladorCadastroEmpreiteiros();
    }//GEN-LAST:event_cadastrarEmpreiteiro

    private void cadastrarEquipamento(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarEquipamento
        new ControladorCadastroEquipamentos();

    }//GEN-LAST:event_cadastrarEquipamento

    private void cadastrarObra(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarObra
        new ControladorCadastroObras();
    }//GEN-LAST:event_cadastrarObra

    private void cadastrarContrato(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarContrato
        new ControladorCadastroContratos();
    }//GEN-LAST:event_cadastrarContrato

    private void pesquisarContratosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarContratosActionPerformed
        new JanelaPesquisaContratos().setVisible(true);
    }//GEN-LAST:event_pesquisarContratosActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new JanelaSistema().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem cadastrar_contratoItemMenu;
    private javax.swing.JMenuItem cadastrar_empreiteiroItemMenu;
    private javax.swing.JMenuItem cadastrar_equipamentoItemMenu;
    private javax.swing.JMenuItem cadastrar_obraItemMenu;
    private javax.swing.JMenu contratoMenu;
    private javax.swing.JMenu empreiteiroMenu;
    private javax.swing.JMenu equipamentoMenu;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu obraMenu;
    private javax.swing.JMenuItem pesquisarContratos;
    // End of variables declaration//GEN-END:variables
}
