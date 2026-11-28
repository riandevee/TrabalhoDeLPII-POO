package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import persistência.BD;

public class Equipamento {

    public enum Status {
        disponível, alocado, manutenção
    };

    private String nome;
    private double valor;
    private double peso;
    private Status status;
    private boolean elétrico;

    public Equipamento(String nome) {
        this.nome = nome;
    }

    public Equipamento(String nome, double valor, double peso, Status status, boolean elétrico) {
        this.nome = nome;
        this.valor = valor;
        this.peso = peso;
        this.status = status;
        this.elétrico = elétrico;
    }

    public Equipamento(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isElétrico() {
        return elétrico;
    }

    public void setElétrico(boolean elétrico) {
        this.elétrico = elétrico;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Equipamento getVisão() {
        return new Equipamento(nome, valor);
    }

    public static Equipamento[] getVisões() {
        String sql = "SELECT Nome FROM equipamentos";
        ArrayList<Equipamento> visões = new ArrayList<>();
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql); ResultSet lista_resultados = comando.executeQuery()) {

            while (lista_resultados.next()) {
                String nome = lista_resultados.getString("Nome");
                Equipamento eq = buscarEquipamento(nome);
                if (eq != null) {
                    visões.add(eq.getVisão());
                }
            }
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new Equipamento[0]);
    }

