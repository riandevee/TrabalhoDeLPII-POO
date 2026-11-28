package controles;

import entidades.Contrato;
import interfaces.JanelaCadastroContratos;

public class ControladorCadastroContratos {

    public ControladorCadastroContratos() {
        
        new JanelaCadastroContratos(this).setVisible(true);
        
    }

    public String inserirContrato(Contrato contrato) {

        if (!Contrato.existeContrato(contrato.getObra().getId_obra(), contrato.getEmpreiteiro().getNome())) {
            return Contrato.inserirContrato(contrato);
        } else {
            return "Contrato já cadastrado para este Empreiteiro nesta Obra";
        }
    }

    public String alterarContrato(Contrato contrato_informado) {
        Contrato contrato_cadastrado = Contrato.buscarContrato(contrato_informado.getSequencial());

        if ((contrato_informado.getObra().getId_obra() == contrato_cadastrado.getObra().getId_obra())
                && (contrato_informado.getEmpreiteiro().getNome().equals(contrato_cadastrado.getEmpreiteiro().getNome()))) {
            return Contrato.alterarContrato(contrato_informado);
        } else {
            return "Alteração não permitida: a obra e/ou o empreiteiro foram alterados";
        }
    }

    public String removerContrato(int sequencial) {
        if (Contrato.existeContrato(sequencial)) {

            return Contrato.removerContrato(sequencial);
        } else {
            return "Sequencial não corresponde a nenhum Contrato cadastrado";
        }
    }
}
