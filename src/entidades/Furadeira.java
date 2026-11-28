package entidades;

public class Furadeira extends Equipamento {

    public enum Perfuração {
        Metal, Madeira, Alvenaria
    }

    private Perfuração perfuração;
    private String aplicação;

    public Furadeira(String nome, double valor, double peso, Status status, boolean elétrico, String aplicação, Perfuração perfuração) {
        super(nome, valor, peso, status, elétrico);
        this.aplicação = aplicação;
        this.perfuração = perfuração;
    }

    public Furadeira(String nome, String aplicação, Perfuração perfuração) {
        super(nome);
        this.aplicação = aplicação;
        this.perfuração = perfuração;
    }

    @Override
    public Furadeira getVisão() {
        return new Furadeira(getNome(), aplicação, perfuração);
    }

    @Override
    public String toString() {
        String str = "[Furadeira] " + getNome();
        if (aplicação != null && !aplicação.isEmpty()) {
            str += " - Aplicação: " + aplicação + " (" + perfuração + ")";
        }
        return str;
    }

    public String getAplicação() {
        return aplicação;
    }

    public Perfuração getPerfuração() {
        return perfuração;
    }

    public void setAplicação(String aplicação) {
        this.aplicação = aplicação;
    }

    public void setPerfuração(Perfuração perfuração) {
        this.perfuração = perfuração;
    }

    @Override
    public String toStringFull() {
        return "[Furadeira] " + super.toStringFull() + " - perfuração: " + perfuração;
    }

}
