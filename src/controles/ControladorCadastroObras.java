package controles;

import interfaces.JanelaCadastroObras;
import entidades.Obra;

public class ControladorCadastroObras {

    public ControladorCadastroObras() {
        new JanelaCadastroObras(this).setVisible(true);
    }

    public String inserirObra(Obra obra) {
        if (!Obra.existeObraMesmosAtributos(obra)) {
            return Obra.inserirObra(obra);
        } else {
            return "Já existe uma obra com os mesmos atributos";
        }
    }

    public String alterarObra(Obra obra) {
        Obra obraExistente = Obra.buscarObra(obra.getId_obra());
        if (obraExistente != null) {
            return Obra.alterarObra(obra);
        } else {
            return "ID de obra não cadastrado";
        }
    }

    public String removerObra(int id_obra) {
        Obra obraExistente = Obra.buscarObra(id_obra);
        if (obraExistente != null) {
            return Obra.removerObra(id_obra);
        } else {
            return "ID de obra não cadastrado";
        }
    }
}
