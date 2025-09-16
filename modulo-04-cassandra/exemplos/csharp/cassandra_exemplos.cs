/**
 * Exemplos Práticos Cassandra com C#
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Cassandra usando C#
 */

using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using Cassandra;
using Cassandra.Mapping;

namespace CassandraExamples
{
    /// <summary>
    /// Classe principal para exemplos do Cassandra
    /// </summary>
    public class CassandraExamples
    {
        private ISession session;
        private IMapper mapper;

        /// <summary>
        /// Conectar ao cluster Cassandra
        /// </summary>
        public async Task ConectarAsync()
        {
            try
            {
                // Configuração do cluster
                var cluster = Cluster.Builder()
                    .AddContactPoint("localhost")
                    .WithPort(9042)
                    .WithCredentials("cassandra", "cassandra") // Se autenticação estiver habilitada
                    .Build();

                session = await cluster.ConnectAsync();
                await session.ExecuteAsync("USE curso_nosql;");
                
                mapper = new Mapper(session);
                Console.WriteLine("✅ Conectado ao Cassandra com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao conectar ao Cassandra: {ex.Message}");
                throw;
            }
        }

        /// <summary>
        /// Exemplo 1: Criar Keyspace e Tabelas
        /// </summary>
        public async Task Exemplo1_CriarSchemaAsync()
        {
            Console.WriteLine("\n📊 === EXEMPLO 1: CRIAR SCHEMA ===\n");

            try
            {
                // Criar keyspace
                await session.ExecuteAsync(@"
                    CREATE KEYSPACE IF NOT EXISTS curso_nosql 
                    WITH REPLICATION = {
                        'class': 'SimpleStrategy',
                        'replication_factor': 1
                    };");

                await session.ExecuteAsync("USE curso_nosql;");

                // Criar tabela de produtos
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS produtos (
                        id UUID PRIMARY KEY,
                        nome TEXT,
                        descricao TEXT,
                        preco DECIMAL,
                        categoria TEXT,
                        marca TEXT,
                        ativo BOOLEAN,
                        data_cadastro TIMESTAMP,
                        tags SET<TEXT>,
                        especificacoes MAP<TEXT, TEXT>,
                        cores LIST<TEXT>,
                        estoque MAP<TEXT, INT>,
                        vendas COUNTER
                    );");

                // Criar tabela de usuários
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS usuarios (
                        id UUID PRIMARY KEY,
                        nome TEXT,
                        email TEXT,
                        idade INT,
                        enderecos LIST<TEXT>,
                        preferencias MAP<TEXT, TEXT>,
                        data_cadastro TIMESTAMP,
                        ultimo_login TIMESTAMP
                    );");

                // Criar tabela de pedidos (com clustering)
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS pedidos (
                        usuario_id UUID,
                        pedido_id UUID,
                        data_pedido TIMESTAMP,
                        total DECIMAL,
                        status TEXT,
                        itens LIST<TEXT>,
                        endereco_entrega MAP<TEXT, TEXT>,
                        PRIMARY KEY (usuario_id, data_pedido, pedido_id)
                    ) WITH CLUSTERING ORDER BY (data_pedido DESC);");

                // Criar índices secundários
                await session.ExecuteAsync("CREATE INDEX IF NOT EXISTS idx_produtos_categoria ON produtos (categoria);");
                await session.ExecuteAsync("CREATE INDEX IF NOT EXISTS idx_produtos_marca ON produtos (marca);");
                await session.ExecuteAsync("CREATE INDEX IF NOT EXISTS idx_usuarios_email ON usuarios (email);");

                Console.WriteLine("✅ Schema criado com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao criar schema: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 2: Inserir Dados com Diferentes Tipos
        /// </summary>
        public async Task Exemplo2_InserirDadosAsync()
        {
            Console.WriteLine("\n📝 === EXEMPLO 2: INSERIR DADOS ===\n");

            try
            {
                // Inserir produto com tipos complexos
                var produtoId = Guid.NewGuid();
                await session.ExecuteAsync(new SimpleStatement(@"
                    INSERT INTO produtos (id, nome, descricao, preco, categoria, marca, ativo, 
                                       data_cadastro, tags, especificacoes, cores, estoque)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                    produtoId,
                    "Smartphone XYZ",
                    "Smartphone com câmera de 48MP",
                    1299.99m,
                    "Eletrônicos",
                    "TechBrand",
                    true,
                    DateTimeOffset.UtcNow,
                    new HashSet<string> { "smartphone", "android", "camera" },
                    new Dictionary<string, string>
                    {
                        { "tela", "6.1 polegadas" },
                        { "memoria", "128GB" },
                        { "ram", "8GB" },
                        { "sistema", "Android 13" }
                    },
                    new List<string> { "Preto", "Branco", "Azul" },
                    new Dictionary<string, int>
                    {
                        { "armazem_sp", 50 },
                        { "armazem_rj", 30 },
                        { "armazem_mg", 20 }
                    }));

                // Inserir usuário
                var usuarioId = Guid.NewGuid();
                await session.ExecuteAsync(new SimpleStatement(@"
                    INSERT INTO usuarios (id, nome, email, idade, enderecos, preferencias, data_cadastro)
                    VALUES (?, ?, ?, ?, ?, ?, ?)",
                    usuarioId,
                    "João Silva",
                    "joao@email.com",
                    30,
                    new List<string> { "Rua A, 123", "Rua B, 456" },
                    new Dictionary<string, string>
                    {
                        { "idioma", "pt-BR" },
                        { "tema", "escuro" },
                        { "notificacoes", "true" }
                    },
                    DateTimeOffset.UtcNow));

                // Inserir pedido
                var pedidoId = Guid.NewGuid();
                await session.ExecuteAsync(new SimpleStatement(@"
                    INSERT INTO pedidos (usuario_id, pedido_id, data_pedido, total, status, 
                                       itens, endereco_entrega)
                    VALUES (?, ?, ?, ?, ?, ?, ?)",
                    usuarioId,
                    pedidoId,
                    DateTimeOffset.UtcNow,
                    1299.99m,
                    "processando",
                    new List<string> { "produto:001", "produto:002" },
                    new Dictionary<string, string>
                    {
                        { "rua", "Rua A, 123" },
                        { "cidade", "São Paulo" },
                        { "cep", "01234-567" }
                    }));

                Console.WriteLine($"✅ Dados inseridos - Produto: {produtoId}, Usuário: {usuarioId}, Pedido: {pedidoId}");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao inserir dados: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 3: Consultas com Filtros
        /// </summary>
        public async Task Exemplo3_ConsultasAsync()
        {
            Console.WriteLine("\n🔍 === EXEMPLO 3: CONSULTAS ===\n");

            try
            {
                // Consulta simples
                var produtos = await session.ExecuteAsync("SELECT * FROM produtos WHERE categoria = ? ALLOW FILTERING", "Eletrônicos");
                Console.WriteLine("📦 Produtos da categoria Eletrônicos:");
                foreach (var row in produtos)
                {
                    Console.WriteLine($"  - {row.GetValue<string>("nome")}: R$ {row.GetValue<decimal>("preco")}");
                }

                // Consulta com índices secundários
                var produtosMarca = await session.ExecuteAsync("SELECT * FROM produtos WHERE marca = ? ALLOW FILTERING", "TechBrand");
                Console.WriteLine("\n🏷️ Produtos da marca TechBrand:");
                foreach (var row in produtosMarca)
                {
                    Console.WriteLine($"  - {row.GetValue<string>("nome")}");
                }

                // Consulta de pedidos por usuário (com clustering)
                var pedidosUsuario = await session.ExecuteAsync(
                    "SELECT * FROM pedidos WHERE usuario_id = ? ORDER BY data_pedido DESC", 
                    Guid.Parse("00000000-0000-0000-0000-000000000000")); // Substitua por um ID real
                
                Console.WriteLine("\n🛒 Pedidos do usuário:");
                foreach (var row in pedidosUsuario)
                {
                    Console.WriteLine($"  - Pedido: {row.GetValue<Guid>("pedido_id")}, " +
                                    $"Total: R$ {row.GetValue<decimal>("total")}, " +
                                    $"Status: {row.GetValue<string>("status")}");
                }

                // Consulta com ALLOW FILTERING (use com cuidado)
                var produtosAtivos = await session.ExecuteAsync("SELECT * FROM produtos WHERE ativo = true ALLOW FILTERING");
                Console.WriteLine($"\n✅ Total de produtos ativos: {produtosAtivos.Count()}");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro nas consultas: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 4: Atualizações e Contadores
        /// </summary>
        public async Task Exemplo4_AtualizacoesAsync()
        {
            Console.WriteLine("\n🔄 === EXEMPLO 4: ATUALIZAÇÕES ===\n");

            try
            {
                // Atualizar campos simples
                await session.ExecuteAsync(
                    "UPDATE produtos SET preco = ?, data_atualizacao = ? WHERE id = ?",
                    1199.99m, DateTimeOffset.UtcNow, Guid.Parse("00000000-0000-0000-0000-000000000000"));

                // Atualizar coleções (adicionar item)
                await session.ExecuteAsync(
                    "UPDATE produtos SET tags = tags + ? WHERE id = ?",
                    new HashSet<string> { "promocao" }, Guid.Parse("00000000-0000-0000-0000-000000000000"));

                // Atualizar mapas
                await session.ExecuteAsync(
                    "UPDATE produtos SET especificacoes['nova_especificacao'] = ? WHERE id = ?",
                    "Valor da nova especificação", Guid.Parse("00000000-0000-0000-0000-000000000000"));

                // Incrementar contador
                await session.ExecuteAsync(
                    "UPDATE produtos SET vendas = vendas + ? WHERE id = ?",
                    1, Guid.Parse("00000000-0000-0000-0000-000000000000"));

                Console.WriteLine("✅ Atualizações realizadas com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro nas atualizações: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 5: Batch Operations
        /// </summary>
        public async Task Exemplo5_BatchOperationsAsync()
        {
            Console.WriteLine("\n📦 === EXEMPLO 5: BATCH OPERATIONS ===\n");

            try
            {
                var batch = new BatchStatement();

                // Adicionar múltiplas operações ao batch
                batch.Add(new SimpleStatement(
                    "INSERT INTO produtos (id, nome, preco, categoria) VALUES (?, ?, ?, ?)",
                    Guid.NewGuid(), "Produto Batch 1", 99.99m, "Teste"));

                batch.Add(new SimpleStatement(
                    "INSERT INTO produtos (id, nome, preco, categoria) VALUES (?, ?, ?, ?)",
                    Guid.NewGuid(), "Produto Batch 2", 199.99m, "Teste"));

                batch.Add(new SimpleStatement(
                    "UPDATE produtos SET ativo = false WHERE categoria = 'Teste' ALLOW FILTERING"));

                // Executar batch
                await session.ExecuteAsync(batch);

                Console.WriteLine("✅ Batch executado com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro no batch: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 6: Prepared Statements
        /// </summary>
        public async Task Exemplo6_PreparedStatementsAsync()
        {
            Console.WriteLine("\n⚡ === EXEMPLO 6: PREPARED STATEMENTS ===\n");

            try
            {
                // Preparar statement
                var preparedStatement = await session.PrepareAsync(
                    "INSERT INTO produtos (id, nome, preco, categoria, data_cadastro) VALUES (?, ?, ?, ?, ?)");

                // Executar múltiplas vezes com diferentes parâmetros
                var produtos = new[]
                {
                    new { Id = Guid.NewGuid(), Nome = "Produto 1", Preco = 99.99m, Categoria = "Categoria A" },
                    new { Id = Guid.NewGuid(), Nome = "Produto 2", Preco = 199.99m, Categoria = "Categoria B" },
                    new { Id = Guid.NewGuid(), Nome = "Produto 3", Preco = 299.99m, Categoria = "Categoria A" }
                };

                foreach (var produto in produtos)
                {
                    var boundStatement = preparedStatement.Bind(
                        produto.Id, produto.Nome, produto.Preco, produto.Categoria, DateTimeOffset.UtcNow);
                    
                    await session.ExecuteAsync(boundStatement);
                }

                Console.WriteLine("✅ Prepared statements executados com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro nos prepared statements: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 7: User-Defined Types (UDT)
        /// </summary>
        public async Task Exemplo7_UserDefinedTypesAsync()
        {
            Console.WriteLine("\n🏗️ === EXEMPLO 7: USER-DEFINED TYPES ===\n");

            try
            {
                // Criar UDT para endereço
                await session.ExecuteAsync(@"
                    CREATE TYPE IF NOT EXISTS endereco (
                        rua TEXT,
                        numero INT,
                        cidade TEXT,
                        estado TEXT,
                        cep TEXT
                    );");

                // Criar tabela usando UDT
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS clientes (
                        id UUID PRIMARY KEY,
                        nome TEXT,
                        endereco_principal endereco,
                        enderecos_alternativos LIST<endereco>
                    );");

                // Inserir dados com UDT
                var clienteId = Guid.NewGuid();
                await session.ExecuteAsync(new SimpleStatement(@"
                    INSERT INTO clientes (id, nome, endereco_principal, enderecos_alternativos)
                    VALUES (?, ?, ?, ?)",
                    clienteId,
                    "Maria Santos",
                    new
                    {
                        rua = "Rua das Flores",
                        numero = 123,
                        cidade = "São Paulo",
                        estado = "SP",
                        cep = "01234-567"
                    },
                    new List<object>
                    {
                        new { rua = "Rua Comercial", numero = 456, cidade = "São Paulo", estado = "SP", cep = "01234-890" }
                    }));

                Console.WriteLine("✅ UDT criado e utilizado com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro com UDT: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 8: Materialized Views
        /// </summary>
        public async Task Exemplo8_MaterializedViewsAsync()
        {
            Console.WriteLine("\n👁️ === EXEMPLO 8: MATERIALIZED VIEWS ===\n");

            try
            {
                // Criar materialized view
                await session.ExecuteAsync(@"
                    CREATE MATERIALIZED VIEW IF NOT EXISTS produtos_por_categoria AS
                    SELECT categoria, id, nome, preco, marca
                    FROM produtos
                    WHERE categoria IS NOT NULL AND id IS NOT NULL
                    PRIMARY KEY (categoria, id);");

                // Consultar materialized view
                var produtosPorCategoria = await session.ExecuteAsync(
                    "SELECT * FROM produtos_por_categoria WHERE categoria = ?",
                    "Eletrônicos");

                Console.WriteLine("📊 Produtos por categoria (Materialized View):");
                foreach (var row in produtosPorCategoria)
                {
                    Console.WriteLine($"  - {row.GetValue<string>("nome")}: R$ {row.GetValue<decimal>("preco")}");
                }

                Console.WriteLine("✅ Materialized View criada e consultada com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro com Materialized View: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 9: Time-Series Data
        /// </summary>
        public async Task Exemplo9_TimeSeriesAsync()
        {
            Console.WriteLine("\n⏰ === EXEMPLO 9: TIME-SERIES DATA ===\n");

            try
            {
                // Criar tabela para dados de telemetria
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS telemetria (
                        sensor_id UUID,
                        timestamp TIMESTAMP,
                        valor DOUBLE,
                        tipo_medicao TEXT,
                        unidade TEXT,
                        PRIMARY KEY (sensor_id, timestamp)
                    ) WITH CLUSTERING ORDER BY (timestamp DESC);");

                // Inserir dados de telemetria
                var sensorId = Guid.NewGuid();
                var timestamp = DateTimeOffset.UtcNow;
                
                for (int i = 0; i < 10; i++)
                {
                    await session.ExecuteAsync(new SimpleStatement(@"
                        INSERT INTO telemetria (sensor_id, timestamp, valor, tipo_medicao, unidade)
                        VALUES (?, ?, ?, ?, ?)",
                        sensorId,
                        timestamp.AddMinutes(-i),
                        new Random().NextDouble() * 100,
                        "temperatura",
                        "celsius"));
                }

                // Consultar dados de telemetria
                var dadosTelemetria = await session.ExecuteAsync(
                    "SELECT * FROM telemetria WHERE sensor_id = ? ORDER BY timestamp DESC LIMIT 5",
                    sensorId);

                Console.WriteLine("🌡️ Últimas 5 medições de temperatura:");
                foreach (var row in dadosTelemetria)
                {
                    Console.WriteLine($"  - {row.GetValue<DateTimeOffset>("timestamp")}: " +
                                    $"{row.GetValue<double>("valor"):F2} {row.GetValue<string>("unidade")}");
                }

                Console.WriteLine("✅ Dados de time-series inseridos e consultados com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro com time-series: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 10: Performance e Tuning
        /// </summary>
        public async Task Exemplo10_PerformanceTuningAsync()
        {
            Console.WriteLine("\n⚡ === EXEMPLO 10: PERFORMANCE E TUNING ===\n");

            try
            {
                // Criar tabela otimizada para leitura
                await session.ExecuteAsync(@"
                    CREATE TABLE IF NOT EXISTS produtos_otimizado (
                        categoria TEXT,
                        marca TEXT,
                        id UUID,
                        nome TEXT,
                        preco DECIMAL,
                        ativo BOOLEAN,
                        PRIMARY KEY (categoria, marca, id)
                    ) WITH CLUSTERING ORDER BY (marca ASC, id ASC);");

                // Inserir dados na tabela otimizada
                var categorias = new[] { "Eletrônicos", "Informática", "Games" };
                var marcas = new[] { "TechBrand", "GameCorp", "TechPro" };

                foreach (var categoria in categorias)
                {
                    foreach (var marca in marcas)
                    {
                        for (int i = 0; i < 3; i++)
                        {
                            await session.ExecuteAsync(new SimpleStatement(@"
                                INSERT INTO produtos_otimizado (categoria, marca, id, nome, preco, ativo)
                                VALUES (?, ?, ?, ?, ?, ?)",
                                categoria,
                                marca,
                                Guid.NewGuid(),
                                $"Produto {marca} {i + 1}",
                                99.99m + (i * 50),
                                true));
                        }
                    }
                }

                // Consulta otimizada (usa partition key e clustering columns)
                var produtosOtimizados = await session.ExecuteAsync(
                    "SELECT * FROM produtos_otimizado WHERE categoria = ? AND marca = ?",
                    "Eletrônicos", "TechBrand");

                Console.WriteLine($"📊 Produtos encontrados na consulta otimizada: {produtosOtimizados.Count()}");

                // Analisar performance com tracing
                var statement = new SimpleStatement("SELECT * FROM produtos_otimizado WHERE categoria = ?", "Eletrônicos");
                statement.EnableTracing();

                var result = await session.ExecuteAsync(statement);
                var trace = await result.GetExecutionInfoAsync().QueryTrace;

                if (trace != null)
                {
                    Console.WriteLine($"⏱️ Tempo de execução: {trace.Duration.TotalMilliseconds}ms");
                    Console.WriteLine($"📊 Coordenador: {trace.Coordinator}");
                    Console.WriteLine($"🏗️ Eventos: {trace.Events.Count}");
                }

                Console.WriteLine("✅ Performance tuning realizado com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro no performance tuning: {ex.Message}");
            }
        }

        /// <summary>
        /// Fechar conexão
        /// </summary>
        public void Fechar()
        {
            session?.Dispose();
            Console.WriteLine("✅ Conexão fechada");
        }
    }

    /// <summary>
    /// Classe principal do programa
    /// </summary>
    class Program
    {
        static async Task Main(string[] args)
        {
            var cassandra = new CassandraExamples();

            try
            {
                await cassandra.ConectarAsync();
                await cassandra.Exemplo1_CriarSchemaAsync();
                await cassandra.Exemplo2_InserirDadosAsync();
                await cassandra.Exemplo3_ConsultasAsync();
                await cassandra.Exemplo4_AtualizacoesAsync();
                await cassandra.Exemplo5_BatchOperationsAsync();
                await cassandra.Exemplo6_PreparedStatementsAsync();
                await cassandra.Exemplo7_UserDefinedTypesAsync();
                await cassandra.Exemplo8_MaterializedViewsAsync();
                await cassandra.Exemplo9_TimeSeriesAsync();
                await cassandra.Exemplo10_PerformanceTuningAsync();

                Console.WriteLine("\n✅ Todos os exemplos executados com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro geral: {ex.Message}");
            }
            finally
            {
                cassandra.Fechar();
            }

            Console.WriteLine("\nPressione qualquer tecla para sair...");
            Console.ReadKey();
        }
    }
}
