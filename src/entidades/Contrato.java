package entidades;

import persistência.BD;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.ArrayList;

public class Contrato {

    public enum NívelExigência {
        flexível, padrão, rigorosa
    };

    public enum TipoContrato {
        empreitada_global, preço_unitário
    };

    public Contrato(int sequencial, Obra obra, Empreiteiro empreiteiro) {
        this.sequencial = sequencial;
        this.obra = obra;
        this.empreiteiro = empreiteiro;
    }

    public Contrato(int sequencial, Obra obra, Empreiteiro empreiteiro, NívelExigência nível_exigência, TipoContrato tipo_contrato, Timestamp data_assinatura) {
        this.sequencial = sequencial;
        this.obra = obra;
        this.empreiteiro = empreiteiro;
        this.nível_exigência = nível_exigência;
        this.tipo_contrato = tipo_contrato;
        this.data_assinatura = data_assinatura;
    }

    public static Contrato[] getVisões() {
        String sql = "SELECT Sequencial, EmpreiteiroId, ObraId FROM Contratos";
        ResultSet lista_resultados = null;
        ArrayList<Contrato> visões = new ArrayList<>();
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                visões.add(new Contrato(lista_resultados.getInt("Sequencial"),
                        Obra.buscarObra(lista_resultados.getInt("ObraId")).getVisão(),
                        Empreiteiro.buscarEmpreiteiro(lista_resultados.getString("EmpreiteiroId")).getVisão()));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return visões.toArray(new Contrato[visões.size()]);
    }

