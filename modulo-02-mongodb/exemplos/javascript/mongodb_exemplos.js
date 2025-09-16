/**
 * Exemplos Práticos MongoDB com JavaScript/Node.js
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do MongoDB usando JavaScript
 */

const { MongoClient, ObjectId } = require('mongodb');

class MongoDBExamples {
    constructor() {
        this.client = null;
        this.db = null;
        this.collection = null;
    }

    // Conectar ao MongoDB
    async conectar() {
        try {
            this.client = new MongoClient('mongodb://admin:password123@localhost:27017/curso_nosql?authSource=admin');
            await this.client.connect();
            this.db = this.client.db('curso_nosql');
            this.collection = this.db.collection('produtos');
            console.log('✅ Conectado ao MongoDB com sucesso!');
        } catch (error) {
            console.error('❌ Erro ao conectar ao MongoDB:', error);
        }
    }

    // Exemplo 1: Tipos de Dados BSON
    async exemploTiposBSON() {
        console.log('\n📊 === EXEMPLO 1: TIPOS DE DADOS BSON ===');
        
        const produtoCompleto = {
            // Tipos primitivos
            nome: "Smartphone XYZ",                    // String
            preco: 1299.99,                           // Number (Double)
            quantidade: NumberInt(50),                 // NumberInt
            codigo_barras: NumberLong(123456789012345), // NumberLong
            ativo: true,                              // Boolean
            
            // Tipos especiais MongoDB
            _id: new ObjectId(),                      // ObjectId
            data_cadastro: new Date(),                // Date
            imagem: Buffer.from("dados_binarios"),    // Binary
            codigo_promocao: "ABC123",               // String
            
            // Tipos compostos
            especificacoes: {                         // Embedded Document
                tela: "6.1 polegadas",
                memoria: "128GB",
                ram: "8GB",
                sistema: "Android 13"
            },
            
            cores: ["Preto", "Branco", "Azul"],       // Array
            
            // Tipos avançados
            localizacao: {                            // GeoJSON
                type: "Point",
                coordinates: [-23.5505, -46.6333]    // [longitude, latitude]
            },
            
            tags: ["smartphone", "android", "camera"], // Array de strings
            
            // Decimal para precisão monetária
            preco_promocional: NumberDecimal("999.99"),
            
            // Timestamp
            ultima_atualizacao: new Date(),
            
            // Campos condicionais
            desconto: null,                           // Null
            
            // Metadata
            metadata: {
                fonte: "api",
                processado: true,
                versao: 1
            }
        };

        try {
            const resultado = await this.collection.insertOne(produtoCompleto);
            console.log('✅ Produto inserido com ID:', resultado.insertedId);
            
            // Buscar o documento inserido
            const produto = await this.collection.findOne({_id: resultado.insertedId});
            console.log('📄 Produto encontrado:', JSON.stringify(produto, null, 2));
            
        } catch (error) {
            console.error('❌ Erro ao inserir produto:', error);
        }
    }

