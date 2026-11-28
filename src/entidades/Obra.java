package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;

public class Obra {

    private int id_obra;
    private String nome;
    private int duração;

    public Obra(int id_obra, String nome, int duração) {
        this.id_obra = id_obra;
        this.nome = nome;
        this.duração = duração;
    }

    public Obra(int id_obra, String nome) {
        this.id_obra = id_obra;
        this.nome = nome;
    }

    public Obra(String nome) {
        this.nome = nome;
    }

    public Obra getVisão() {
        return new Obra(id_obra, nome);
    }

    public int getId_obra() {
        return id_obra;
    }

    public void setId_obra(int id_obra) {
        this.id_obra = id_obra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuração() {
        return duração;
    }

    public void setDuração(int duração) {
        this.duração = duração;
    }

    @Override
    public String toString() {
        return "[" + id_obra + "] " + nome;
    }

    public static Obra buscarObra(int id_obra) {
        String sql = "SELECT * FROM obras WHERE id_obra = ?";
        ResultSet rs = null;
        Obra obra = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id_obra);
            rs = comando.executeQuery();
            while (rs.next()) {
                obra = new Obra(id_obra, rs.getString("nome"), rs.getInt("duracao"));
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obra;
    }

    public static String inserirObra(Obra obra) {
        String sql = "INSERT INTO obras (nome, duracao) VALUES (?, ?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, obra.getNome());
            comando.setInt(2, obra.getDuração());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Inserção da Obra no BD";
        }
    }

    public static String alterarObra(Obra obra) {
        String sql = "UPDATE obras SET nome = ?, duracao = ? WHERE id_obra = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, obra.getNome());
            comando.setInt(2, obra.getDuração());
            comando.setInt(3, obra.getId_obra());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Alteração da Obra no BD";
        }
    }

    public static String removerObra(int id_obra) {
        String sql = "DELETE FROM obras WHERE id_obra = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id_obra);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Remoção da Obra no BD";
        }
    }

    public static int ultimoId() {
        String sql = "SELECT MAX(id_obra) FROM obras";
        ResultSet rs = null;
        int id = 0;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            rs = comando.executeQuery();
            while (rs.next()) {
                id = rs.getInt(1);
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }

    public static boolean existeObraMesmosAtributos(Obra obra) {
        String sql = "SELECT COUNT(id_obra) FROM obras WHERE nome = ?";
        ResultSet rs = null;
        int contagem = 0;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, obra.getNome());
            rs = comando.executeQuery();
            while (rs.next()) {
                contagem = rs.getInt(1);
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contagem > 0;
    }

    public static Obra[] getVisões() {
        String sql = "SELECT id_obra, nome FROM obras";
        ResultSet rs = null;
        ArrayList<Obra> visoes = new ArrayList<>();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            rs = comando.executeQuery();
            while (rs.next()) {
                visoes.add(new Obra(rs.getInt("id_obra"), rs.getString("nome")));
            }
            rs.close();
            comando.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return visoes.toArray(new Obra[visoes.size()]);
    }

    public String toStringFull() {
        return "[" + id_obra + "] " + nome + " - duração: " + duração + " meses";
    }

}
