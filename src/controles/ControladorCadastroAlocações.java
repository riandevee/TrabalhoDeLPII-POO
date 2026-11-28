package controles;

import entidades.Alocação;
import interfaces.JanelaCadastroObras;
import interfaces.JanelaCadastroAlocações;

public class ControladorCadastroAlocações {

    public ControladorCadastroAlocações(JanelaCadastroObras janela_mae, int id_obra) {
        new JanelaCadastroAlocações(this, janela_mae, id_obra).setVisible(true);
    }

    public String inserirAlocacao(Alocação item) {
        boolean existe = Alocação.existeAlocacao(
                item.getObra().getId_obra(),
                item.getEquipamento().getNome()
        );
        if (!existe) {
            return Alocação.inserirAlocacao(item);
        } else {
            return "Equipamento já cadastrado nesta obra";
        }
    }

    public String removerAlocacao(int sequencial) {
        boolean existe = Alocação.existeAlocacao(sequencial);
        if (existe) {
            return Alocação.removerAlocacao(sequencial);
        } else {
            return "Não existe alocação com este sequencial";
        }
    }
}
