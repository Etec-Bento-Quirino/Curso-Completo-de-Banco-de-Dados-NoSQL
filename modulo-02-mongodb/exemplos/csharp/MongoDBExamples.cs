/**
 * Exemplos Práticos MongoDB com C#
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do MongoDB usando C#
 */

using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using MongoDB.Bson;
using MongoDB.Bson.Serialization.Attributes;
using MongoDB.Driver;

namespace MongoDBExamples
{
    /// <summary>
    /// Classe principal para exemplos do MongoDB
    /// </summary>
    public class MongoDBExamples
    {
        private IMongoClient client;
        private IMongoDatabase database;
        private IMongoCollection<Produto> produtosCollection;
        private IMongoCollection<Usuario> usuariosCollection;

        /// <summary>
        /// Conectar ao MongoDB
        /// </summary>
        public async Task ConectarAsync()
        {
            try
            {
                // String de conexão
                client = new MongoClient("mongodb://admin:password123@localhost:27017/curso_nosql?authSource=admin");
                database = client.GetDatabase("curso_nosql");
                
                produtosCollection = database.GetCollection<Produto>("produtos");
                usuariosCollection = database.GetCollection<Usuario>("usuarios");
                
                Console.WriteLine("✅ Conectado ao MongoDB com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao conectar ao MongoDB: {ex.Message}");
                throw;
            }
        }

