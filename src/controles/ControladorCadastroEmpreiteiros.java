package controles;

import interfaces.JanelaCadastroEmpreiteiros;
import entidades.Empreiteiro;

public class ControladorCadastroEmpreiteiros {

    public ControladorCadastroEmpreiteiros() {
        new JanelaCadastroEmpreiteiros(this).setVisible(true);
    }

    public String inserirEmpreiteiro(Empreiteiro empreiteiro) {
        Empreiteiro empreiteiro1 = Empreiteiro.buscarEmpreiteiro(empreiteiro.getNome());
        if (empreiteiro1 == null) {
            return Empreiteiro.inserirEmpreiteiro(empreiteiro);
        } else {
            return "Nome de empreiteiro já cadastrado";
        }
    }

    public String alterarEmpreiteiro(Empreiteiro empreiteiro) {
        Empreiteiro empreiteiro1 = Empreiteiro.buscarEmpreiteiro(empreiteiro.getNome());
        if (empreiteiro1 != null) {
            return Empreiteiro.alterarEmpreiteiro(empreiteiro);
        } else {
            return "Nome de empreiteiro não cadastrado";
        }
    }

    public String removerEmpreiteiro(String nome) {
        Empreiteiro empreiteiro1 = Empreiteiro.buscarEmpreiteiro(nome);
        if (empreiteiro1 != null) {
            return Empreiteiro.removerEmpreiteiro(nome);
        } else {
            return "Nome de empreiteiro não cadastrado";
        }
    }
}
