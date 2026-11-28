package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

public class Alocação {

    private int sequencial;
    private Obra obra;
    private Equipamento equipamento;

    public Alocação(int sequencial, Obra obra, Equipamento equipamento) {
        this.sequencial = sequencial;
        this.obra = obra;
        this.equipamento = equipamento;
    }

    public int getSequencial() {
        return sequencial;
    }

    public void setSequencial(int sequencial) {
        this.sequencial = sequencial;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        this.equipamento = equipamento;
    }

    @Override
    public String toString() {
        return equipamento.toString();
    }

    public static Alocação[] buscarEquipamentosObra(int id_obra) {
        String sql = "SELECT sequencial, nome_equipamento FROM alocacao WHERE id_obra = ?";
        ResultSet rs = null;
        ArrayList<Alocação> visoes = new ArrayList<>();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id_obra);
            rs = comando.executeQuery();
            while (rs.next()) {
                Obra obra = Obra.buscarObra(id_obra);
                Equipamento eq = Equipamento.buscarEquipamento(rs.getString("nome_equipamento"));
                visoes.add(new Alocação(
                        rs.getInt("sequencial"),
                        obra != null ? obra.getVisão() : null,
                        eq
                ));
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return visoes.toArray(new Alocação[visoes.size()]);
    }

    public static boolean existeAlocacao(int id_obra, String nome_equipamento) {
        String sql = "SELECT sequencial FROM alocacao WHERE id_obra = ? AND nome_equipamento = ?";
        ResultSet rs = null;
        boolean existe = false;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id_obra);
            comando.setString(2, nome_equipamento);
            rs = comando.executeQuery();
            while (rs.next()) {
                existe = true;
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return existe;
    }

    public static boolean existeAlocacao(int sequencial) {
        String sql = "SELECT COUNT(sequencial) FROM alocacao WHERE sequencial = ?";
        ResultSet rs = null;
        boolean existe = false;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            rs = comando.executeQuery();
            while (rs.next()) {
                existe = (rs.getInt(1) > 0);
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return existe;
    }

    public static String inserirAlocacao(Alocação item) {
        String sql = "INSERT INTO alocacao (id_obra, nome_equipamento) VALUES (?, ?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, item.getObra().getId_obra());
            comando.setString(2, item.getEquipamento().getNome());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Inserção no BD";
        }
    }

    public static String removerAlocacao(int sequencial) {
        String sql = "DELETE FROM alocacao WHERE sequencial = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Remoção no BD";
        }
    }

    public static int ultimoSequencial() {
        String sql = "SELECT MAX(sequencial) FROM alocacao";
        ResultSet rs = null;
        int sequencial = 0;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            rs = comando.executeQuery();
            while (rs.next()) {
                sequencial = rs.getInt(1);
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sequencial;
    }

}