    // Exemplo 2: Operações CRUD com Tipos Específicos
    async exemploCRUD() {
        console.log('\n🔄 === EXEMPLO 2: OPERAÇÕES CRUD ===');
        
        // CREATE - Criar múltiplos produtos
        const produtos = [
            {
                nome: "Notebook Gamer",
                preco: NumberDecimal("2999.99"),
                categoria: "Informática",
                especificacoes: {
                    processador: "Intel i7",
                    memoria_ram: "16GB",
                    placa_video: "RTX 3060"
                },
                tags: ["gamer", "notebook", "performance"],
                estoque: {
                    armazem_sp: NumberInt(10),
                    armazem_rj: NumberInt(5)
                },
                data_cadastro: new Date()
            },
            {
                nome: "Tablet Pro",
                preco: NumberDecimal("899.99"),
                categoria: "Informática",
                especificacoes: {
                    tela: "10.9 polegadas",
                    memoria: "256GB",
                    sistema: "iPadOS"
                },
                tags: ["tablet", "apple", "produtividade"],
                estoque: {
                    armazem_sp: NumberInt(15),
                    armazem_rj: NumberInt(8)
                },
                data_cadastro: new Date()
            }
        ];

        try {
            const resultado = await this.collection.insertMany(produtos);
            console.log('✅ Produtos inseridos:', resultado.insertedIds);
        } catch (error) {
            console.error('❌ Erro ao inserir produtos:', error);
        }

        // READ - Buscar produtos com filtros específicos
        const produtosEncontrados = await this.collection.find({
            "especificacoes.memoria_ram": { $exists: true }, // Campo existe
            preco: { $gte: NumberDecimal("500") },           // Preço maior ou igual
            tags: { $in: ["gamer", "apple"] }                // Tags contém
        }).toArray();

        console.log('🔍 Produtos encontrados:', produtosEncontrados.length);

        // UPDATE - Atualizar com operadores específicos
        await this.collection.updateMany(
            { categoria: "Informática" },
            {
                $set: {
                    categoria: "Eletrônicos",
                    ultima_atualizacao: new Date()
                },
                $inc: { "estoque.armazem_sp": NumberInt(5) } // Incrementar estoque
            }
        );

        console.log('✅ Produtos atualizados');

        // DELETE - Remover produtos inativos
        const resultadoDelete = await this.collection.deleteMany({
            ativo: { $ne: true } // Diferente de true
        });

        console.log('🗑️ Produtos removidos:', resultadoDelete.deletedCount);
    }

    // Exemplo 3: Agregações com Tipos de Dados
    async exemploAgregacoes() {
        console.log('\n📈 === EXEMPLO 3: AGREGAÇÕES ===');
        
        const pipeline = [
            // Fase 1: Filtrar produtos ativos
            {
                $match: {
                    ativo: { $ne: false }
                }
            },
            
            // Fase 2: Adicionar campo calculado
            {
                $addFields: {
                    preco_formatado: {
                        $concat: ["R$ ", { $toString: "$preco" }]
                    },
                    dias_desde_cadastro: {
                        $divide: [
                            { $subtract: [new Date(), "$data_cadastro"] },
                            1000 * 60 * 60 * 24
                        ]
                    }
                }
            },
            
            // Fase 3: Agrupar por categoria
            {
                $group: {
                    _id: "$categoria",
                    total_produtos: { $sum: 1 },
                    preco_medio: { $avg: "$preco" },
                    preco_maximo: { $max: "$preco" },
                    preco_minimo: { $min: "$preco" },
                    produtos: {
                        $push: {
                            nome: "$nome",
                            preco: "$preco",
                            tags: "$tags"
                        }
                    }
                }
            },
            
            // Fase 4: Ordenar por total de produtos
            {
                $sort: { total_produtos: -1 }
            },
            
            // Fase 5: Limitar resultados
            {
                $limit: 5
            }
        ];

        try {
            const resultados = await this.collection.aggregate(pipeline).toArray();
            console.log('📊 Resultados da agregação:');
            console.log(JSON.stringify(resultados, null, 2));
        } catch (error) {
            console.error('❌ Erro na agregação:', error);
        }
    }

    // Exemplo 4: Índices para Performance
    async exemploIndices() {
        console.log('\n⚡ === EXEMPLO 4: ÍNDICES ===');
        
        try {
            // Criar índice simples
            await this.collection.createIndex({ nome: 1 });
            console.log('✅ Índice criado: nome');
            
            // Criar índice composto
            await this.collection.createIndex({ categoria: 1, preco: -1 });
            console.log('✅ Índice composto criado: categoria + preco');
            
            // Criar índice de texto para busca
            await this.collection.createIndex({ 
                nome: "text", 
                descricao: "text",
                tags: "text" 
            });
            console.log('✅ Índice de texto criado');
            
            // Criar índice geoespacial
            await this.collection.createIndex({ localizacao: "2dsphere" });
            console.log('✅ Índice geoespacial criado');
            
            // Criar índice TTL (Time To Live)
            await this.collection.createIndex(
                { data_cadastro: 1 }, 
                { expireAfterSeconds: 86400 } // 24 horas
            );
            console.log('✅ Índice TTL criado');
            
            // Listar todos os índices
            const indices = await this.collection.indexes();
            console.log('📋 Índices existentes:', indices.length);
            
        } catch (error) {
            console.error('❌ Erro ao criar índices:', error);
        }
    }

