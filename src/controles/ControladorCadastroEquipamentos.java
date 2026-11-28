package controles;

import entidades.Equipamento;
import interfaces.JanelaCadastroEquipamentos;

public class ControladorCadastroEquipamentos {

    public ControladorCadastroEquipamentos() {
        new JanelaCadastroEquipamentos(this).setVisible(true);
    }

    public String inserirEquipamento(Equipamento equipamento) {
        Equipamento equipamento1 = Equipamento.buscarEquipamento(equipamento.getNome());
        if (equipamento1 == null) {
            return Equipamento.inserirEquipamento(equipamento);
        } else {
            return "Nome de equipamento já cadastrado";
        }
    }

    public String alterarEquipamento(Equipamento equipamento) {
        Equipamento equipamento1 = Equipamento.buscarEquipamento(equipamento.getNome());
        if (equipamento1 != null) {
            return Equipamento.alterarEquipamento(equipamento);
        } else {
            return "Nome de equipamento não cadastrado";
        }
    }

    public String removerEquipamento(String nome) {
        Equipamento equipamento1 = Equipamento.buscarEquipamento(nome);
        if (equipamento1 != null) {
            return Equipamento.removerEquipamento(equipamento1);
        } else {
            return "Nome de equipamento não cadastrado";
        }
    }
}
