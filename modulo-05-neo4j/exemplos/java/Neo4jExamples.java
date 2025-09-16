/**
 * Exemplos Práticos Neo4j com Java
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Neo4j usando Java
 */

import org.neo4j.driver.*;
import org.neo4j.driver.types.Node;
import org.neo4j.driver.types.Relationship;
import org.neo4j.driver.types.Path;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class Neo4jExamples {
    private Driver driver;
    private Session session;

    /**
     * Conectar ao Neo4j
     */
    public void conectar() {
        try {
            // Configuração da conexão
            driver = GraphDatabase.driver(
                "bolt://localhost:7687",
                AuthTokens.basic("neo4j", "password")
            );
            
            session = driver.session();
            System.out.println("✅ Conectado ao Neo4j com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao conectar ao Neo4j: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Exemplo 1: Criar Nós e Relacionamentos Básicos
     */
    public void exemplo1_NosERelacionamentos() {
        System.out.println("\n📊 === EXEMPLO 1: NÓS E RELACIONAMENTOS ===\n");

        try {
            // Criar nós de usuários
            session.run("CREATE (u1:Usuario {id: $id1, nome: $nome1, email: $email1, idade: $idade1, " +
                       "dataCadastro: datetime(), ativo: true})",
                       Map.of("id1", "user001", "nome1", "João Silva", "email1", "joao@email.com", "idade1", 30));

            session.run("CREATE (u2:Usuario {id: $id2, nome: $nome2, email: $email2, idade: $idade2, " +
                       "dataCadastro: datetime(), ativo: true})",
                       Map.of("id2", "user002", "nome2", "Maria Santos", "email2", "maria@email.com", "idade2", 28));

            session.run("CREATE (u3:Usuario {id: $id3, nome: $nome3, email: $email3, idade: $idade3, " +
                       "dataCadastro: datetime(), ativo: true})",
                       Map.of("id3", "user003", "nome3", "Pedro Costa", "email3", "pedro@email.com", "idade3", 35));

            // Criar nós de produtos
            session.run("CREATE (p1:Produto {id: $id1, nome: $nome1, preco: $preco1, categoria: $cat1, " +
                       "tags: $tags1, especificacoes: $spec1})",
                       Map.of("id1", "prod001", "nome1", "Smartphone XYZ", "preco1", 1299.99,
                              "cat1", "Eletrônicos", "tags1", Arrays.asList("smartphone", "android", "camera"),
                              "spec1", Map.of("tela", "6.1 polegadas", "memoria", "128GB", "ram", "8GB")));

            session.run("CREATE (p2:Produto {id: $id2, nome: $nome2, preco: $preco2, categoria: $cat2, " +
                       "tags: $tags2, especificacoes: $spec2})",
                       Map.of("id2", "prod002", "nome2", "Notebook Gamer", "preco2", 2999.99,
                              "cat2", "Informática", "tags2", Arrays.asList("notebook", "gamer", "performance"),
                              "spec2", Map.of("processador", "Intel i7", "memoria_ram", "16GB", "placa_video", "RTX 3060")));

            // Criar relacionamentos
            session.run("MATCH (u1:Usuario {id: 'user001'}), (u2:Usuario {id: 'user002'}) " +
                       "CREATE (u1)-[:AMIGO {desde: date(), proximidade: 0.8}]->(u2)");

            session.run("MATCH (u1:Usuario {id: 'user001'}), (u3:Usuario {id: 'user003'}) " +
                       "CREATE (u1)-[:AMIGO {desde: date(), proximidade: 0.6}]->(u3)");

            session.run("MATCH (u2:Usuario {id: 'user002'}), (u3:Usuario {id: 'user003'}) " +
                       "CREATE (u2)-[:AMIGO {desde: date(), proximidade: 0.9}]->(u3)");

            // Relacionamentos de compra
            session.run("MATCH (u:Usuario {id: 'user001'}), (p:Produto {id: 'prod001'}) " +
                       "CREATE (u)-[:COMPROU {data: datetime(), quantidade: 1, valor: 1299.99}]->(p)");

            session.run("MATCH (u:Usuario {id: 'user002'}), (p:Produto {id: 'prod002'}) " +
                       "CREATE (u)-[:COMPROU {data: datetime(), quantidade: 1, valor: 2999.99}]->(p)");

            System.out.println("✅ Nós e relacionamentos criados com sucesso!");

        } catch (Exception e) {
            System.err.println("❌ Erro ao criar nós e relacionamentos: " + e.getMessage());
        }
    }

    /**
     * Exemplo 2: Consultas Cypher Básicas
     */
    public void exemplo2_ConsultasCypher() {
        System.out.println("\n🔍 === EXEMPLO 2: CONSULTAS CYPHER ===\n");

        try {
            // Consulta simples - buscar todos os usuários
            Result resultado = session.run("MATCH (u:Usuario) RETURN u.id, u.nome, u.email, u.idade");
            System.out.println("👥 Usuários cadastrados:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 " (" + record.get("u.email").asString() + 
                                 ") - " + record.get("u.idade").asInt() + " anos");
            }

            // Consulta com filtros
            resultado = session.run("MATCH (u:Usuario) WHERE u.idade > $idade " +
                                   "RETURN u.nome, u.idade ORDER BY u.idade DESC",
                                   Map.of("idade", 29));
            System.out.println("\n🎂 Usuários com mais de 29 anos:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 " (" + record.get("u.idade").asInt() + " anos)");
            }

            // Consulta com relacionamentos
            resultado = session.run("MATCH (u1:Usuario)-[r:AMIGO]->(u2:Usuario) " +
                                   "RETURN u1.nome, u2.nome, r.proximidade");
            System.out.println("\n👫 Relacionamentos de amizade:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u1.nome").asString() + 
                                 " é amigo de " + record.get("u2.nome").asString() + 
                                 " (proximidade: " + record.get("r.proximidade").asDouble() + ")");
            }

            // Consulta com agregação
            resultado = session.run("MATCH (u:Usuario)-[:COMPROU]->(p:Produto) " +
                                   "RETURN u.nome, count(p) as totalCompras, sum(p.preco) as valorTotal");
            System.out.println("\n🛒 Compras por usuário:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 ": " + record.get("totalCompras").asInt() + 
                                 " compras, R$ " + record.get("valorTotal").asDouble());
            }

        } catch (Exception e) {
            System.err.println("❌ Erro nas consultas: " + e.getMessage());
        }
    }

    /**
     * Exemplo 3: Algoritmos de Grafos
     */
    public void exemplo3_AlgoritmosGrafos() {
        System.out.println("\n🧮 === EXEMPLO 3: ALGORITMOS DE GRAFOS ===\n");

        try {
            // Caminho mais curto
            Result resultado = session.run(
                "MATCH (u1:Usuario {id: 'user001'}), (u3:Usuario {id: 'user003'}) " +
                "MATCH path = shortestPath((u1)-[*]-(u3)) " +
                "RETURN path, length(path) as distancia"
            );

            System.out.println("🛤️ Caminho mais curto entre usuários:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                Path path = record.get("path").asPath();
                int distancia = record.get("distancia").asInt();
                System.out.println("  - Distância: " + distancia + " relacionamentos");
                
                // Mostrar nós do caminho
                for (Node node : path.nodes()) {
                    System.out.println("    Nó: " + node.get("nome").asString() + 
                                     " (" + node.labels().iterator().next() + ")");
                }
            }

            // Centralidade de grau (grau de entrada)
            resultado = session.run(
                "MATCH (u:Usuario) " +
                "OPTIONAL MATCH (u)<-[r:AMIGO]-() " +
                "RETURN u.nome, count(r) as grauEntrada " +
                "ORDER BY grauEntrada DESC"
            );

            System.out.println("\n📊 Centralidade de grau (popularidade):");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 ": " + record.get("grauEntrada").asInt() + " amigos");
            }

            // Componentes conectados
            resultado = session.run(
                "CALL gds.wcc.stream('grafo_usuarios') " +
                "YIELD nodeId, componentId " +
                "RETURN componentId, collect(gds.util.asNode(nodeId).nome) as usuarios " +
                "ORDER BY size(usuarios) DESC"
            );

            System.out.println("\n🔗 Componentes conectados:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                List<String> usuarios = record.get("usuarios").asList(Value::asString);
                System.out.println("  - Componente " + record.get("componentId").asLong() + 
                                 ": " + usuarios);
            }

        } catch (Exception e) {
            System.err.println("❌ Erro nos algoritmos de grafos: " + e.getMessage());
        }
    }

    /**
     * Exemplo 4: Tipos de Dados Neo4j
     */
    public void exemplo4_TiposDados() {
        System.out.println("\n📋 === EXEMPLO 4: TIPOS DE DADOS NEO4J ===\n");

        try {
            // Criar nó com diferentes tipos de dados
            session.run("CREATE (p:Pessoa { " +
                       "id: $id, " +                    // String
                       "idade: $idade, " +              // Integer
                       "altura: $altura, " +            // Float
                       "ativo: $ativo, " +              // Boolean
                       "dataNascimento: date($dataNasc), " + // Date
                       "horaNascimento: time($horaNasc), " + // Time
                       "dataHoraCadastro: datetime(), " +    // DateTime
                       "duracaoExperiencia: duration($duracao), " + // Duration
                       "localizacao: point($localizacao), " +       // Point
                       "tags: $tags, " +                // List<String>
                       "preferencias: $preferencias, " + // Map<String, Object>
                       "pontuacao: $pontuacao " +       // List<Number>
                       "})",
                       Map.of(
                           "id", "pessoa001",
                           "idade", 30,
                           "altura", 1.75,
                           "ativo", true,
                           "dataNasc", "1993-05-15",
                           "horaNasc", "14:30:00",
                           "duracao", "P2Y3M4DT5H6M7S", // 2 anos, 3 meses, 4 dias, 5 horas, 6 minutos, 7 segundos
                           "localizacao", Map.of("longitude", -46.6333, "latitude", -23.5505),
                           "tags", Arrays.asList("desenvolvedor", "rust", "nosql"),
                           "preferencias", Map.of("idioma", "pt-BR", "tema", "escuro", "notificacoes", true),
                           "pontuacao", Arrays.asList(85, 92, 78, 96)
                       ));

            // Consultar dados com diferentes tipos
            Result resultado = session.run(
                "MATCH (p:Pessoa {id: 'pessoa001'}) " +
                "RETURN p.id, p.idade, p.altura, p.ativo, " +
                "p.dataNascimento, p.horaNascimento, p.dataHoraCadastro, " +
                "p.duracaoExperiencia, p.localizacao, p.tags, " +
                "p.preferencias, p.pontuacao"
            );

            System.out.println("👤 Dados da pessoa com diferentes tipos:");
            if (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - ID: " + record.get("p.id").asString());
                System.out.println("  - Idade: " + record.get("p.idade").asInt() + " anos");
                System.out.println("  - Altura: " + record.get("p.altura").asDouble() + "m");
                System.out.println("  - Ativo: " + record.get("p.ativo").asBoolean());
                System.out.println("  - Data de Nascimento: " + record.get("p.dataNascimento"));
                System.out.println("  - Hora de Nascimento: " + record.get("p.horaNascimento"));
                System.out.println("  - Data/Hora Cadastro: " + record.get("p.dataHoraCadastro"));
                System.out.println("  - Duração Experiência: " + record.get("p.duracaoExperiencia"));
                System.out.println("  - Localização: " + record.get("p.localizacao"));
                System.out.println("  - Tags: " + record.get("p.tags").asList(Value::asString));
                System.out.println("  - Preferências: " + record.get("p.preferencias").asMap(Value::asString));
                System.out.println("  - Pontuação: " + record.get("p.pontuacao").asList(Value::asLong));
            }

        } catch (Exception e) {
            System.err.println("❌ Erro com tipos de dados: " + e.getMessage());
        }
    }

    /**
     * Exemplo 5: Transações
     */
    public void exemplo5_Transacoes() {
        System.out.println("\n🔒 === EXEMPLO 5: TRANSAÇÕES ===\n");

        try {
            // Transação com rollback automático em caso de erro
            session.writeTransaction(tx -> {
                // Criar usuário
                Result resultado = tx.run(
                    "CREATE (u:Usuario {id: $id, nome: $nome, email: $email}) " +
                    "RETURN u.id",
                    Map.of("id", "user004", "nome", "Ana Silva", "email", "ana@email.com")
                );

                String userId = resultado.single().get("u.id").asString();
                System.out.println("✅ Usuário criado na transação: " + userId);

                // Criar produto
                resultado = tx.run(
                    "CREATE (p:Produto {id: $id, nome: $nome, preco: $preco}) " +
                    "RETURN p.id",
                    Map.of("id", "prod003", "nome", "Tablet Pro", "preco", 899.99)
                );

                String produtoId = resultado.single().get("p.id").asString();
                System.out.println("✅ Produto criado na transação: " + produtoId);

                // Criar relacionamento de compra
                tx.run(
                    "MATCH (u:Usuario {id: $userId}), (p:Produto {id: $produtoId}) " +
                    "CREATE (u)-[:COMPROU {data: datetime(), valor: p.preco}]->(p)",
                    Map.of("userId", userId, "produtoId", produtoId)
                );

                System.out.println("✅ Relacionamento criado na transação");

                return null; // Retorno obrigatório para transações
            });

            System.out.println("✅ Transação concluída com sucesso!");

        } catch (Exception e) {
            System.err.println("❌ Erro na transação: " + e.getMessage());
        }
    }

    /**
     * Exemplo 6: Índices e Constraints
     */
    public void exemplo6_IndicesConstraints() {
        System.out.println("\n⚡ === EXEMPLO 6: ÍNDICES E CONSTRAINTS ===\n");

        try {
            // Criar índice único
            session.run("CREATE CONSTRAINT usuario_id_unique IF NOT EXISTS " +
                       "FOR (u:Usuario) REQUIRE u.id IS UNIQUE");

            session.run("CREATE CONSTRAINT produto_id_unique IF NOT EXISTS " +
                       "FOR (p:Produto) REQUIRE p.id IS UNIQUE");

            // Criar índices para performance
            session.run("CREATE INDEX usuario_nome_index IF NOT EXISTS " +
                       "FOR (u:Usuario) ON (u.nome)");

            session.run("CREATE INDEX produto_categoria_index IF NOT EXISTS " +
                       "FOR (p:Produto) ON (p.categoria)");

            // Criar índice composto
            session.run("CREATE INDEX usuario_email_ativo_index IF NOT EXISTS " +
                       "FOR (u:Usuario) ON (u.email, u.ativo)");

            // Criar índice de texto completo
            session.run("CREATE FULLTEXT INDEX produto_nome_descricao_index IF NOT EXISTS " +
                       "FOR (p:Produto) ON EACH [p.nome, p.descricao]");

            System.out.println("✅ Índices e constraints criados com sucesso!");

            // Consultar informações dos índices
            Result resultado = session.run("SHOW INDEXES");
            System.out.println("\n📋 Índices existentes:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("name").asString() + 
                                 " (" + record.get("state").asString() + ")");
            }

        } catch (Exception e) {
            System.err.println("❌ Erro com índices e constraints: " + e.getMessage());
        }
    }

    /**
     * Exemplo 7: Procedures e Functions
     */
    public void exemplo7_ProceduresFunctions() {
        System.out.println("\n🔧 === EXEMPLO 7: PROCEDURES E FUNCTIONS ===\n");

        try {
            // Usar procedure de estatísticas
            Result resultado = session.run("CALL db.stats.retrieve('GRAPH COUNTS')");
            System.out.println("📊 Estatísticas do banco:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("section").asString() + ": " + 
                                 record.get("data").asMap());
            }

            // Usar procedure de schema
            resultado = session.run("CALL db.schema.visualization()");
            System.out.println("\n🏗️ Schema do banco:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.toString());
            }

            // Usar function de string
            resultado = session.run(
                "MATCH (u:Usuario) " +
                "RETURN u.nome, upper(u.nome) as nome_maiusculo, " +
                "left(u.email, 3) as prefixo_email"
            );
            System.out.println("\n🔤 Funções de string:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 " → " + record.get("nome_maiusculo").asString() + 
                                 " | Prefixo email: " + record.get("prefixo_email").asString());
            }

        } catch (Exception e) {
            System.err.println("❌ Erro com procedures e functions: " + e.getMessage());
        }
    }

    /**
     * Exemplo 8: Import/Export de Dados
     */
    public void exemplo8_ImportExport() {
        System.out.println("\n📥 === EXEMPLO 8: IMPORT/EXPORT DE DADOS ===\n");

        try {
            // Exportar dados para CSV (simulado)
            Result resultado = session.run(
                "MATCH (u:Usuario) " +
                "RETURN u.id, u.nome, u.email, u.idade, u.dataCadastro " +
                "ORDER BY u.nome"
            );

            System.out.println("📤 Dados para exportação (CSV format):");
            System.out.println("id,nome,email,idade,dataCadastro");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println(
                    record.get("u.id").asString() + "," +
                    record.get("u.nome").asString() + "," +
                    record.get("u.email").asString() + "," +
                    record.get("u.idade").asInt() + "," +
                    record.get("u.dataCadastro")
                );
            }

            // Simular importação de dados
            System.out.println("\n📥 Simulando importação de dados...");
            
            // Dados para importar
            List<Map<String, Object>> novosUsuarios = Arrays.asList(
                Map.of("id", "user005", "nome", "Carlos Oliveira", "email", "carlos@email.com", "idade", 32),
                Map.of("id", "user006", "nome", "Fernanda Lima", "email", "fernanda@email.com", "idade", 27),
                Map.of("id", "user007", "nome", "Roberto Santos", "email", "roberto@email.com", "idade", 41)
            );

            for (Map<String, Object> usuario : novosUsuarios) {
                session.run(
                    "CREATE (u:Usuario {id: $id, nome: $nome, email: $email, idade: $idade, " +
                    "dataCadastro: datetime(), ativo: true})",
                    usuario
                );
                System.out.println("  ✅ Usuário importado: " + usuario.get("nome"));
            }

        } catch (Exception e) {
            System.err.println("❌ Erro com import/export: " + e.getMessage());
        }
    }

    /**
     * Exemplo 9: Performance e Otimização
     */
    public void exemplo9_PerformanceOtimizacao() {
        System.out.println("\n⚡ === EXEMPLO 9: PERFORMANCE E OTIMIZAÇÃO ===\n");

        try {
            // Medir tempo de execução de consulta
            long inicio = System.currentTimeMillis();
            
            Result resultado = session.run(
                "MATCH (u:Usuario)-[:AMIGO*1..2]->(amigo) " +
                "WHERE u.id = 'user001' " +
                "RETURN DISTINCT amigo.nome, amigo.email"
            );

            long fim = System.currentTimeMillis();
            long tempoExecucao = fim - inicio;

            System.out.println("⏱️ Tempo de execução da consulta: " + tempoExecucao + "ms");
            System.out.println("👥 Amigos de amigos encontrados:");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("amigo.nome").asString() + 
                                 " (" + record.get("amigo.email").asString() + ")");
            }

            // Consulta otimizada com LIMIT
            inicio = System.currentTimeMillis();
            
            resultado = session.run(
                "MATCH (u:Usuario)-[:AMIGO]->(amigo) " +
                "WHERE u.id = 'user001' " +
                "RETURN amigo.nome " +
                "LIMIT 10"
            );

            fim = System.currentTimeMillis();
            tempoExecucao = fim - inicio;

            System.out.println("\n⚡ Consulta otimizada (tempo: " + tempoExecucao + "ms):");
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("amigo.nome").asString());
            }

            // Usar PROFILE para análise de performance
            System.out.println("\n📊 Análise de performance (PROFILE):");
            resultado = session.run("PROFILE MATCH (u:Usuario) WHERE u.ativo = true RETURN count(u)");
            
            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - Total de usuários ativos: " + record.get("count(u)").asInt());
            }

        } catch (Exception e) {
            System.err.println("❌ Erro na análise de performance: " + e.getMessage());
        }
    }

    /**
     * Exemplo 10: Casos de Uso Práticos
     */
    public void exemplo10_CasosUsoPraticos() {
        System.out.println("\n🎯 === EXEMPLO 10: CASOS DE USO PRÁTICOS ===\n");

        try {
            // Sistema de Recomendação
            System.out.println("🎯 Sistema de Recomendação:");
            Result resultado = session.run(
                "MATCH (u:Usuario {id: 'user001'})-[:AMIGO]->(amigo)-[:COMPROU]->(p:Produto) " +
                "WHERE NOT (u)-[:COMPROU]->(p) " +
                "RETURN p.nome, count(amigo) as recomendacoes " +
                "ORDER BY recomendacoes DESC " +
                "LIMIT 5"
            );

            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("p.nome").asString() + 
                                 " (recomendado por " + record.get("recomendacoes").asInt() + " amigos)");
            }

            // Detecção de Comunidades
            System.out.println("\n👥 Detecção de Comunidades:");
            resultado = session.run(
                "MATCH (u:Usuario)-[:AMIGO]-(amigo) " +
                "WITH u, collect(amigo) as amigos " +
                "WHERE size(amigos) >= 2 " +
                "RETURN u.nome, size(amigos) as tamanhoComunidade " +
                "ORDER BY tamanhoComunidade DESC"
            );

            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 " (comunidade de " + record.get("tamanhoComunidade").asInt() + " pessoas)");
            }

            // Análise de Influência
            System.out.println("\n📈 Análise de Influência:");
            resultado = session.run(
                "MATCH (u:Usuario)-[:AMIGO]->(amigo)-[:COMPROU]->(p:Produto) " +
                "RETURN u.nome, count(DISTINCT p) as produtosInfluenciados " +
                "ORDER BY produtosInfluenciados DESC"
            );

            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - " + record.get("u.nome").asString() + 
                                 " influenciou " + record.get("produtosInfluenciados").asInt() + " produtos");
            }

            // Detecção de Padrões de Compra
            System.out.println("\n🛒 Padrões de Compra:");
            resultado = session.run(
                "MATCH (u:Usuario)-[:COMPROU]->(p1:Produto)<-[:COMPROU]-(outro:Usuario)-[:COMPROU]->(p2:Produto) " +
                "WHERE u <> outro AND NOT (u)-[:COMPROU]->(p2) " +
                "RETURN p1.nome, p2.nome, count(*) as frequencia " +
                "ORDER BY frequencia DESC " +
                "LIMIT 5"
            );

            while (resultado.hasNext()) {
                Record record = resultado.next();
                System.out.println("  - Quem compra " + record.get("p1.nome").asString() + 
                                 " também compra " + record.get("p2.nome").asString() + 
                                 " (" + record.get("frequencia").asInt() + " vezes)");
            }

        } catch (Exception e) {
            System.err.println("❌ Erro nos casos de uso práticos: " + e.getMessage());
        }
    }

    /**
     * Fechar conexão
     */
    public void fechar() {
        try {
            if (session != null) {
                session.close();
            }
            if (driver != null) {
                driver.close();
            }
            System.out.println("✅ Conexão fechada");
        } catch (Exception e) {
            System.err.println("❌ Erro ao fechar conexão: " + e.getMessage());
        }
    }

    /**
     * Método principal
     */
    public static void main(String[] args) {
        Neo4jExamples neo4j = new Neo4jExamples();

        try {
            neo4j.conectar();
            neo4j.exemplo1_NosERelacionamentos();
            neo4j.exemplo2_ConsultasCypher();
            neo4j.exemplo3_AlgoritmosGrafos();
            neo4j.exemplo4_TiposDados();
            neo4j.exemplo5_Transacoes();
            neo4j.exemplo6_IndicesConstraints();
            neo4j.exemplo7_ProceduresFunctions();
            neo4j.exemplo8_ImportExport();
            neo4j.exemplo9_PerformanceOtimizacao();
            neo4j.exemplo10_CasosUsoPraticos();

            System.out.println("\n✅ Todos os exemplos executados com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro geral: " + e.getMessage());
        } finally {
            neo4j.fechar();
        }
    }
}
