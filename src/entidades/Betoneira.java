package entidades;

public class Betoneira extends Equipamento {

    public enum TipoBetoneira {
        hobby, semi_profissional, profissional
    }

    private double capacidade;
    private String voltagem;
    private TipoBetoneira tipo_betoneira;

    public Betoneira(String nome, double capacidade, String voltagem, TipoBetoneira tipo_betoneira) {
        super(nome);
        this.capacidade = capacidade;
        this.voltagem = voltagem;
        this.tipo_betoneira = tipo_betoneira;
    }

    public Betoneira(String nome, double valor, double peso, Status status, boolean elétrico, double capacidade, String voltagem, TipoBetoneira tipo_betoneira) {
        super(nome, valor, peso, status, elétrico);
        this.capacidade = capacidade;
        this.voltagem = voltagem;
        this.tipo_betoneira = tipo_betoneira;
    }

    @Override
    public Betoneira getVisão() {
        return new Betoneira(getNome(), capacidade, voltagem, tipo_betoneira);
    }

    @Override
    public String toString() {
        String str = "[Betoneira] " + getNome() + " --- Tipo: " + tipo_betoneira;

        if (capacidade > 0) {
            str += " - " + capacidade + " Litros (" + voltagem + ")";
        }
        return str;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public String getVoltagem() {
        return voltagem;
    }

    public TipoBetoneira getTipo_betoneira() {
        return tipo_betoneira;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    public void setVoltagem(String voltagem) {
        this.voltagem = voltagem;
    }

    public void setTipo_betoneira(TipoBetoneira tipo_betoneira) {
        this.tipo_betoneira = tipo_betoneira;
    }

    @Override
    public String toStringFull() {
        return "[Betoneira] " + super.toStringFull() + " - tipo: " + tipo_betoneira;
    }

}
