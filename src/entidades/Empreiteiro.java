package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import persistência.BD;

public class Empreiteiro {

    public enum Porte {
        pequeno, médio, grande
    };
    private Porte porte;
    private boolean segurado;
    private String nome, telefone, email, endereço;

    public Empreiteiro(String nome, String telefone, String email, String endereço, Porte porte, boolean segurado) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereço = endereço;

        this.porte = porte;
        this.segurado = segurado;
    }

    public Porte getPorte() {
        return porte;
    }

    public void setPorte(Porte porte) {
        this.porte = porte;
    }

    public boolean isSegurado() {
        return segurado;
    }

    public void setSegurado(boolean segurado) {
        this.segurado = segurado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereço() {
        return endereço;
    }

    public void setEndereço(String endereço) {
        this.endereço = endereço;
    }

    public Empreiteiro(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public Empreiteiro getVisão() {
        return new Empreiteiro(nome, telefone);
    }

    public static Empreiteiro[] getVisões() {

        String sql = "SELECT Nome, Telefone FROM Empreiteiros";
        ResultSet lista_resultados = null;
        ArrayList<Empreiteiro> visões = new ArrayList();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                String Nome = lista_resultados.getString("Nome");
                String Telefone = lista_resultados.getString("Telefone");
                visões.add(new Empreiteiro(Nome, Telefone));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();

        }
        return visões.toArray(new Empreiteiro[visões.size()]);
    }

    public static Empreiteiro buscarEmpreiteiro(String nome) {
        String sql = "SELECT * FROM Empreiteiros WHERE Nome = ?";
        ResultSet lista_resultados = null;
        Empreiteiro empreiteiro = null;
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                empreiteiro = new Empreiteiro(nome,
                        lista_resultados.getString("Telefone"),
                        lista_resultados.getString("Email"),
                        lista_resultados.getString("Endereco"),
                        Porte.values()[lista_resultados.getInt("Porte")],
                        lista_resultados.getBoolean("Segurado"));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            empreiteiro = null;
        }
        return empreiteiro;
    }

    public static String inserirEmpreiteiro(Empreiteiro empreiteiro) {
        String sql = "INSERT INTO Empreiteiros (Nome, Telefone, Email, Endereco, Porte,"
                + " Segurado) VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, empreiteiro.getNome());
            comando.setString(2, empreiteiro.getTelefone());
            comando.setString(3, empreiteiro.getEmail());
            comando.setString(4, empreiteiro.getEndereço());
            comando.setInt(5, empreiteiro.getPorte().ordinal());
            comando.setBoolean(6, empreiteiro.isSegurado());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Empreiteiro no BD";
        }
    }

    public String toString() {
        return nome + " - " + telefone;
    }

    public static String alterarEmpreiteiro(Empreiteiro empreiteiro) {
        String sql = "UPDATE Empreiteiros SET Telefone=?, Email=?, Endereco=?, Porte=?, Segurado=? WHERE Nome=?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, empreiteiro.getTelefone());
            comando.setString(2, empreiteiro.getEmail());
            comando.setString(3, empreiteiro.getEndereço());
            comando.setInt(4, empreiteiro.getPorte().ordinal());
            comando.setBoolean(5, empreiteiro.isSegurado());
            comando.setString(6, empreiteiro.getNome());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "Erro na Alteração do empreiteiro no BD";
        }
    }

    public static String removerEmpreiteiro(String nome) {
        String sql = "DELETE FROM Empreiteiros WHERE Nome=?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Erro na Remoção do Empreiteiro no BD";
    }

    public String toStringFull() {
        return nome + " - porte: " + porte;
    }
}