    // Exemplo 5: Transações (ACID)
    async exemploTransacoes() {
        console.log('\n🔒 === EXEMPLO 5: TRANSAÇÕES ===');
        
        const session = this.client.startSession();
        
        try {
            await session.withTransaction(async () => {
                // Operação 1: Criar produto
                const produto = await this.collection.insertOne({
                    nome: "Produto Transacional",
                    preco: NumberDecimal("100.00"),
                    estoque: { total: NumberInt(10) },
                    data_cadastro: new Date()
                }, { session });
                
                console.log('✅ Produto criado na transação');
                
                // Operação 2: Atualizar estoque
                await this.collection.updateOne(
                    { _id: produto.insertedId },
                    { $inc: { "estoque.total": NumberInt(-1) } },
                    { session }
                );
                
                console.log('✅ Estoque atualizado na transação');
                
                // Operação 3: Criar log
                await this.db.collection('logs').insertOne({
                    produto_id: produto.insertedId,
                    acao: "venda",
                    quantidade: 1,
                    timestamp: new Date()
                }, { session });
                
                console.log('✅ Log criado na transação');
            });
            
            console.log('✅ Transação concluída com sucesso!');
            
        } catch (error) {
            console.error('❌ Erro na transação:', error);
        } finally {
            await session.endSession();
        }
    }

    // Exemplo 6: Busca Geográfica
    async exemploBuscaGeografica() {
        console.log('\n🌍 === EXEMPLO 6: BUSCA GEOGRÁFICA ===');
        
        // Inserir produtos com localização
        await this.collection.insertMany([
            {
                nome: "Loja Centro",
                tipo: "loja",
                localizacao: {
                    type: "Point",
                    coordinates: [-23.5505, -46.6333] // São Paulo
                },
                endereco: "Centro, São Paulo"
            },
            {
                nome: "Loja Zona Sul",
                tipo: "loja",
                localizacao: {
                    type: "Point",
                    coordinates: [-23.5614, -46.6565] // Zona Sul SP
                },
                endereco: "Zona Sul, São Paulo"
            }
        ]);

        // Buscar lojas próximas (raio de 5km)
        const lojasProximas = await this.collection.find({
            localizacao: {
                $near: {
                    $geometry: {
                        type: "Point",
                        coordinates: [-23.5505, -46.6333]
                    },
                    $maxDistance: 5000 // 5km em metros
                }
            },
            tipo: "loja"
        }).toArray();

        console.log('🏪 Lojas próximas encontradas:', lojasProximas.length);
    }

    // Fechar conexão
    async fechar() {
        if (this.client) {
            await this.client.close();
            console.log('✅ Conexão fechada');
        }
    }
}

// Executar exemplos
async function executarExemplos() {
    const mongoDB = new MongoDBExamples();
    
    try {
        await mongoDB.conectar();
        await mongoDB.exemploTiposBSON();
        await mongoDB.exemploCRUD();
        await mongoDB.exemploAgregacoes();
        await mongoDB.exemploIndices();
        await mongoDB.exemploTransacoes();
        await mongoDB.exemploBuscaGeografica();
        
    } catch (error) {
        console.error('❌ Erro geral:', error);
    } finally {
        await mongoDB.fechar();
    }
}

// Executar se chamado diretamente
if (require.main === module) {
    executarExemplos();
}

module.exports = MongoDBExamples;