        /// <summary>
        /// Exemplo 1: Tipos de Dados BSON
        /// </summary>
        public async Task Exemplo1_TiposBSONAsync()
        {
            Console.WriteLine("\n📊 === EXEMPLO 1: TIPOS DE DADOS BSON ===\n");

            try
            {
                var produto = new Produto
                {
                    Nome = "Smartphone XYZ Pro",
                    Descricao = "Smartphone com câmera de 48MP",
                    Preco = 1299.99m,
                    Quantidade = 50,
                    CodigoBarras = 123456789012345,
                    Ativo = true,
                    DataCadastro = DateTime.UtcNow,
                    Especificacoes = new Dictionary<string, object>
                    {
                        { "tela", "6.1 polegadas" },
                        { "memoria", "128GB" },
                        { "ram", "8GB" },
                        { "sistema", "Android 13" }
                    },
                    Cores = new List<string> { "Preto", "Branco", "Azul" },
                    Tags = new List<string> { "smartphone", "android", "camera" },
                    Estoque = new Dictionary<string, int>
                    {
                        { "armazem_sp", 50 },
                        { "armazem_rj", 30 },
                        { "armazem_mg", 20 }
                    },
                    Localizacao = new Localizacao
                    {
                        Type = "Point",
                        Coordinates = new double[] { -46.6333, -23.5505 } // [longitude, latitude]
                    },
                    PrecoPromocional = 999.99m,
                    UltimaAtualizacao = DateTime.UtcNow,
                    Desconto = null,
                    Metadata = new Dictionary<string, object>
                    {
                        { "fonte", "api" },
                        { "processado", true },
                        { "versao", 1 }
                    }
                };

                await produtosCollection.InsertOneAsync(produto);
                Console.WriteLine($"✅ Produto inserido com ID: {produto.Id}");

                // Buscar o documento inserido
                var produtoEncontrado = await produtosCollection.Find(p => p.Id == produto.Id).FirstOrDefaultAsync();
                if (produtoEncontrado != null)
                {
                    Console.WriteLine($"📄 Produto encontrado: {produtoEncontrado.Nome}");
                    Console.WriteLine($"   Preço: R$ {produtoEncontrado.Preco}");
                    Console.WriteLine($"   Especificações: {string.Join(", ", produtoEncontrado.Especificacoes)}");
                }

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao inserir produto: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 2: Operações CRUD com Tipos Específicos
        /// </summary>
        public async Task Exemplo2_OperacoesCRUDAsync()
        {
            Console.WriteLine("\n🔄 === EXEMPLO 2: OPERAÇÕES CRUD ===\n");

            try
            {
                // CREATE - Criar múltiplos produtos
                var produtos = new List<Produto>
                {
                    new Produto
                    {
                        Nome = "Notebook Gamer",
                        Preco = 2999.99m,
                        Categoria = "Informática",
                        Especificacoes = new Dictionary<string, object>
                        {
                            { "processador", "Intel i7" },
                            { "memoria_ram", "16GB" },
                            { "placa_video", "RTX 3060" }
                        },
                        Tags = new List<string> { "gamer", "notebook", "performance" },
                        Estoque = new Dictionary<string, int>
                        {
                            { "armazem_sp", 10 },
                            { "armazem_rj", 5 }
                        },
                        DataCadastro = DateTime.UtcNow
                    },
                    new Produto
                    {
                        Nome = "Tablet Pro",
                        Preco = 899.99m,
                        Categoria = "Informática",
                        Especificacoes = new Dictionary<string, object>
                        {
                            { "tela", "10.9 polegadas" },
                            { "memoria", "256GB" },
                            { "sistema", "iPadOS" }
                        },
                        Tags = new List<string> { "tablet", "apple", "produtividade" },
                        Estoque = new Dictionary<string, int>
                        {
                            { "armazem_sp", 15 },
                            { "armazem_rj", 8 }
                        },
                        DataCadastro = DateTime.UtcNow
                    }
                };

                await produtosCollection.InsertManyAsync(produtos);
                Console.WriteLine($"✅ {produtos.Count} produtos inseridos");

                // READ - Buscar produtos com filtros específicos
                var produtosEncontrados = await produtosCollection
                    .Find(p => p.Especificacoes.ContainsKey("memoria_ram") && p.Preco >= 500)
                    .ToListAsync();

                Console.WriteLine($"🔍 Produtos encontrados: {produtosEncontrados.Count}");

                // Buscar por categoria
                var produtosCategoria = await produtosCollection
                    .Find(p => p.Categoria == "Informática")
                    .ToListAsync();

                Console.WriteLine($"📦 Produtos da categoria Informática: {produtosCategoria.Count}");

                // UPDATE - Atualizar com operadores específicos
                var updateResult = await produtosCollection.UpdateManyAsync(
                    p => p.Categoria == "Informática",
                    Builders<Produto>.Update
                        .Set(p => p.Categoria, "Eletrônicos")
                        .Set(p => p.UltimaAtualizacao, DateTime.UtcNow)
                        .Inc(p => p.Estoque["armazem_sp"], 5)
                );

                Console.WriteLine($"✅ {updateResult.ModifiedCount} produtos atualizados");

                // DELETE - Remover produtos inativos
                var deleteResult = await produtosCollection.DeleteManyAsync(p => p.Ativo == false);
                Console.WriteLine($"🗑️ {deleteResult.DeletedCount} produtos removidos");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro nas operações CRUD: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 3: Agregações com Tipos de Dados
        /// </summary>
        public async Task Exemplo3_AgregacoesAsync()
        {
            Console.WriteLine("\n📈 === EXEMPLO 3: AGREGAÇÕES ===\n");

            try
            {
                var pipeline = new[]
                {
                    new BsonDocument("$match", new BsonDocument("ativo", new BsonDocument("$ne", false))),
                    new BsonDocument("$addFields", new BsonDocument
                    {
                        { "preco_formatado", new BsonDocument("$concat", new BsonArray { "R$ ", new BsonDocument("$toString", "$preco") }) },
                        { "dias_desde_cadastro", new BsonDocument("$divide", new BsonArray 
                            { 
                                new BsonDocument("$subtract", new BsonArray { DateTime.UtcNow, "$dataCadastro" }),
                                1000 * 60 * 60 * 24
                            })
                        }
                    }),
                    new BsonDocument("$group", new BsonDocument
                    {
                        { "_id", "$categoria" },
                        { "total_produtos", new BsonDocument("$sum", 1) },
                        { "preco_medio", new BsonDocument("$avg", "$preco") },
                        { "preco_maximo", new BsonDocument("$max", "$preco") },
                        { "preco_minimo", new BsonDocument("$min", "$preco") },
                        { "produtos", new BsonDocument("$push", new BsonDocument
                            {
                                { "nome", "$nome" },
                                { "preco", "$preco" },
                                { "tags", "$tags" }
                            })
                        }
                    }),
                    new BsonDocument("$sort", new BsonDocument("total_produtos", -1)),
                    new BsonDocument("$limit", 5)
                };

                var resultados = await produtosCollection.Aggregate<BsonDocument>(pipeline).ToListAsync();
                
                Console.WriteLine("📊 Resultados da agregação:");
                foreach (var resultado in resultados)
                {
                    Console.WriteLine($"  Categoria: {resultado["_id"]}");
                    Console.WriteLine($"  Total: {resultado["total_produtos"]}");
                    Console.WriteLine($"  Preço médio: R$ {resultado["preco_medio"]}");
                    Console.WriteLine($"  Preço máximo: R$ {resultado["preco_maximo"]}");
                    Console.WriteLine($"  Preço mínimo: R$ {resultado["preco_minimo"]}");
                    Console.WriteLine();
                }

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro na agregação: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 4: Índices para Performance
        /// </summary>
        public async Task Exemplo4_IndicesAsync()
        {
            Console.WriteLine("\n⚡ === EXEMPLO 4: ÍNDICES ===\n");

            try
            {
                // Criar índice simples
                var indexNome = Builders<Produto>.IndexKeys.Ascending(p => p.Nome);
                await produtosCollection.Indexes.CreateOneAsync(new CreateIndexModel<Produto>(indexNome));
                Console.WriteLine("✅ Índice criado: nome");

                // Criar índice composto
                var indexComposto = Builders<Produto>.IndexKeys
                    .Ascending(p => p.Categoria)
                    .Descending(p => p.Preco);
                await produtosCollection.Indexes.CreateOneAsync(new CreateIndexModel<Produto>(indexComposto));
                Console.WriteLine("✅ Índice composto criado: categoria + preco");

                // Criar índice de texto para busca
                var indexTexto = Builders<Produto>.IndexKeys
                    .Text(p => p.Nome)
                    .Text(p => p.Descricao)
                    .Text(p => p.Tags);
                await produtosCollection.Indexes.CreateOneAsync(new CreateIndexModel<Produto>(indexTexto));
                Console.WriteLine("✅ Índice de texto criado");

                // Criar índice geoespacial
                var indexGeo = Builders<Produto>.IndexKeys.Geo2DSphere(p => p.Localizacao);
                await produtosCollection.Indexes.CreateOneAsync(new CreateIndexModel<Produto>(indexGeo));
                Console.WriteLine("✅ Índice geoespacial criado");

                // Criar índice TTL (Time To Live)
                var indexTTL = Builders<Produto>.IndexKeys.Ascending(p => p.DataCadastro);
                var ttlOptions = new CreateIndexOptions { ExpireAfter = TimeSpan.FromDays(30) };
                await produtosCollection.Indexes.CreateOneAsync(new CreateIndexModel<Produto>(indexTTL, ttlOptions));
                Console.WriteLine("✅ Índice TTL criado (30 dias)");

                // Listar todos os índices
                var indices = await produtosCollection.Indexes.ListAsync();
                var indicesList = await indices.ToListAsync();
                Console.WriteLine($"📋 Índices existentes: {indicesList.Count}");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro ao criar índices: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 5: Transações (ACID)
        /// </summary>
        public async Task Exemplo5_TransacoesAsync()
        {
            Console.WriteLine("\n🔒 === EXEMPLO 5: TRANSAÇÕES ===\n");

            using var session = await client.StartSessionAsync();
            try
            {
                await session.WithTransactionAsync(async (s, ct) =>
                {
                    // Operação 1: Criar produto
                    var produto = new Produto
                    {
                        Nome = "Produto Transacional",
                        Preco = 100.00m,
                        Estoque = new Dictionary<string, int> { { "total", 10 } },
                        DataCadastro = DateTime.UtcNow
                    };

                    await produtosCollection.InsertOneAsync(s, produto, cancellationToken: ct);
                    Console.WriteLine("✅ Produto criado na transação");

                    // Operação 2: Atualizar estoque
                    var update = Builders<Produto>.Update.Inc(p => p.Estoque["total"], -1);
                    await produtosCollection.UpdateOneAsync(s, p => p.Id == produto.Id, update, cancellationToken: ct);
                    Console.WriteLine("✅ Estoque atualizado na transação");

                    // Operação 3: Criar usuário
                    var usuario = new Usuario
                    {
                        Nome = "Usuário Teste",
                        Email = "teste@email.com",
                        DataCadastro = DateTime.UtcNow
                    };

                    await usuariosCollection.InsertOneAsync(s, usuario, cancellationToken: ct);
                    Console.WriteLine("✅ Usuário criado na transação");

                    return "Transação concluída";
                });

                Console.WriteLine("✅ Transação concluída com sucesso!");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro na transação: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 6: Busca Geográfica
        /// </summary>
        public async Task Exemplo6_BuscaGeograficaAsync()
        {
            Console.WriteLine("\n🌍 === EXEMPLO 6: BUSCA GEOGRÁFICA ===\n");

            try
            {
                // Inserir produtos com localização
                var produtosComLocalizacao = new List<Produto>
                {
                    new Produto
                    {
                        Nome = "Loja Centro",
                        Tipo = "loja",
                        Localizacao = new Localizacao
                        {
                            Type = "Point",
                            Coordinates = new double[] { -46.6333, -23.5505 } // São Paulo
                        },
                        Endereco = "Centro, São Paulo"
                    },
                    new Produto
                    {
                        Nome = "Loja Zona Sul",
                        Tipo = "loja",
                        Localizacao = new Localizacao
                        {
                            Type = "Point",
                            Coordinates = new double[] { -46.6565, -23.5614 } // Zona Sul SP
                        },
                        Endereco = "Zona Sul, São Paulo"
                    }
                };

                await produtosCollection.InsertManyAsync(produtosComLocalizacao);

                // Buscar lojas próximas (raio de 5km)
                var pontoReferencia = new BsonDocument
                {
                    { "type", "Point" },
                    { "coordinates", new BsonArray { -46.6333, -23.5505 } }
                };

                var filtroGeo = Builders<Produto>.Filter.Near(
                    p => p.Localizacao,
                    pontoReferencia,
                    5000 // 5km em metros
                );

                var lojasProximas = await produtosCollection
                    .Find(filtroGeo & Builders<Produto>.Filter.Eq(p => p.Tipo, "loja"))
                    .ToListAsync();

                Console.WriteLine($"🏪 Lojas próximas encontradas: {lojasProximas.Count}");
                foreach (var loja in lojasProximas)
                {
                    Console.WriteLine($"  - {loja.Nome}: {loja.Endereco}");
                }

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro na busca geográfica: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 7: Busca de Texto Completo
        /// </summary>
        public async Task Exemplo7_BuscaTextoCompletoAsync()
        {
            Console.WriteLine("\n🔍 === EXEMPLO 7: BUSCA DE TEXTO COMPLETO ===\n");

            try
            {
                // Busca de texto simples
                var filtroTexto = Builders<Produto>.Filter.Text("smartphone android");
                var produtosTexto = await produtosCollection.Find(filtroTexto).ToListAsync();

                Console.WriteLine($"🔍 Produtos encontrados com busca de texto: {produtosTexto.Count}");

                // Busca de texto com score de relevância
                var produtosComScore = await produtosCollection
                    .Find(filtroTexto)
                    .Project<BsonDocument>(Builders<Produto>.Projection
                        .Include(p => p.Nome)
                        .Include(p => p.Descricao)
                        .Meta("score", "textScore"))
                    .Sort(Builders<BsonDocument>.Sort.Meta("textScore", SortDirection.Descending))
                    .ToListAsync();

                Console.WriteLine("📊 Produtos ordenados por relevância:");
                foreach (var produto in produtosComScore)
                {
                    Console.WriteLine($"  - {produto["nome"]} (score: {produto["score"]})");
                }

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro na busca de texto: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 8: Bulk Operations
        /// </summary>
        public async Task Exemplo8_BulkOperationsAsync()
        {
            Console.WriteLine("\n📦 === EXEMPLO 8: BULK OPERATIONS ===\n");

            try
            {
                var bulkOps = new List<WriteModel<Produto>>();

                // Operações de inserção
                var novosProdutos = new List<Produto>
                {
                    new Produto { Nome = "Produto Bulk 1", Preco = 99.99m, Categoria = "Teste" },
                    new Produto { Nome = "Produto Bulk 2", Preco = 199.99m, Categoria = "Teste" }
                };

                foreach (var produto in novosProdutos)
                {
                    bulkOps.Add(new InsertOneModel<Produto>(produto));
                }

                // Operações de atualização
                var update = Builders<Produto>.Update.Set(p => p.Categoria, "Eletrônicos");
                bulkOps.Add(new UpdateManyModel<Produto>(
                    Builders<Produto>.Filter.Eq(p => p.Categoria, "Teste"),
                    update));

                // Operações de exclusão
                bulkOps.Add(new DeleteManyModel<Produto>(
                    Builders<Produto>.Filter.Eq(p => p.Preco, 99.99m)));

                // Executar bulk
                var resultado = await produtosCollection.BulkWriteAsync(bulkOps);

                Console.WriteLine($"✅ Bulk operations executadas:");
                Console.WriteLine($"  - Inserções: {resultado.InsertedCount}");
                Console.WriteLine($"  - Atualizações: {resultado.ModifiedCount}");
                Console.WriteLine($"  - Exclusões: {resultado.DeletedCount}");
                Console.WriteLine($"  - Total: {bulkOps.Count} operações");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro nas bulk operations: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 9: Change Streams (Tempo Real)
        /// </summary>
        public async Task Exemplo9_ChangeStreamsAsync()
        {
            Console.WriteLine("\n📡 === EXEMPLO 9: CHANGE STREAMS ===\n");

            try
            {
                var pipeline = new EmptyPipelineDefinition<ChangeStreamDocument<Produto>>()
                    .Match(change => change.OperationType == ChangeStreamOperationType.Insert ||
                                   change.OperationType == ChangeStreamOperationType.Update ||
                                   change.OperationType == ChangeStreamOperationType.Delete);

                var options = new ChangeStreamOptions
                {
                    FullDocument = ChangeStreamFullDocumentOption.UpdateLookup
                };

                using var changeStream = await produtosCollection.WatchAsync(pipeline, options);

                Console.WriteLine("👂 Monitorando mudanças em tempo real...");
                Console.WriteLine("   (Pressione Ctrl+C para parar)");

                // Simular uma mudança
                var produtoTeste = new Produto
                {
                    Nome = "Produto Change Stream",
                    Preco = 299.99m,
                    DataCadastro = DateTime.UtcNow
                };

                await produtosCollection.InsertOneAsync(produtoTeste);
                Console.WriteLine("✅ Produto inserido para testar change stream");

                // Aguardar mudanças (com timeout)
                var cts = new CancellationTokenSource(TimeSpan.FromSeconds(5));
                try
                {
                    await foreach (var change in changeStream.ToAsyncEnumerable().WithCancellation(cts.Token))
                    {
                        Console.WriteLine($"📊 Mudança detectada:");
                        Console.WriteLine($"  - Operação: {change.OperationType}");
                        Console.WriteLine($"  - ID do documento: {change.DocumentKey["_id"]}");
                        
                        if (change.FullDocument != null)
                        {
                            Console.WriteLine($"  - Nome: {change.FullDocument.Nome}");
                        }
                    }
                }
                catch (OperationCanceledException)
                {
                    Console.WriteLine("⏰ Timeout atingido - change stream encerrado");
                }

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro no change stream: {ex.Message}");
            }
        }

        /// <summary>
        /// Exemplo 10: Performance e Monitoramento
        /// </summary>
        public async Task Exemplo10_PerformanceMonitoramentoAsync()
        {
            Console.WriteLine("\n⚡ === EXEMPLO 10: PERFORMANCE E MONITORAMENTO ===\n");

            try
            {
                // Medir tempo de execução
                var inicio = DateTime.Now;

                var produtos = await produtosCollection
                    .Find(p => p.Ativo == true)
                    .Limit(100)
                    .ToListAsync();

                var fim = DateTime.Now;
                var tempoExecucao = (fim - inicio).TotalMilliseconds;

                Console.WriteLine($"⏱️ Consulta executada em {tempoExecucao:F2}ms");
                Console.WriteLine($"📊 {produtos.Count} produtos encontrados");

                // Estatísticas do servidor
                var serverStats = await database.RunCommandAsync<BsonDocument>("{ serverStatus: 1 }");
                
                Console.WriteLine("\n📈 Estatísticas do servidor:");
                Console.WriteLine($"  - Versão: {serverStats["version"]}");
                Console.WriteLine($"  - Uptime: {serverStats["uptime"]} segundos");
                Console.WriteLine($"  - Conexões ativas: {serverStats["connections"]["current"]}");

                // Estatísticas da coleção
                var collStats = await database.RunCommandAsync<BsonDocument>("{ collStats: 'produtos' }");
                
                Console.WriteLine("\n📊 Estatísticas da coleção 'produtos':");
                Console.WriteLine($"  - Documentos: {collStats["count"]}");
                Console.WriteLine($"  - Tamanho: {collStats["size"]} bytes");
                Console.WriteLine($"  - Tamanho médio: {collStats["avgObjSize"]} bytes");
                Console.WriteLine($"  - Índices: {collStats["nindexes"]}");

                // Análise de performance de query
                var explainResult = await produtosCollection
                    .Find(p => p.Categoria == "Eletrônicos")
                    .ExplainAsync();

                Console.WriteLine("\n🔍 Análise de performance da query:");
                Console.WriteLine($"  - Tempo de execução: {explainResult["executionStats"]["executionTimeMillis"]}ms");
                Console.WriteLine($"  - Documentos examinados: {explainResult["executionStats"]["totalDocsExamined"]}");
                Console.WriteLine($"  - Documentos retornados: {explainResult["executionStats"]["totalDocsReturned"]}");

            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro no monitoramento: {ex.Message}");
            }
        }
    }

    /// <summary>
    /// Classe de modelo para Produto
    /// </summary>
    public class Produto
    {
        [BsonId]
        public ObjectId Id { get; set; }

        [BsonElement("nome")]
        public string Nome { get; set; }

        [BsonElement("descricao")]
        public string Descricao { get; set; }

        [BsonElement("preco")]
        [BsonRepresentation(BsonType.Decimal128)]
        public decimal Preco { get; set; }

        [BsonElement("quantidade")]
        public int Quantidade { get; set; }

        [BsonElement("codigo_barras")]
        [BsonRepresentation(BsonType.Int64)]
        public long CodigoBarras { get; set; }

        [BsonElement("ativo")]
        public bool Ativo { get; set; }

        [BsonElement("data_cadastro")]
        public DateTime DataCadastro { get; set; }

        [BsonElement("especificacoes")]
        public Dictionary<string, object> Especificacoes { get; set; }

        [BsonElement("cores")]
        public List<string> Cores { get; set; }

        [BsonElement("tags")]
        public List<string> Tags { get; set; }

        [BsonElement("estoque")]
        public Dictionary<string, int> Estoque { get; set; }

        [BsonElement("localizacao")]
        public Localizacao Localizacao { get; set; }

        [BsonElement("preco_promocional")]
        [BsonRepresentation(BsonType.Decimal128)]
        public decimal PrecoPromocional { get; set; }

        [BsonElement("ultima_atualizacao")]
        public DateTime UltimaAtualizacao { get; set; }

        [BsonElement("desconto")]
        [BsonIgnoreIfNull]
        public decimal? Desconto { get; set; }

        [BsonElement("metadata")]
        public Dictionary<string, object> Metadata { get; set; }

        [BsonElement("categoria")]
        public string Categoria { get; set; }

        [BsonElement("tipo")]
        public string Tipo { get; set; }

        [BsonElement("endereco")]
        public string Endereco { get; set; }
    }

    /// <summary>
    /// Classe de modelo para Usuario
    /// </summary>
    public class Usuario
    {
        [BsonId]
        public ObjectId Id { get; set; }

        [BsonElement("nome")]
        public string Nome { get; set; }

        [BsonElement("email")]
        public string Email { get; set; }

        [BsonElement("data_cadastro")]
        public DateTime DataCadastro { get; set; }
    }

    /// <summary>
    /// Classe de modelo para Localizacao (GeoJSON)
    /// </summary>
    public class Localizacao
    {
        [BsonElement("type")]
        public string Type { get; set; }

        [BsonElement("coordinates")]
        public double[] Coordinates { get; set; }
    }

    /// <summary>
    /// Classe principal do programa
    /// </summary>
    class Program
    {
        static async Task Main(string[] args)
        {
            var mongoDB = new MongoDBExamples();

            try
            {
                await mongoDB.ConectarAsync();
                await mongoDB.Exemplo1_TiposBSONAsync();
                await mongoDB.Exemplo2_OperacoesCRUDAsync();
                await mongoDB.Exemplo3_AgregacoesAsync();
                await mongoDB.Exemplo4_IndicesAsync();
                await mongoDB.Exemplo5_TransacoesAsync();
                await mongoDB.Exemplo6_BuscaGeograficaAsync();
                await mongoDB.Exemplo7_BuscaTextoCompletoAsync();
                await mongoDB.Exemplo8_BulkOperationsAsync();
                await mongoDB.Exemplo9_ChangeStreamsAsync();
                await mongoDB.Exemplo10_PerformanceMonitoramentoAsync();

                Console.WriteLine("\n✅ Todos os exemplos executados com sucesso!");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"❌ Erro geral: {ex.Message}");
            }

            Console.WriteLine("\nPressione qualquer tecla para sair...");
            Console.ReadKey();
        }
    }
}
