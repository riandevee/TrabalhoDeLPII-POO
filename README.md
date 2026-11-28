<div align="center">

# TrabalhoDeLPII - POO

## 🏗️ Alocação de Equipamentos em Obras entre Empreiteiros

**Sistema desktop em Java para controlar empreiteiros, equipamentos, obras e contratos, com pesquisa combinando filtros de várias entidades.**

![Java](https://img.shields.io/badge/Java-Swing-ED8B00?logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-IDE-1B6AC6?logo=apachenetbeanside&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-PreparedStatement-555555)
![Status](https://img.shields.io/badge/status-entregue-success)

</div>

---

## 📌 Sobre o projeto

Uma construtora precisa saber **quais equipamentos estão em cada obra**, **qual empreiteiro assinou cada contrato** e encontrar rapidamente contratos que atendem a certos critérios. Por exemplo: *"contratos de empreiteiros de grande porte, em obras com duração de pelo menos 18 meses, em que todas as betoneiras são profissionais"*.

Este sistema resolve isso com:

- **cadastros completos (CRUD)** de empreiteiros, equipamentos, obras e contratos;
- **herança** de equipamentos (Betoneira e Furadeira), com formulários em abas;
- **relacionamento muitos-para-muitos** entre obras e equipamentos (alocação);
- uma **pesquisa avançada** que combina filtros de **6 entidades diferentes** e permite escolher se o filtro vale para **pelo menos um** equipamento da obra ou para **todos**.

> Projeto da disciplina **Linguagem de Programação II**, do curso de **Sistemas de Informação (FACET/UFGD)**, desenvolvido em etapas incrementais (Entregas 1 → 4).

---

## ✨ Destaques técnicos

| Tema | O que foi aplicado |
|---|---|
| **Orientação a Objetos** | Herança (`Equipamento` → `Betoneira`, `Furadeira`), **polimorfismo** com sobrescrita de `toString()` e `toStringFull()`, encapsulamento e `enum` para domínios fechados |
| **Arquitetura em camadas** | `interfaces` (telas) → `controles` (regras de negócio) → `entidades` (modelo + acesso a dados) → `persistência` (conexão) |
| **Banco de dados relacional** | Modelagem com chaves estrangeiras, tabelas de subclasse, tabela associativa n:n e `ON DELETE CASCADE` |
| **Segurança no SQL** | Todas as consultas usam **`PreparedStatement`** com parâmetros (`?`), o que evita SQL Injection |
| **Consultas dinâmicas** | O SQL da pesquisa é montado **conforme os filtros informados**, com parâmetros numerados de forma incremental |
| **Lógica de filtragem** | Semântica **"existe ∃" ou "para todo ∀"** sobre os equipamentos de cada obra, controlada por um checkbox |
| **Interface gráfica** | Java Swing com `JTabbedPane`, `JComboBox` ligado a `enum`, grupos de `JRadioButton`, `JCheckBox`, `JList` e `JTextArea` |
| **Build** | Maven (`pom.xml`) com o driver `mysql-connector-java` |

---

## 🔎 A pesquisa de contratos

Cada entidade tem um filtro, e eles podem ser combinados:

| Entidade | Filtro | Componente |
|---|---|---|
| Empreiteiro | Porte (pequeno, médio, grande) | botões de rádio |
| Obra | Duração mínima em meses | campo de texto |
| Equipamento | Elétrico (sim/não) | botões de rádio |
| Betoneira | Tipo (hobby, semi-profissional, profissional) | botões de rádio, na aba |
| Furadeira | Perfuração (Metal, Madeira, Alvenaria) | botões de rádio, na aba |
| Contrato | Nível de exigência | `JComboBox` ligado ao `enum` |

**Abrangência dos filtros de equipamento.** Uma obra tem vários equipamentos. O checkbox *"Todos os Equipamentos da Obra"* define a regra:

- ☐ **desmarcado**: o contrato aparece se **pelo menos um** equipamento da obra atende ao filtro;
- ☑ **marcado**: o contrato só aparece se **todos** os equipamentos atendem.

Exemplo de resultado:

```text
Contrato 2 - Preço Unitário - exigência: padrão - assinado em 24/11/2026 20:17hs
      Empreiteiro: MRV Engenharia e Participações S.A. - porte: grande
      Obra: [3] Revitalização da Região Portuária - Rio de Janeiro (RJ) - duração: 18 meses
            -- [Betoneira] Betoneira CSM Rental 130 Litros - elétrico: sim - tipo: hobby
            -- [Betoneira] Betoneira Menegotti Prime 400 Litros - elétrico: não - tipo: profissional
```

Com o filtro *Betoneira = profissional*, esse contrato **aparece** com a flag desmarcada, porque uma das betoneiras é profissional. Com a flag marcada ele **não aparece**, porque a outra é hobby.

<details>
<summary><b>Como a consulta é montada (trecho de <code>Contrato.pesquisarContratos</code>)</b></summary>

```java
String sql = "SELECT Emp.Nome, Emp.Porte, O.Id_obra, O.Nome, C.Sequencial, C.NívelExigência"
     + " FROM Empreiteiros Emp, Obras O, Contratos C"
     + " WHERE C.EmpreiteiroId = Emp.Nome AND C.ObraId = O.Id_obra";
if (porte_empreiteiro != null)  sql += " AND Emp.Porte = ?";
if (duracao_minima_obra > -1)   sql += " AND O.duracao >= ?";
if (nivel_exigencia != null)    sql += " AND C.NívelExigência = ?";
sql += " ORDER BY C.Sequencial";
// ... os parâmetros são preenchidos na mesma ordem com comando.setInt(++index, ...)
// e os filtros dos equipamentos (superclasse e subclasses) são avaliados por obra,
// respeitando a regra "pelo menos um" ou "todos".
```
</details>

---

## 🗂️ Modelo de dados

```mermaid
erDiagram
    EMPREITEIROS ||--o{ CONTRATOS : assina
    OBRAS        ||--o{ CONTRATOS : "é contratada em"
    OBRAS        ||--o{ ALOCACAO  : recebe
    EQUIPAMENTOS ||--o{ ALOCACAO  : "é alocado em"
    EQUIPAMENTOS ||--o| EQUIPAMENTOBETONEIRA : "é uma"
    EQUIPAMENTOS ||--o| EQUIPAMENTOFURADEIRA : "é uma"

    EMPREITEIROS {
        varchar Nome PK
        varchar Telefone
        varchar Email
        varchar Endereco
        int Porte
        bit Segurado
    }
    EQUIPAMENTOS {
        varchar Nome PK
        double Valor
        double Peso
        int Status
        bit Eletrico
    }
    EQUIPAMENTOBETONEIRA {
        varchar Nome FK
        double Capacidade
        varchar Voltagem
        int TipoBetoneira
    }
    EQUIPAMENTOFURADEIRA {
        varchar Nome FK
        int Perfuracao
        varchar Aplicacao
    }
    OBRAS {
        int id_obra PK
        varchar nome
        int duracao
    }
    ALOCACAO {
        int sequencial PK
        int id_obra FK
        varchar nome_equipamento FK
    }
    CONTRATOS {
        int Sequencial PK
        varchar EmpreiteiroId FK
        int ObraId FK
        int NivelExigencia
        int TipoContrato
        timestamp DataAssinatura
    }
```

**Relacionamentos (especificação):**
- **Sem referências:** Empreiteiro, Equipamento
- **Relacionamento múltiplo:** Obra [n:n] Equipamento (Alocação)
- **Associação:** Contrato [Obra, Empreiteiro]
- **Herança:** Equipamento [Betoneira, Furadeira]

---

## 🏛️ Arquitetura

```mermaid
flowchart LR
    UI["interfaces<br/>(Janelas Swing)"] --> CTRL["controles<br/>(ControladorCadastro...)"]
    CTRL --> ENT["entidades<br/>(modelo + SQL)"]
    UI -. pesquisa .-> ENT
    ENT --> BD["persistência<br/>(BD – JDBC)"]
    BD --> DB[("MySQL<br/>banco")]
```

- **`interfaces`**: telas de cadastro, a janela de pesquisa e os painéis das abas de cada subclasse.
- **`controles`**: validam as regras antes de gravar. Por exemplo, verificam se a chave já existe e não deixam alterar a obra ou o empreiteiro de um contrato já cadastrado.
- **`entidades`**: classes do domínio, com métodos estáticos de acesso ao banco (inserir, buscar, alterar, remover e pesquisar).
- **`persistência`**: abre e fecha a conexão JDBC.

---

## 📁 Estrutura do repositório

A organização é a mesma do pacote de entrega da Etapa 4:

```
├── sql/
│   └── banco.sql                  # script que cria o banco e as tabelas
├── src/
│   ├── controles/                 # ControladorCadastro*.java
│   ├── entidades/                 # Empreiteiro, Equipamento, Betoneira, Furadeira, Obra, Contrato, Alocação
│   ├── interfaces/                # JanelaSistema, JanelaCadastro*, JanelaPesquisaContratos, Painéis (+ .form do NetBeans)
│   └── persistência/              # BD.java
├── xml/
│   ├── pom.xml
│   └── nbactions.xml
├── espec.pdf                      # especificação do projeto
├── fontes.pdf                     # código-fonte documentado
├── saída.pdf                      # prints da execução de cada funcionalidade
└── entregas/                      # pacotes .zip entregues em cada etapa
```

---

## 🚀 Como executar

**Pré-requisitos:** JDK, Maven, MySQL 8 e, de preferência, o Apache NetBeans.

1. **Crie o banco de dados** (o script recria todas as tabelas vazias):
   ```bash
   mysql -u root -p < sql/banco.sql
   ```
2. **Configure a conexão** em `src/persistência/BD.java`: URL `jdbc:mysql://localhost/banco`, usuário e senha do seu MySQL.
3. **Monte o projeto Maven no NetBeans:** crie um projeto Java com Maven, copie `xml/pom.xml` e `xml/nbactions.xml` para a raiz dele e coloque os pacotes de `src/` dentro de `src/main/java/`. Use um JDK compatível com o `maven.compiler.release` do `pom.xml`.
4. **Execute** com *Run Project*. A classe principal é `interfaces.JanelaSistema`.

**Ordem sugerida de uso:** Empreiteiros → Equipamentos → Obras e alocações → Contratos → Pesquisa.

---

## 📦 Entregas

O projeto foi construído em etapas. Os pacotes entregues estão em [`entregas/`](entregas/):

| Etapa | Conteúdo | Pacote |
|---|---|---|
| 1 | Especificação do projeto e cadastro das entidades sem referências (Empreiteiro e Equipamento) com MySQL | [`LPII - Etapa 1 - Rian Ruela Ribeiro.zip`](entregas/LPII%20-%20Etapa%201%20-%20Rian%20Ruela%20Ribeiro.zip) |
| 2 | Cadastro de Obras e relacionamento n:n entre obras e equipamentos (Alocação), com janela de ligação | [`LPII - Etapa 2 - Rian Ruela Ribeiro.zip`](entregas/LPII%20-%20Etapa%202%20-%20Rian%20Ruela%20Ribeiro.zip) |
| 4 | Herança com abas, relacionamento n:n, associação e pesquisa com filtros de várias entidades | [`LPII - Etapa 4 - Rian Ruela Ribeiro.zip`](entregas/LPII%20-%20Etapa%204%20-%20Rian%20Ruela%20Ribeiro.zip) |

---

## 🧠 O que eu aprendi

- Traduzir uma especificação (entidades, relacionamentos e enumerados) em **classes Java e tabelas relacionais**.
- Mapear **herança** para o banco, com uma tabela por subclasse ligada à superclasse.
- Implementar **relacionamentos n:n** com tabela associativa e uma janela de ligação.
- Construir **consultas parametrizadas e dinâmicas** com JDBC.
- Planejar uma **massa de dados de teste** em que cada filtro produz um resultado diferente, para demonstrar que a pesquisa funciona.

---

## 👤 Autor

**Rian Ruela Ribeiro**
Estudante de Sistemas de Informação, FACET/UFGD (Dourados, MS)

<!-- Adicione seus links: -->
<!-- [LinkedIn](https://www.linkedin.com/in/SEU-USUARIO) · [GitHub](https://github.com/riandevee) -->

---

## 📝 Nota

**7,2**