    public static boolean existeContrato(int chave_obra, String chave_empreiteiro) {
        String sql = "SELECT Sequencial FROM Contrato WHERE ObraId = ? AND Empreiteiro = ?";
        java.sql.ResultSet lista_resultados = null;
        boolean existe = false;
        try {
            java.sql.PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);
            comando.setInt(1, chave_obra);
            comando.setString(2, chave_empreiteiro);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                existe = true;
            }
            lista_resultados.close();
            comando.close();
        } catch (java.sql.SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return existe;
    }

    public static String inserirContrato(Contrato contrato) {
        String sql = "INSERT INTO Contratos (ObraId, EmpreiteiroId, NívelExigência," + " TipoContrato, DataAssinatura)" + " VALUES (?,?,?,?,?)";
        try {
            java.sql.PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);
            comando.setInt(1, contrato.getObra().getId_obra());
            comando.setString(2, contrato.getEmpreiteiro().getNome());
            comando.setInt(3, contrato.getNível_exigência().ordinal());
            int índice_tipo_contrato = -1;
            if (contrato.getTipo_contrato() != null) {
                índice_tipo_contrato = contrato.getTipo_contrato().ordinal();
            }
            comando.setInt(4, índice_tipo_contrato);
            comando.setTimestamp(5, contrato.getData_assinatura());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (java.sql.SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Contrato no Banco de dados!";
        }

    }

    public static String alterarContrato(Contrato contrato) {
        String sql = "UPDATE Contratos SET NívelExigência = ?, TipoContrato = ? WHERE Sequencial = ?";
        try {
            java.sql.PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);

            comando.setInt(1, contrato.getNível_exigência().ordinal());

            int índice_tipo_contrato = -1;
            if (contrato.getTipo_contrato() != null) {
                índice_tipo_contrato = contrato.getTipo_contrato().ordinal();
            }
            comando.setInt(2, índice_tipo_contrato);

            comando.setInt(3, contrato.getSequencial());

            comando.executeUpdate();
            comando.close();
            return null;
        } catch (java.sql.SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração do Contrato no BD";
        }
    }

    public static Contrato buscarContrato(int sequencial) {
        String sql = "SELECT * FROM Contratos WHERE Sequencial = ?";
        ResultSet lista_resultados = null;
        Contrato contrato = null;
        try {
            PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                TipoContrato tipo_contrato = null;
                if (lista_resultados.getInt("TipoContrato") > -1) {
                    tipo_contrato = TipoContrato.values()[lista_resultados.getInt("TipoContrato")];
                }

                contrato = new Contrato(sequencial,
                        Obra.buscarObra(lista_resultados.getInt("ObraId")),
                        Empreiteiro.buscarEmpreiteiro(lista_resultados.getString("EmpreiteiroId")),
                        NívelExigência.values()[lista_resultados.getInt("NívelExigência")],
                        tipo_contrato,
                        lista_resultados.getTimestamp("DataAssinatura"));
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            contrato = null;
        }
        return contrato;
    }

    public static boolean existeContrato(int sequencial) {
        String sql = "SELECT Sequencial FROM Contratos WHERE ObraId = ? AND EmpreiteiroId = ?";

        ResultSet lista_resultados = null;
        boolean existe = false;
        try {
            PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                existe = true;
            }
            lista_resultados.close();
            comando.close();

        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return existe;
    }

    public static String formatarDataHora(String data_hora_bd) {
        String[] data_hora = data_hora_bd.split(" ");
        String[] ano_mês_dia = data_hora[0].split("-");
        String[] hora_minuto_resto = data_hora[1].split(":");
        String data_hora_formatada = ano_mês_dia[2] + "/" + ano_mês_dia[1] + "/" + ano_mês_dia[0]
                + " " + hora_minuto_resto[0] + ":" + hora_minuto_resto[1] + "hs";
        return data_hora_formatada;
    }
    private int sequencial;
    private Obra obra;
    private Empreiteiro empreiteiro;
    private NívelExigência nível_exigência;
    private TipoContrato tipo_contrato;
    private Timestamp data_assinatura;

    public int getSequencial() {
        return sequencial;
    }

    public Obra getObra() {
        return obra;
    }

    public Empreiteiro getEmpreiteiro() {
        return empreiteiro;
    }

    public NívelExigência getNível_exigência() {
        return nível_exigência;
    }

    public TipoContrato getTipo_contrato() {
        return tipo_contrato;
    }

    public Timestamp getData_assinatura() {
        return data_assinatura;
    }

    public void setSequencial(int sequencial) {
        this.sequencial = sequencial;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public void setEmpreiteiro(Empreiteiro empreiteiro) {
        this.empreiteiro = empreiteiro;
    }

    public void setNível_exigência(NívelExigência nível_exigência) {
        this.nível_exigência = nível_exigência;
    }

    public void setTipo_contrato(TipoContrato tipo_contrato) {
        this.tipo_contrato = tipo_contrato;
    }

    public void setData_assinatura(Timestamp data_assinatura) {
        this.data_assinatura = data_assinatura;
    }

    public static ArrayList<Contrato> pesquisarContratos(
            Empreiteiro.Porte porte_empreiteiro,
            int duracao_minima_obra,
            char equipamento_eletrico,
            boolean todos_equipamentos_obra,
            Betoneira.TipoBetoneira tipo_betoneira,
            Furadeira.Perfuração perfuracao,
            NívelExigência nivel_exigencia) {

        String sql = "SELECT Emp.Nome, Emp.Porte, O.Id_obra, O.Nome, C.Sequencial, C.NívelExigência"
                + " FROM Empreiteiros Emp, Obras O, Contratos C"
                + " WHERE C.EmpreiteiroId = Emp.Nome AND C.ObraId = O.Id_obra";

        if (porte_empreiteiro != null) {
            sql += " AND Emp.Porte = ?";
        }
        if (duracao_minima_obra > -1) {
            sql += " AND O.duracao >= ?";
        }
        if (nivel_exigencia != null) {
            sql += " AND C.NívelExigência = ?";
        }

        sql += " ORDER BY C.Sequencial";

        ResultSet lista_resultados = null;
        ArrayList<Contrato> contratos_selecionados = new ArrayList<>();
        int index = 0;
        int id_obra = -1;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);

            if (porte_empreiteiro != null) {
                comando.setInt(++index, porte_empreiteiro.ordinal());
            }
            if (duracao_minima_obra > -1) {
                comando.setInt(++index, duracao_minima_obra);
            }
            if (nivel_exigencia != null) {
                comando.setInt(++index, nivel_exigencia.ordinal());
            }
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                Contrato contrato_pesquisado = Contrato.buscarContrato(lista_resultados.getInt(5));
                id_obra = lista_resultados.getInt(3);

                if (!equipamentosObraAtendemFiltros(id_obra, equipamento_eletrico, todos_equipamentos_obra, tipo_betoneira, perfuracao)) {
                    continue;
                }

                contratos_selecionados.add(contrato_pesquisado);
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return contratos_selecionados;
    }

    public String toStringFull() {
        String str = "Contrato " + sequencial + " - ";
        if (tipo_contrato != null) {
            switch (tipo_contrato) {
                case empreitada_global:
                    str += "Empreitada Global - ";
                    break;
                case preço_unitário:
                    str += "Preço Unitário - ";
            }
        }
        str += "exigência: " + nível_exigência + " - assinado em "
                + formatarDataHora(data_assinatura.toString());
        str += "\n      Empreiteiro: " + empreiteiro.toStringFull();
        str += "\n      Obra: " + obra.toStringFull();
        Alocação[] alocações = Alocação.buscarEquipamentosObra(obra.getId_obra());
        for (Alocação alocação : alocações) {
            str += "\n            -- " + alocação.getEquipamento().toStringFull();
        }
        return str;
    }

    private static boolean equipamentosObraAtendemFiltros(int id_obra, char equipamento_eletrico, boolean todos_equipamentos_obra, Betoneira.TipoBetoneira tipo_betoneira, Furadeira.Perfuração perfuracao) {

        Alocação[] alocacoes = Alocação.buscarEquipamentosObra(id_obra);
        if (alocacoes.length == 0) {
            return (equipamento_eletrico == 'X' && tipo_betoneira == null && perfuracao == null);
        }
        int total_equip_nao_atendem_filtros = 0;

        for (Alocação alocacao : alocacoes) {
            Equipamento eq = alocacao.getEquipamento();
            String nome_equipamento = eq.getNome();

            if (((equipamento_eletrico == 'T') && !eq.isElétrico())
                    || ((equipamento_eletrico == 'F') && eq.isElétrico())
                    || !isOkPesquisaEmEquipamentoBetoneira(nome_equipamento, tipo_betoneira)
                    || !isOkPesquisaEmEquipamentoFuradeira(nome_equipamento, perfuracao)) {

                total_equip_nao_atendem_filtros++;
                if (todos_equipamentos_obra) {
                    return false;
                }
            }
        }

        if (total_equip_nao_atendem_filtros == 0) {
            return true;
        }

        if ((todos_equipamentos_obra) || (total_equip_nao_atendem_filtros == alocacoes.length)) {
            return false;
        }

        return true;
    }

    private static boolean isOkPesquisaEmEquipamentoBetoneira(String nome_equipamento, Betoneira.TipoBetoneira tipo_betoneira) {
        if (tipo_betoneira == null) {
            return true;
        }

        boolean pesquisa_ok = false;

        String sql = "SELECT * FROM equipamentobetoneira WHERE Nome = ? AND TipoBetoneira = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome_equipamento);
            comando.setInt(2, tipo_betoneira.ordinal());

            ResultSet lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                pesquisa_ok = true;
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return pesquisa_ok;
    }

    private static boolean isOkPesquisaEmEquipamentoFuradeira(String nome_equipamento, Furadeira.Perfuração perfuracao) {
        if (perfuracao == null) {
            return true;
        }

        boolean pesquisa_ok = false;

        String sql = "SELECT * FROM equipamentofuradeira WHERE Nome = ? AND Perfuracao = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, nome_equipamento);
            comando.setInt(2, perfuracao.ordinal());

            ResultSet lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                pesquisa_ok = true;
            }
            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }
        return pesquisa_ok;
    }

    public Contrato getVisão() {
        return new Contrato(sequencial, obra, empreiteiro);
    }

    public static int ultimoSequencial() {
        String sql = "SELECT MAX(Sequencial) FROM Contratos";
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

    public static String removerContrato(int sequencial) {
        String sql = "DELETE FROM Contratos WHERE Sequencial = ?";
        try {
            java.sql.PreparedStatement comando = persistência.BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (java.sql.SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção do Contrato no BD";
        }
    }

    @Override
    public String toString() {

        return "[" + this.sequencial + "] " + this.empreiteiro.getNome() + " - Obra ID: " + this.obra.getId_obra();
    }
}
