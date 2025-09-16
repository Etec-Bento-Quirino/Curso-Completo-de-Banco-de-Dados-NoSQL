/**
 * Exemplos Práticos Cassandra com Java
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Cassandra usando Java
 */

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.*;
import com.datastax.oss.driver.api.core.type.DataTypes;
import com.datastax.oss.driver.api.core.type.UserDefinedType;
import com.datastax.oss.driver.api.core.type.codec.TypeCodecs;
import com.datastax.oss.driver.api.querybuilder.SchemaBuilder;
import com.datastax.oss.driver.api.querybuilder.insert.Insert;
import com.datastax.oss.driver.api.querybuilder.select.Select;
import com.datastax.oss.driver.api.querybuilder.update.Update;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class CassandraExamples {
    private CqlSession session;
    
    public CassandraExamples() {
        // Construtor vazio
    }
    
    /**
     * Conectar ao cluster Cassandra
     */
    public void conectar() {
        try {
            session = CqlSession.builder()
                .addContactPoint(java.net.InetAddress.getByName("localhost"))
                .withLocalDatacenter("datacenter1")
                .withKeyspace("curso_nosql")
                .build();
            
            System.out.println("✅ Conectado ao Cassandra com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao conectar ao Cassandra: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Exemplo 1: Criar Keyspace e Tabelas
     */
    public void exemplo1_CriarSchema() {
        System.out.println("\n📊 === EXEMPLO 1: CRIAR SCHEMA ===\n");
        
        try {
            // Criar keyspace
            String createKeyspace = "CREATE KEYSPACE IF NOT EXISTS curso_nosql " +
                                  "WITH REPLICATION = {" +
                                  "  'class': 'SimpleStrategy'," +
                                  "  'replication_factor': 1" +
                                  "};";
            session.execute(createKeyspace);
            
            // Usar keyspace
            session.execute("USE curso_nosql;");
            
            // Criar tabela de produtos
            String createProdutosTable = "CREATE TABLE IF NOT EXISTS produtos (" +
                                       "id UUID PRIMARY KEY," +
                                       "nome TEXT," +
                                       "descricao TEXT," +
                                       "preco DECIMAL," +
                                       "categoria TEXT," +
                                       "marca TEXT," +
                                       "ativo BOOLEAN," +
                                       "data_cadastro TIMESTAMP," +
                                       "tags SET<TEXT>," +
                                       "especificacoes MAP<TEXT, TEXT>," +
                                       "cores LIST<TEXT>," +
                                       "estoque MAP<TEXT, INT>," +
                                       "vendas COUNTER" +
                                       ");";
            session.execute(createProdutosTable);
            
            // Criar tabela de usuários
            String createUsuariosTable = "CREATE TABLE IF NOT EXISTS usuarios (" +
                                       "id UUID PRIMARY KEY," +
                                       "nome TEXT," +
                                       "email TEXT," +
                                       "idade INT," +
                                       "enderecos LIST<TEXT>," +
                                       "preferencias MAP<TEXT, TEXT>," +
                                       "data_cadastro TIMESTAMP," +
                                       "ultimo_login TIMESTAMP" +
                                       ");";
            session.execute(createUsuariosTable);
            
            // Criar tabela de pedidos (com clustering)
            String createPedidosTable = "CREATE TABLE IF NOT EXISTS pedidos (" +
                                      "usuario_id UUID," +
                                      "pedido_id UUID," +
                                      "data_pedido TIMESTAMP," +
                                      "total DECIMAL," +
                                      "status TEXT," +
                                      "itens LIST<TEXT>," +
                                      "endereco_entrega MAP<TEXT, TEXT>," +
                                      "PRIMARY KEY (usuario_id, data_pedido, pedido_id)" +
                                      ") WITH CLUSTERING ORDER BY (data_pedido DESC);";
            session.execute(createPedidosTable);
            
            // Criar índices secundários
            session.execute("CREATE INDEX IF NOT EXISTS idx_produtos_categoria ON produtos (categoria);");
            session.execute("CREATE INDEX IF NOT EXISTS idx_produtos_marca ON produtos (marca);");
            session.execute("CREATE INDEX IF NOT EXISTS idx_usuarios_email ON usuarios (email);");
            
            System.out.println("✅ Schema criado com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro ao criar schema: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 2: Inserir Dados com Diferentes Tipos
     */
    public void exemplo2_InserirDados() {
        System.out.println("\n📝 === EXEMPLO 2: INSERIR DADOS ===\n");
        
        try {
            // Preparar statement para inserção de produto
            String insertProduto = "INSERT INTO produtos (id, nome, descricao, preco, categoria, marca, ativo, " +
                                 "data_cadastro, tags, especificacoes, cores, estoque) " +
                                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement preparedProduto = session.prepare(insertProduto);
            
            // Inserir produto com tipos complexos
            UUID produtoId = UUID.randomUUID();
            BoundStatement boundProduto = preparedProduto.bind()
                .setUuid(0, produtoId)
                .setString(1, "Smartphone XYZ")
                .setString(2, "Smartphone com câmera de 48MP")
                .setBigDecimal(3, new java.math.BigDecimal("1299.99"))
                .setString(4, "Eletrônicos")
                .setString(5, "TechBrand")
                .setBoolean(6, true)
                .setInstant(7, Instant.now())
                .setSet(8, Set.of("smartphone", "android", "camera"), String.class)
                .setMap(9, Map.of(
                    "tela", "6.1 polegadas",
                    "memoria", "128GB",
                    "ram", "8GB",
                    "sistema", "Android 13"
                ), String.class, String.class)
                .setList(10, List.of("Preto", "Branco", "Azul"), String.class)
                .setMap(11, Map.of(
                    "armazem_sp", 50,
                    "armazem_rj", 30,
                    "armazem_mg", 20
                ), String.class, Integer.class);
            
            session.execute(boundProduto);
            System.out.println("✅ Produto inserido: " + produtoId);
            
            // Inserir usuário
            String insertUsuario = "INSERT INTO usuarios (id, nome, email, idade, enderecos, preferencias, data_cadastro) " +
                                 "VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement preparedUsuario = session.prepare(insertUsuario);
            
            UUID usuarioId = UUID.randomUUID();
            BoundStatement boundUsuario = preparedUsuario.bind()
                .setUuid(0, usuarioId)
                .setString(1, "João Silva")
                .setString(2, "joao@email.com")
                .setInt(3, 30)
                .setList(4, List.of("Rua A, 123", "Rua B, 456"), String.class)
                .setMap(5, Map.of(
                    "idioma", "pt-BR",
                    "tema", "escuro",
                    "notificacoes", "true"
                ), String.class, String.class)
                .setInstant(6, Instant.now());
            
            session.execute(boundUsuario);
            System.out.println("✅ Usuário inserido: " + usuarioId);
            
            // Inserir pedido
            String insertPedido = "INSERT INTO pedidos (usuario_id, pedido_id, data_pedido, total, status, " +
                                "itens, endereco_entrega) " +
                                "VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement preparedPedido = session.prepare(insertPedido);
            
            UUID pedidoId = UUID.randomUUID();
            BoundStatement boundPedido = preparedPedido.bind()
                .setUuid(0, usuarioId)
                .setUuid(1, pedidoId)
                .setInstant(2, Instant.now())
                .setBigDecimal(3, new java.math.BigDecimal("1299.99"))
                .setString(4, "processando")
                .setList(5, List.of("produto:001", "produto:002"), String.class)
                .setMap(6, Map.of(
                    "rua", "Rua A, 123",
                    "cidade", "São Paulo",
                    "cep", "01234-567"
                ), String.class, String.class);
            
            session.execute(boundPedido);
            System.out.println("✅ Pedido inserido: " + pedidoId);
            
        } catch (Exception e) {
            System.err.println("❌ Erro ao inserir dados: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 3: Consultas com Filtros
     */
    public void exemplo3_Consultas() {
        System.out.println("\n🔍 === EXEMPLO 3: CONSULTAS ===\n");
        
        try {
            // Consulta simples - buscar todos os produtos
            String selectProdutos = "SELECT * FROM produtos LIMIT 10";
            ResultSet produtosResult = session.execute(selectProdutos);
            
            System.out.println("📦 Produtos cadastrados:");
            for (Row row : produtosResult) {
                System.out.println("  - " + row.getString("nome") + 
                                 " (R$ " + row.getBigDecimal("preco") + 
                                 ") - " + row.getString("categoria"));
            }
            
            // Consulta com filtros
            String selectProdutosCategoria = "SELECT * FROM produtos WHERE categoria = ? ALLOW FILTERING";
            PreparedStatement preparedCategoria = session.prepare(selectProdutosCategoria);
            BoundStatement boundCategoria = preparedCategoria.bind().setString(0, "Eletrônicos");
            
            ResultSet produtosCategoria = session.execute(boundCategoria);
            System.out.println("\n📱 Produtos da categoria Eletrônicos:");
            for (Row row : produtosCategoria) {
                System.out.println("  - " + row.getString("nome"));
            }
            
            // Consulta com índices secundários
            String selectProdutosMarca = "SELECT * FROM produtos WHERE marca = ? ALLOW FILTERING";
            PreparedStatement preparedMarca = session.prepare(selectProdutosMarca);
            BoundStatement boundMarca = preparedMarca.bind().setString(0, "TechBrand");
            
            ResultSet produtosMarca = session.execute(boundMarca);
            System.out.println("\n🏷️ Produtos da marca TechBrand:");
            for (Row row : produtosMarca) {
                System.out.println("  - " + row.getString("nome"));
            }
            
            // Consulta de pedidos por usuário (com clustering)
            String selectPedidosUsuario = "SELECT * FROM pedidos WHERE usuario_id = ? ORDER BY data_pedido DESC";
            PreparedStatement preparedPedidos = session.prepare(selectPedidosUsuario);
            // BoundStatement boundPedidos = preparedPedidos.bind().setUuid(0, usuarioId); // Usar ID real
            
            // Consulta com ALLOW FILTERING (use com cuidado)
            String selectProdutosAtivos = "SELECT * FROM produtos WHERE ativo = true ALLOW FILTERING";
            ResultSet produtosAtivos = session.execute(selectProdutosAtivos);
            System.out.println("\n✅ Produtos ativos encontrados: " + produtosAtivos.getAvailableWithoutFetching());
            
        } catch (Exception e) {
            System.err.println("❌ Erro nas consultas: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 4: Atualizações e Contadores
     */
    public void exemplo4_Atualizacoes() {
        System.out.println("\n🔄 === EXEMPLO 4: ATUALIZAÇÕES ===\n");
        
        try {
            // Atualizar campos simples
            String updateProduto = "UPDATE produtos SET preco = ?, data_atualizacao = ? WHERE id = ?";
            PreparedStatement preparedUpdate = session.prepare(updateProduto);
            
            UUID produtoId = UUID.randomUUID(); // Usar ID real
            BoundStatement boundUpdate = preparedUpdate.bind()
                .setBigDecimal(0, new java.math.BigDecimal("1199.99"))
                .setInstant(1, Instant.now())
                .setUuid(2, produtoId);
            
            session.execute(boundUpdate);
            System.out.println("✅ Produto atualizado");
            
            // Atualizar coleções (adicionar item)
            String updateTags = "UPDATE produtos SET tags = tags + ? WHERE id = ?";
            PreparedStatement preparedTags = session.prepare(updateTags);
            
            BoundStatement boundTags = preparedTags.bind()
                .setSet(0, Set.of("promocao"), String.class)
                .setUuid(1, produtoId);
            
            session.execute(boundTags);
            System.out.println("✅ Tags atualizadas");
            
            // Atualizar mapas
            String updateEspecificacoes = "UPDATE produtos SET especificacoes['nova_especificacao'] = ? WHERE id = ?";
            PreparedStatement preparedSpec = session.prepare(updateEspecificacoes);
            
            BoundStatement boundSpec = preparedSpec.bind()
                .setString(0, "Valor da nova especificação")
                .setUuid(1, produtoId);
            
            session.execute(boundSpec);
            System.out.println("✅ Especificações atualizadas");
            
            // Incrementar contador
            String incrementarVendas = "UPDATE produtos SET vendas = vendas + ? WHERE id = ?";
            PreparedStatement preparedVendas = session.prepare(incrementarVendas);
            
            BoundStatement boundVendas = preparedVendas.bind()
                .setLong(0, 1)
                .setUuid(1, produtoId);
            
            session.execute(boundVendas);
            System.out.println("✅ Vendas incrementadas");
            
        } catch (Exception e) {
            System.err.println("❌ Erro nas atualizações: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 5: Batch Operations
     */
    public void exemplo5_BatchOperations() {
        System.out.println("\n📦 === EXEMPLO 5: BATCH OPERATIONS ===\n");
        
        try {
            BatchStatement batch = BatchStatement.builder(BatchType.LOGGED)
                .build();
            
            // Adicionar múltiplas operações ao batch
            String insertProduto1 = "INSERT INTO produtos (id, nome, preco, categoria) VALUES (?, ?, ?, ?)";
            PreparedStatement prepared1 = session.prepare(insertProduto1);
            
            batch = batch.add(prepared1.bind()
                .setUuid(0, UUID.randomUUID())
                .setString(1, "Produto Batch 1")
                .setBigDecimal(2, new java.math.BigDecimal("99.99"))
                .setString(3, "Teste"));
            
            String insertProduto2 = "INSERT INTO produtos (id, nome, preco, categoria) VALUES (?, ?, ?, ?)";
            PreparedStatement prepared2 = session.prepare(insertProduto2);
            
            batch = batch.add(prepared2.bind()
                .setUuid(0, UUID.randomUUID())
                .setString(1, "Produto Batch 2")
                .setBigDecimal(2, new java.math.BigDecimal("199.99"))
                .setString(3, "Teste"));
            
            String updateCategoria = "UPDATE produtos SET ativo = false WHERE categoria = 'Teste' ALLOW FILTERING";
            batch = batch.add(SimpleStatement.newInstance(updateCategoria));
            
            // Executar batch
            session.execute(batch);
            System.out.println("✅ Batch executado com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro no batch: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 6: Prepared Statements
     */
    public void exemplo6_PreparedStatements() {
        System.out.println("\n⚡ === EXEMPLO 6: PREPARED STATEMENTS ===\n");
        
        try {
            // Preparar statement
            String insertProduto = "INSERT INTO produtos (id, nome, preco, categoria, data_cadastro) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = session.prepare(insertProduto);
            
            // Executar múltiplas vezes com diferentes parâmetros
            List<Map<String, Object>> produtos = Arrays.asList(
                Map.of("id", UUID.randomUUID(), "nome", "Produto 1", "preco", "99.99", "categoria", "Categoria A"),
                Map.of("id", UUID.randomUUID(), "nome", "Produto 2", "preco", "199.99", "categoria", "Categoria B"),
                Map.of("id", UUID.randomUUID(), "nome", "Produto 3", "preco", "299.99", "categoria", "Categoria A")
            );
            
            for (Map<String, Object> produto : produtos) {
                BoundStatement boundStatement = preparedStatement.bind()
                    .setUuid(0, (UUID) produto.get("id"))
                    .setString(1, (String) produto.get("nome"))
                    .setBigDecimal(2, new java.math.BigDecimal((String) produto.get("preco")))
                    .setString(3, (String) produto.get("categoria"))
                    .setInstant(4, Instant.now());
                
                session.execute(boundStatement);
                System.out.println("✅ Produto inserido: " + produto.get("nome"));
            }
            
            System.out.println("✅ Prepared statements executados com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro nos prepared statements: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 7: User-Defined Types (UDT)
     */
    public void exemplo7_UserDefinedTypes() {
        System.out.println("\n🏗️ === EXEMPLO 7: USER-DEFINED TYPES ===\n");
        
        try {
            // Criar UDT para endereço
            String createUDT = "CREATE TYPE IF NOT EXISTS endereco (" +
                             "rua TEXT," +
                             "numero INT," +
                             "cidade TEXT," +
                             "estado TEXT," +
                             "cep TEXT" +
                             ");";
            session.execute(createUDT);
            
            // Criar tabela usando UDT
            String createClientesTable = "CREATE TABLE IF NOT EXISTS clientes (" +
                                       "id UUID PRIMARY KEY," +
                                       "nome TEXT," +
                                       "endereco_principal endereco," +
                                       "enderecos_alternativos LIST<endereco>" +
                                       ");";
            session.execute(createClientesTable);
            
            // Inserir dados com UDT
            String insertCliente = "INSERT INTO clientes (id, nome, endereco_principal, enderecos_alternativos) " +
                                 "VALUES (?, ?, ?, ?)";
            PreparedStatement preparedCliente = session.prepare(insertCliente);
            
            UUID clienteId = UUID.randomUUID();
            BoundStatement boundCliente = preparedCliente.bind()
                .setUuid(0, clienteId)
                .setString(1, "Maria Santos")
                .setUdtValue(2, UdtValue.newBuilder()
                    .putString("rua", "Rua das Flores")
                    .putInt("numero", 123)
                    .putString("cidade", "São Paulo")
                    .putString("estado", "SP")
                    .putString("cep", "01234-567")
                    .build())
                .setList(3, List.of(
                    UdtValue.newBuilder()
                        .putString("rua", "Rua Comercial")
                        .putInt("numero", 456)
                        .putString("cidade", "São Paulo")
                        .putString("estado", "SP")
                        .putString("cep", "01234-890")
                        .build()
                ), UdtValue.class);
            
            session.execute(boundCliente);
            System.out.println("✅ UDT criado e utilizado com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro com UDT: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 8: Materialized Views
     */
    public void exemplo8_MaterializedViews() {
        System.out.println("\n👁️ === EXEMPLO 8: MATERIALIZED VIEWS ===\n");
        
        try {
            // Criar materialized view
            String createMV = "CREATE MATERIALIZED VIEW IF NOT EXISTS produtos_por_categoria AS " +
                            "SELECT categoria, id, nome, preco, marca " +
                            "FROM produtos " +
                            "WHERE categoria IS NOT NULL AND id IS NOT NULL " +
                            "PRIMARY KEY (categoria, id);";
            session.execute(createMV);
            
            // Consultar materialized view
            String selectMV = "SELECT * FROM produtos_por_categoria WHERE categoria = ?";
            PreparedStatement preparedMV = session.prepare(selectMV);
            BoundStatement boundMV = preparedMV.bind().setString(0, "Eletrônicos");
            
            ResultSet produtosPorCategoria = session.execute(boundMV);
            System.out.println("📊 Produtos por categoria (Materialized View):");
            for (Row row : produtosPorCategoria) {
                System.out.println("  - " + row.getString("nome") + 
                                 ": R$ " + row.getBigDecimal("preco"));
            }
            
            System.out.println("✅ Materialized View criada e consultada com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro com Materialized View: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 9: Time-Series Data
     */
    public void exemplo9_TimeSeriesData() {
        System.out.println("\n⏰ === EXEMPLO 9: TIME-SERIES DATA ===\n");
        
        try {
            // Criar tabela para dados de telemetria
            String createTelemetriaTable = "CREATE TABLE IF NOT EXISTS telemetria (" +
                                         "sensor_id UUID," +
                                         "timestamp TIMESTAMP," +
                                         "valor DOUBLE," +
                                         "tipo_medicao TEXT," +
                                         "unidade TEXT," +
                                         "PRIMARY KEY (sensor_id, timestamp)" +
                                         ") WITH CLUSTERING ORDER BY (timestamp DESC);";
            session.execute(createTelemetriaTable);
            
            // Inserir dados de telemetria
            String insertTelemetria = "INSERT INTO telemetria (sensor_id, timestamp, valor, tipo_medicao, unidade) " +
                                    "VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedTelemetria = session.prepare(insertTelemetria);
            
            UUID sensorId = UUID.randomUUID();
            Instant timestamp = Instant.now();
            
            for (int i = 0; i < 10; i++) {
                BoundStatement boundTelemetria = preparedTelemetria.bind()
                    .setUuid(0, sensorId)
                    .setInstant(1, timestamp.minusSeconds(i * 60)) // Dados a cada minuto
                    .setDouble(2, Math.random() * 100)
                    .setString(3, "temperatura")
                    .setString(4, "celsius");
                
                session.execute(boundTelemetria);
            }
            
            // Consultar dados de telemetria
            String selectTelemetria = "SELECT * FROM telemetria WHERE sensor_id = ? ORDER BY timestamp DESC LIMIT 5";
            PreparedStatement preparedSelectTelemetria = session.prepare(selectTelemetria);
            BoundStatement boundSelectTelemetria = preparedSelectTelemetria.bind().setUuid(0, sensorId);
            
            ResultSet dadosTelemetria = session.execute(boundSelectTelemetria);
            System.out.println("🌡️ Últimas 5 medições de temperatura:");
            for (Row row : dadosTelemetria) {
                System.out.println("  - " + row.getInstant("timestamp") + 
                                 ": " + String.format("%.2f", row.getDouble("valor")) + 
                                 " " + row.getString("unidade"));
            }
            
            System.out.println("✅ Dados de time-series inseridos e consultados com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro com time-series: " + e.getMessage());
        }
    }
    
    /**
     * Exemplo 10: Performance e Tuning
     */
    public void exemplo10_PerformanceTuning() {
        System.out.println("\n⚡ === EXEMPLO 10: PERFORMANCE E TUNING ===\n");
        
        try {
            // Criar tabela otimizada para leitura
            String createProdutosOtimizado = "CREATE TABLE IF NOT EXISTS produtos_otimizado (" +
                                           "categoria TEXT," +
                                           "marca TEXT," +
                                           "id UUID," +
                                           "nome TEXT," +
                                           "preco DECIMAL," +
                                           "ativo BOOLEAN," +
                                           "PRIMARY KEY (categoria, marca, id)" +
                                           ") WITH CLUSTERING ORDER BY (marca ASC, id ASC);";
            session.execute(createProdutosOtimizado);
            
            // Inserir dados na tabela otimizada
            String insertOtimizado = "INSERT INTO produtos_otimizado (categoria, marca, id, nome, preco, ativo) " +
                                   "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedOtimizado = session.prepare(insertOtimizado);
            
            String[] categorias = {"Eletrônicos", "Informática", "Games"};
            String[] marcas = {"TechBrand", "GameCorp", "TechPro"};
            
            for (String categoria : categorias) {
                for (String marca : marcas) {
                    for (int i = 0; i < 3; i++) {
                        BoundStatement boundOtimizado = preparedOtimizado.bind()
                            .setString(0, categoria)
                            .setString(1, marca)
                            .setUuid(2, UUID.randomUUID())
                            .setString(3, "Produto " + marca + " " + (i + 1))
                            .setBigDecimal(4, new java.math.BigDecimal(99.99 + (i * 50)))
                            .setBoolean(5, true);
                        
                        session.execute(boundOtimizado);
                    }
                }
            }
            
            // Consulta otimizada (usa partition key e clustering columns)
            String selectOtimizado = "SELECT * FROM produtos_otimizado WHERE categoria = ? AND marca = ?";
            PreparedStatement preparedSelectOtimizado = session.prepare(selectOtimizado);
            BoundStatement boundSelectOtimizado = preparedSelectOtimizado.bind()
                .setString(0, "Eletrônicos")
                .setString(1, "TechBrand");
            
            long inicio = System.currentTimeMillis();
            ResultSet produtosOtimizados = session.execute(boundSelectOtimizado);
            long fim = System.currentTimeMillis();
            
            int count = produtosOtimizados.getAvailableWithoutFetching();
            System.out.println("📊 Produtos encontrados na consulta otimizada: " + count);
            System.out.println("⏱️ Tempo de execução: " + (fim - inicio) + "ms");
            
            // Analisar performance com tracing
            String selectComTracing = "SELECT * FROM produtos_otimizado WHERE categoria = ?";
            PreparedStatement preparedTracing = session.prepare(selectComTracing);
            BoundStatement boundTracing = preparedTracing.bind().setString(0, "Eletrônicos");
            
            ResultSet resultComTracing = session.execute(boundTracing);
            
            System.out.println("✅ Performance tuning realizado com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ Erro no performance tuning: " + e.getMessage());
        }
    }
    
    /**
     * Fechar conexão
     */
    public void fechar() {
        if (session != null) {
            session.close();
            System.out.println("✅ Conexão fechada");
        }
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        CassandraExamples cassandra = new CassandraExamples();
        
        try {
            cassandra.conectar();
            cassandra.exemplo1_CriarSchema();
            cassandra.exemplo2_InserirDados();
            cassandra.exemplo3_Consultas();
            cassandra.exemplo4_Atualizacoes();
            cassandra.exemplo5_BatchOperations();
            cassandra.exemplo6_PreparedStatements();
            cassandra.exemplo7_UserDefinedTypes();
            cassandra.exemplo8_MaterializedViews();
            cassandra.exemplo9_TimeSeriesData();
            cassandra.exemplo10_PerformanceTuning();
            
            System.out.println("\n✅ Todos os exemplos executados com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro geral: " + e.getMessage());
        } finally {
            cassandra.fechar();
        }
    }
}