    public static Equipamento buscarEquipamento(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT * FROM equipamentos WHERE Nome = ?";
        double valor = 0;
        double peso = 0;
        Status status = Status.disponível;
        boolean elétrico = false;
        boolean encontrou = false;

        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, nome);
            try (ResultSet lista_resultados = comando.executeQuery()) {
                if (lista_resultados.next()) {
                    encontrou = true;
                    valor = lista_resultados.getDouble("Valor");
                    peso = lista_resultados.getDouble("Peso");
                    int statusIdx = lista_resultados.getInt("Status");
                    if (statusIdx >= 0 && statusIdx < Status.values().length) {
                        status = Status.values()[statusIdx];
                    }
                    elétrico = lista_resultados.getBoolean("Eletrico");
                }
            }
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return null;
        }

        if (!encontrou) {
            return null;
        }

        sql = "SELECT Capacidade, Voltagem, TipoBetoneira FROM equipamentobetoneira WHERE Nome = ?";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, nome);
            try (ResultSet lista_resultados = comando.executeQuery()) {
                if (lista_resultados.next()) {
                    return new Betoneira(
                            nome, valor, peso, status, elétrico,
                            lista_resultados.getDouble("Capacidade"),
                            lista_resultados.getString("Voltagem"),
                            Betoneira.TipoBetoneira.values()[lista_resultados.getInt("TipoBetoneira")]
                    );
                }
            }
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        sql = "SELECT Aplicacao, Perfuracao FROM equipamentofuradeira WHERE Nome = ?";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, nome);
            try (ResultSet lista_resultados = comando.executeQuery()) {
                if (lista_resultados.next()) {
                    return new Furadeira(
                            nome, valor, peso, status, elétrico,
                            lista_resultados.getString("Aplicacao"),
                            Furadeira.Perfuração.values()[lista_resultados.getInt("Perfuracao")]
                    );
                }
            }
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        // Fallback caso exista um registro base sem especialização no banco
        return new Equipamento(nome, valor, peso, status, elétrico);
    }

    public static String inserirEquipamento(Equipamento equipamento) {
        String sql = "INSERT INTO equipamentos (Nome, Valor, Peso, Status, Eletrico) VALUES (?,?,?,?,?)";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, equipamento.getNome());
            comando.setDouble(2, equipamento.getValor());
            comando.setDouble(3, equipamento.getPeso());
            comando.setInt(4, equipamento.getStatus() != null ? equipamento.getStatus().ordinal() : 0);
            comando.setBoolean(5, equipamento.isElétrico());
            comando.executeUpdate();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Equipamento no BD: " + exceção_sql.getMessage();
        }

        if (equipamento instanceof Betoneira) {
            Betoneira equipamento_betoneira = (Betoneira) equipamento;
            sql = "INSERT INTO equipamentobetoneira (Capacidade, Voltagem, TipoBetoneira, Nome) VALUES (?,?,?,?)";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setDouble(1, equipamento_betoneira.getCapacidade());
                comando.setString(2, equipamento_betoneira.getVoltagem());
                comando.setInt(3, equipamento_betoneira.getTipo_betoneira().ordinal());
                comando.setString(4, equipamento.getNome());
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                excluirRegistroPaiOrfao(equipamento.getNome());
                return "Erro na Inserção da Betoneira no BD: " + exceção_sql.getMessage();
            }
        } else if (equipamento instanceof Furadeira) {
            Furadeira equipamento_furadeira = (Furadeira) equipamento;
            sql = "INSERT INTO equipamentofuradeira (Aplicacao, Perfuracao, Nome) VALUES (?,?,?)";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setString(1, equipamento_furadeira.getAplicação());
                comando.setInt(2, equipamento_furadeira.getPerfuração().ordinal());
                comando.setString(3, equipamento.getNome());
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                excluirRegistroPaiOrfao(equipamento.getNome());
                return "Erro na Inserção da Furadeira no BD: " + exceção_sql.getMessage();
            }
        }
        return null;
    }

    private static void excluirRegistroPaiOrfao(String nome) {
        String sql = "DELETE FROM equipamentos WHERE Nome = ?";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, nome);
            comando.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return nome + " - " + valor;
    }

    public static String alterarEquipamento(Equipamento equipamento) {
        String sql = "UPDATE equipamentos SET Valor=?, Peso=?, Status=?, Eletrico=? WHERE Nome=?";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setDouble(1, equipamento.getValor());
            comando.setDouble(2, equipamento.getPeso());
            comando.setInt(3, equipamento.getStatus() != null ? equipamento.getStatus().ordinal() : 0);
            comando.setBoolean(4, equipamento.isElétrico());
            comando.setString(5, equipamento.getNome());
            comando.executeUpdate();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração do Equipamento no BD: " + exceção_sql.getMessage();
        }

        if (equipamento instanceof Betoneira) {
            Betoneira equipamento_betoneira = (Betoneira) equipamento;
            sql = "UPDATE equipamentobetoneira SET Capacidade = ?, Voltagem = ?, TipoBetoneira = ? WHERE Nome = ?";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setDouble(1, equipamento_betoneira.getCapacidade());
                comando.setString(2, equipamento_betoneira.getVoltagem());
                comando.setInt(3, equipamento_betoneira.getTipo_betoneira().ordinal());
                comando.setString(4, equipamento_betoneira.getNome());
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Alteração da Betoneira no BD: " + exceção_sql.getMessage();
            }
        } else if (equipamento instanceof Furadeira) {
            Furadeira equipamento_furadeira = (Furadeira) equipamento;
            sql = "UPDATE equipamentofuradeira SET Aplicacao = ?, Perfuracao = ? WHERE Nome = ?";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setString(1, equipamento_furadeira.getAplicação());
                comando.setInt(2, equipamento_furadeira.getPerfuração().ordinal());
                comando.setString(3, equipamento_furadeira.getNome());
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Alteração da Furadeira no BD: " + exceção_sql.getMessage();
            }
        }
        return null;
    }

    public static String removerEquipamento(Equipamento equipamento) {
        String nome = equipamento.getNome();

        if (equipamento instanceof Betoneira) {
            String sql = "DELETE FROM equipamentobetoneira WHERE Nome = ?";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setString(1, nome);
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Remoção da Betoneira no BD: " + exceção_sql.getMessage();
            }
        } else if (equipamento instanceof Furadeira) {
            String sql = "DELETE FROM equipamentofuradeira WHERE Nome = ?";
            try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
                comando.setString(1, nome);
                comando.executeUpdate();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na Remoção da Furadeira no BD: " + exceção_sql.getMessage();
            }
        }

        String sql = "DELETE FROM equipamentos WHERE Nome = ?";
        try (PreparedStatement comando = BD.conexão.prepareStatement(sql)) {
            comando.setString(1, nome);
            comando.executeUpdate();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção do equipamento no BD: " + exceção_sql.getMessage();
        }

        return null;
    }

    public String toStringFull() {
        String str = nome + " - elétrico: ";
        if (elétrico) {
            str += "sim";
        } else {
            str += "não";
        }
        return str;
    }
}
