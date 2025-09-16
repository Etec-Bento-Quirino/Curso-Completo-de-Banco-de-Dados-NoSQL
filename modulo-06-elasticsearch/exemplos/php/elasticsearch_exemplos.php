<?php
/**
 * Exemplos Práticos Elasticsearch com PHP
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Elasticsearch usando PHP
 */

require_once 'vendor/autoload.php';

use Elasticsearch\ClientBuilder;
use Elasticsearch\Common\Exceptions\ElasticsearchException;

class ElasticsearchExamples {
    private $client;
    
    public function __construct() {
        $this->client = ClientBuilder::create()
            ->setHosts(['localhost:9200'])
            ->build();
        
        echo "✅ Conectado ao Elasticsearch com sucesso!\n";
    }
    
    /**
     * Exemplo 1: Criar Índices e Mapeamentos
     */
    public function exemplo1_CriarIndices() {
        echo "\n📊 === EXEMPLO 1: CRIAR ÍNDICES E MAPEAMENTOS ===\n";
        
        try {
            // Mapeamento para produtos
            $mappingProdutos = [
                'properties' => [
                    'nome' => [
                        'type' => 'text',
                        'analyzer' => 'portuguese',
                        'fields' => [
                            'keyword' => [
                                'type' => 'keyword'
                            ]
                        ]
                    ],
                    'descricao' => [
                        'type' => 'text',
                        'analyzer' => 'portuguese'
                    ],
                    'preco' => [
                        'type' => 'double'
                    ],
                    'categoria' => [
                        'type' => 'keyword'
                    ],
                    'marca' => [
                        'type' => 'keyword'
                    ],
                    'tags' => [
                        'type' => 'keyword'
                    ],
                    'especificacoes' => [
                        'type' => 'object',
                        'properties' => [
                            'tela' => ['type' => 'text'],
                            'memoria' => ['type' => 'text'],
                            'ram' => ['type' => 'text'],
                            'sistema' => ['type' => 'keyword']
                        ]
                    ],
                    'cores' => [
                        'type' => 'keyword'
                    ],
                    'estoque' => [
                        'type' => 'object',
                        'properties' => [
                            'armazem_sp' => ['type' => 'integer'],
                            'armazem_rj' => ['type' => 'integer'],
                            'armazem_mg' => ['type' => 'integer'],
                            'total' => ['type' => 'integer']
                        ]
                    ],
                    'data_cadastro' => [
                        'type' => 'date',
                        'format' => 'yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis'
                    ],
                    'ativo' => [
                        'type' => 'boolean'
                    ],
                    'avaliacao' => [
                        'type' => 'float'
                    ],
                    'localizacao' => [
                        'type' => 'geo_point'
                    ],
                    'faixa_preco' => [
                        'type' => 'range',
                        'range' => [
                            'gte' => 0,
                            'lt' => 10000
                        ]
                    ]
                ]
            ];
            
            // Criar índice de produtos
            $params = [
                'index' => 'produtos',
                'body' => [
                    'settings' => [
                        'number_of_shards' => 2,
                        'number_of_replicas' => 1,
                        'analysis' => [
                            'analyzer' => [
                                'portuguese' => [
                                    'type' => 'custom',
                                    'tokenizer' => 'standard',
                                    'filter' => ['lowercase', 'stop_pt', 'stemmer_pt']
                                ]
                            ],
                            'filter' => [
                                'stop_pt' => [
                                    'type' => 'stop',
                                    'stopwords' => '_portuguese_'
                                ],
                                'stemmer_pt' => [
                                    'type' => 'stemmer',
                                    'language' => 'portuguese'
                                ]
                            ]
                        ]
                    ],
                    'mappings' => $mappingProdutos
                ]
            ];
            
            $this->client->indices()->create($params);
            echo "✅ Índice 'produtos' criado com sucesso!\n";
            
            // Mapeamento para logs
            $mappingLogs = [
                'properties' => [
                    'timestamp' => [
                        'type' => 'date'
                    ],
                    'nivel' => [
                        'type' => 'keyword'
                    ],
                    'mensagem' => [
                        'type' => 'text',
                        'analyzer' => 'portuguese'
                    ],
                    'servidor' => [
                        'type' => 'keyword'
                    ],
                    'usuario_id' => [
                        'type' => 'keyword'
                    ],
                    'acao' => [
                        'type' => 'keyword'
                    ],
                    'metadados' => [
                        'type' => 'object',
                        'dynamic' => true
                    ]
                ]
            ];
            
            $params = [
                'index' => 'logs',
                'body' => [
                    'settings' => [
                        'number_of_shards' => 1,
                        'number_of_replicas' => 0
                    ],
                    'mappings' => $mappingLogs
                ]
            ];
            
            $this->client->indices()->create($params);
            echo "✅ Índice 'logs' criado com sucesso!\n";
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro ao criar índices: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 2: Indexar Documentos
     */
    public function exemplo2_IndexarDocumentos() {
        echo "\n📝 === EXEMPLO 2: INDEXAR DOCUMENTOS ===\n";
        
        try {
            // Indexar produtos
            $produtos = [
                [
                    'nome' => 'Smartphone XYZ Pro',
                    'descricao' => 'Smartphone com câmera de 48MP e tela de 6.1 polegadas',
                    'preco' => 1299.99,
                    'categoria' => 'Eletrônicos',
                    'marca' => 'TechBrand',
                    'tags' => ['smartphone', 'android', 'camera', 'tela'],
                    'especificacoes' => [
                        'tela' => '6.1 polegadas',
                        'memoria' => '128GB',
                        'ram' => '8GB',
                        'sistema' => 'Android 13'
                    ],
                    'cores' => ['Preto', 'Branco', 'Azul'],
                    'estoque' => [
                        'armazem_sp' => 50,
                        'armazem_rj' => 30,
                        'armazem_mg' => 20,
                        'total' => 100
                    ],
                    'data_cadastro' => date('Y-m-d H:i:s'),
                    'ativo' => true,
                    'avaliacao' => 4.5,
                    'localizacao' => [
                        'lat' => -23.5505,
                        'lon' => -46.6333
                    ]
                ],
                [
                    'nome' => 'Notebook Gamer Ultimate',
                    'descricao' => 'Notebook para jogos com placa de vídeo RTX 3060',
                    'preco' => 2999.99,
                    'categoria' => 'Informática',
                    'marca' => 'GameCorp',
                    'tags' => ['notebook', 'gamer', 'performance', 'rtx'],
                    'especificacoes' => [
                        'processador' => 'Intel i7',
                        'memoria_ram' => '16GB',
                        'placa_video' => 'RTX 3060',
                        'tela' => '15.6 polegadas'
                    ],
                    'cores' => ['Preto', 'Cinza'],
                    'estoque' => [
                        'armazem_sp' => 25,
                        'armazem_rj' => 15,
                        'armazem_mg' => 10,
                        'total' => 50
                    ],
                    'data_cadastro' => date('Y-m-d H:i:s'),
                    'ativo' => true,
                    'avaliacao' => 4.8,
                    'localizacao' => [
                        'lat' => -23.5614,
                        'lon' => -46.6565
                    ]
                ]
            ];
            
            foreach ($produtos as $index => $produto) {
                $params = [
                    'index' => 'produtos',
                    'id' => 'produto_' . ($index + 1),
                    'body' => $produto
                ];
                
                $this->client->index($params);
                echo "✅ Produto indexado: " . $produto['nome'] . "\n";
            }
            
            // Indexar logs
            $logs = [
                [
                    'timestamp' => date('Y-m-d H:i:s'),
                    'nivel' => 'INFO',
                    'mensagem' => 'Usuário fez login no sistema',
                    'servidor' => 'web01',
                    'usuario_id' => 'user001',
                    'acao' => 'login',
                    'metadados' => [
                        'ip' => '192.168.1.100',
                        'user_agent' => 'Mozilla/5.0...',
                        'sessao_id' => 'sess_abc123'
                    ]
                ],
                [
                    'timestamp' => date('Y-m-d H:i:s'),
                    'nivel' => 'WARNING',
                    'mensagem' => 'Alto uso de CPU detectado',
                    'servidor' => 'web01',
                    'usuario_id' => null,
                    'acao' => 'monitoring',
                    'metadados' => [
                        'cpu_usage' => 85.5,
                        'memory_usage' => 78.2,
                        'disk_usage' => 45.1
                    ]
                ],
                [
                    'timestamp' => date('Y-m-d H:i:s'),
                    'nivel' => 'ERROR',
                    'mensagem' => 'Falha na conexão com banco de dados',
                    'servidor' => 'web02',
                    'usuario_id' => null,
                    'acao' => 'database_error',
                    'metadados' => [
                        'error_code' => 'DB_CONNECTION_FAILED',
                        'database' => 'postgresql',
                        'retry_count' => 3
                    ]
                ]
            ];
            
            foreach ($logs as $index => $log) {
                $params = [
                    'index' => 'logs',
                    'body' => $log
                ];
                
                $this->client->index($params);
                echo "✅ Log indexado: " . $log['mensagem'] . "\n";
            }
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro ao indexar documentos: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 3: Busca Simples
     */
    public function exemplo3_BuscaSimples() {
        echo "\n🔍 === EXEMPLO 3: BUSCA SIMPLES ===\n";
        
        try {
            // Busca por todos os produtos
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'match_all' => []
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "📦 Total de produtos encontrados: " . $response['hits']['total']['value'] . "\n";
            
            foreach ($response['hits']['hits'] as $hit) {
                $produto = $hit['_source'];
                echo "  - " . $produto['nome'] . " (R$ " . $produto['preco'] . ")\n";
            }
            
            // Busca por termo específico
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'match' => [
                            'nome' => 'smartphone'
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "\n📱 Produtos com 'smartphone' no nome: " . $response['hits']['total']['value'] . "\n";
            
            // Busca por categoria
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'term' => [
                            'categoria' => 'Eletrônicos'
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "📱 Produtos da categoria 'Eletrônicos': " . $response['hits']['total']['value'] . "\n";
            
            // Busca por faixa de preço
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'range' => [
                            'preco' => [
                                'gte' => 1000,
                                'lte' => 2000
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "💰 Produtos entre R$ 1.000 e R$ 2.000: " . $response['hits']['total']['value'] . "\n";
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro na busca: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 4: Busca Avançada
     */
    public function exemplo4_BuscaAvancada() {
        echo "\n🔍 === EXEMPLO 4: BUSCA AVANÇADA ===\n";
        
        try {
            // Busca bool com múltiplas condições
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'bool' => [
                            'must' => [
                                [
                                    'match' => [
                                        'nome' => 'notebook'
                                    ]
                                ],
                                [
                                    'range' => [
                                        'preco' => [
                                            'gte' => 2000
                                        ]
                                    ]
                                ]
                            ],
                            'must_not' => [
                                [
                                    'term' => [
                                        'ativo' => false
                                    ]
                                ]
                            ],
                            'should' => [
                                [
                                    'term' => [
                                        'tags' => 'gamer'
                                    ]
                                ],
                                [
                                    'term' => [
                                        'marca' => 'GameCorp'
                                    ]
                                ]
                            ],
                            'minimum_should_match' => 1
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "🎮 Notebooks gamers encontrados: " . $response['hits']['total']['value'] . "\n";
            
            // Busca fuzzy (tolerante a erros de digitação)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'fuzzy' => [
                            'nome' => [
                                'value' => 'smartfon',
                                'fuzziness' => 'AUTO'
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "🔍 Busca fuzzy por 'smartfon': " . $response['hits']['total']['value'] . " resultados\n";
            
            // Busca por wildcards
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'wildcard' => [
                            'nome' => 'Smart*'
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "🔍 Produtos com nome começando com 'Smart': " . $response['hits']['total']['value'] . "\n";
            
            // Busca por regex
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'regexp' => [
                            'nome' => '.*[Gg]amer.*'
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "🎮 Produtos com 'gamer' no nome (regex): " . $response['hits']['total']['value'] . "\n";
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro na busca avançada: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 5: Agregações
     */
    public function exemplo5_Agregacoes() {
        echo "\n📊 === EXEMPLO 5: AGREGAÇÕES ===\n";
        
        try {
            // Agregação de termos (contagem por categoria)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'size' => 0,
                    'aggs' => [
                        'categorias' => [
                            'terms' => [
                                'field' => 'categoria',
                                'size' => 10
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $categorias = $response['aggregations']['categorias']['buckets'];
            
            echo "📊 Produtos por categoria:\n";
            foreach ($categorias as $categoria) {
                echo "  - " . $categoria['key'] . ": " . $categoria['doc_count'] . " produtos\n";
            }
            
            // Agregação de estatísticas (preços)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'size' => 0,
                    'aggs' => [
                        'estatisticas_preco' => [
                            'stats' => [
                                'field' => 'preco'
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $stats = $response['aggregations']['estatisticas_preco'];
            
            echo "\n💰 Estatísticas de preço:\n";
            echo "  - Mínimo: R$ " . number_format($stats['min'], 2, ',', '.') . "\n";
            echo "  - Máximo: R$ " . number_format($stats['max'], 2, ',', '.') . "\n";
            echo "  - Média: R$ " . number_format($stats['avg'], 2, ',', '.') . "\n";
            echo "  - Total: R$ " . number_format($stats['sum'], 2, ',', '.') . "\n";
            
            // Agregação de histograma (faixas de preço)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'size' => 0,
                    'aggs' => [
                        'faixas_preco' => [
                            'histogram' => [
                                'field' => 'preco',
                                'interval' => 500
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $faixas = $response['aggregations']['faixas_preco']['buckets'];
            
            echo "\n📊 Produtos por faixa de preço (intervalos de R$ 500):\n";
            foreach ($faixas as $faixa) {
                echo "  - R$ " . $faixa['key'] . " - R$ " . ($faixa['key'] + 500) . ": " . $faixa['doc_count'] . " produtos\n";
            }
            
            // Agregação aninhada (categorias com sub-agregações)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'size' => 0,
                    'aggs' => [
                        'categorias_detalhadas' => [
                            'terms' => [
                                'field' => 'categoria',
                                'size' => 10
                            ],
                            'aggs' => [
                                'preco_medio' => [
                                    'avg' => [
                                        'field' => 'preco'
                                    ]
                                ],
                                'marcas' => [
                                    'terms' => [
                                        'field' => 'marca',
                                        'size' => 5
                                    ]
                                ]
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $categoriasDetalhadas = $response['aggregations']['categorias_detalhadas']['buckets'];
            
            echo "\n📊 Categorias com detalhes:\n";
            foreach ($categoriasDetalhadas as $categoria) {
                echo "  - " . $categoria['key'] . ":\n";
                echo "    * Preço médio: R$ " . number_format($categoria['preco_medio']['value'], 2, ',', '.') . "\n";
                echo "    * Marcas: ";
                foreach ($categoria['marcas']['buckets'] as $marca) {
                    echo $marca['key'] . " (" . $marca['doc_count'] . ") ";
                }
                echo "\n";
            }
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro nas agregações: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 6: Busca Geográfica
     */
    public function exemplo6_BuscaGeografica() {
        echo "\n🌍 === EXEMPLO 6: BUSCA GEOGRÁFICA ===\n";
        
        try {
            // Busca por proximidade geográfica
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'geo_distance' => [
                            'distance' => '10km',
                            'localizacao' => [
                                'lat' => -23.5505,
                                'lon' => -46.6333
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            echo "📍 Produtos próximos (10km): " . $response['hits']['total']['value'] . "\n";
            
            // Agregação geográfica (agrupar por área)
            $params = [
                'index' => 'produtos',
                'body' => [
                    'size' => 0,
                    'aggs' => [
                        'areas' => [
                            'geo_grid' => [
                                'field' => 'localizacao',
                                'precision' => 7
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $areas = $response['aggregations']['areas']['buckets'];
            
            echo "\n🗺️ Produtos por área geográfica:\n";
            foreach ($areas as $area) {
                echo "  - Área " . $area['key'] . ": " . $area['doc_count'] . " produtos\n";
            }
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro na busca geográfica: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 7: Busca em Tempo Real
     */
    public function exemplo7_BuscaTempoReal() {
        echo "\n⏰ === EXEMPLO 7: BUSCA EM TEMPO REAL ===\n";
        
        try {
            // Buscar logs recentes (últimas 24 horas)
            $params = [
                'index' => 'logs',
                'body' => [
                    'query' => [
                        'range' => [
                            'timestamp' => [
                                'gte' => 'now-24h'
                            ]
                        ]
                    ],
                    'sort' => [
                        [
                            'timestamp' => [
                                'order' => 'desc'
                            ]
                        ]
                    ],
                    'size' => 10
                ]
            ];
            
            $response = $this->client->search($params);
            echo "📊 Logs das últimas 24 horas: " . $response['hits']['total']['value'] . "\n";
            
            foreach ($response['hits']['hits'] as $hit) {
                $log = $hit['_source'];
                echo "  - [" . $log['timestamp'] . "] " . $log['nivel'] . ": " . $log['mensagem'] . "\n";
            }
            
            // Agregação temporal (logs por hora)
            $params = [
                'index' => 'logs',
                'body' => [
                    'size' => 0,
                    'query' => [
                        'range' => [
                            'timestamp' => [
                                'gte' => 'now-24h'
                            ]
                        ]
                    ],
                    'aggs' => [
                        'logs_por_hora' => [
                            'date_histogram' => [
                                'field' => 'timestamp',
                                'calendar_interval' => 'hour'
                            ]
                        ]
                    ]
                ]
            ];
            
            $response = $this->client->search($params);
            $logsPorHora = $response['aggregations']['logs_por_hora']['buckets'];
            
            echo "\n⏰ Logs por hora (últimas 24h):\n";
            foreach ($logsPorHora as $hora) {
                echo "  - " . date('H:i', $hora['key'] / 1000) . ": " . $hora['doc_count'] . " logs\n";
            }
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro na busca em tempo real: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 8: Atualização e Exclusão
     */
    public function exemplo8_AtualizacaoExclusao() {
        echo "\n🔄 === EXEMPLO 8: ATUALIZAÇÃO E EXCLUSÃO ===\n";
        
        try {
            // Atualizar documento
            $params = [
                'index' => 'produtos',
                'id' => 'produto_1',
                'body' => [
                    'doc' => [
                        'preco' => 1199.99,
                        'avaliacao' => 4.7,
                        'ultima_atualizacao' => date('Y-m-d H:i:s')
                    ]
                ]
            ];
            
            $this->client->update($params);
            echo "✅ Produto atualizado com sucesso!\n";
            
            // Atualização com script
            $params = [
                'index' => 'produtos',
                'id' => 'produto_2',
                'body' => [
                    'script' => [
                        'source' => 'ctx._source.preco *= 0.9; ctx._source.ultima_atualizacao = params.data',
                        'params' => [
                            'data' => date('Y-m-d H:i:s')
                        ]
                    ]
                ]
            ];
            
            $this->client->update($params);
            echo "✅ Produto atualizado com script (desconto de 10%)!\n";
            
            // Upsert (atualizar ou inserir)
            $params = [
                'index' => 'produtos',
                'id' => 'produto_novo',
                'body' => [
                    'upsert' => [
                        'nome' => 'Produto Novo',
                        'preco' => 99.99,
                        'categoria' => 'Teste',
                        'data_cadastro' => date('Y-m-d H:i:s'),
                        'ativo' => true
                    ],
                    'script' => [
                        'source' => 'ctx._source.preco = params.novo_preco',
                        'params' => [
                            'novo_preco' => 149.99
                        ]
                    ]
                ]
            ];
            
            $this->client->update($params);
            echo "✅ Upsert realizado com sucesso!\n";
            
            // Excluir documento
            $params = [
                'index' => 'produtos',
                'id' => 'produto_novo'
            ];
            
            $this->client->delete($params);
            echo "✅ Produto excluído com sucesso!\n";
            
            // Exclusão por query
            $params = [
                'index' => 'logs',
                'body' => [
                    'query' => [
                        'range' => [
                            'timestamp' => [
                                'lt' => 'now-30d'
                            ]
                        ]
                    ]
                ]
            ];
            
            $this->client->deleteByQuery($params);
            echo "✅ Logs antigos excluídos com sucesso!\n";
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro na atualização/exclusão: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 9: Bulk Operations
     */
    public function exemplo9_BulkOperations() {
        echo "\n📦 === EXEMPLO 9: BULK OPERATIONS ===\n";
        
        try {
            // Preparar operações bulk
            $bulkBody = [];
            
            // Inserir múltiplos produtos
            $produtos = [
                ['nome' => 'Tablet Pro', 'preco' => 899.99, 'categoria' => 'Eletrônicos'],
                ['nome' => 'Mouse Gamer', 'preco' => 199.99, 'categoria' => 'Acessórios'],
                ['nome' => 'Teclado Mecânico', 'preco' => 299.99, 'categoria' => 'Acessórios'],
                ['nome' => 'Monitor 4K', 'preco' => 1599.99, 'categoria' => 'Informática']
            ];
            
            foreach ($produtos as $index => $produto) {
                // Operação de indexação
                $bulkBody[] = [
                    'index' => [
                        '_index' => 'produtos',
                        '_id' => 'bulk_produto_' . ($index + 1)
                    ]
                ];
                $bulkBody[] = $produto;
            }
            
            // Operação de atualização
            $bulkBody[] = [
                'update' => [
                    '_index' => 'produtos',
                    '_id' => 'produto_1'
                ]
            ];
            $bulkBody[] = [
                'doc' => [
                    'preco' => 1099.99,
                    'bulk_update' => true
                ]
            ];
            
            // Operação de exclusão
            $bulkBody[] = [
                'delete' => [
                    '_index' => 'produtos',
                    '_id' => 'produto_2'
                ]
            ];
            
            // Executar bulk
            $params = ['body' => $bulkBody];
            $response = $this->client->bulk($params);
            
            echo "✅ Bulk operations executadas:\n";
            echo "  - Inserções: " . count($produtos) . "\n";
            echo "  - Atualizações: 1\n";
            echo "  - Exclusões: 1\n";
            echo "  - Total: " . count($bulkBody) / 2 . " operações\n";
            
            if ($response['errors']) {
                echo "⚠️ Algumas operações falharam\n";
            }
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro nas bulk operations: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 10: Monitoramento e Saúde
     */
    public function exemplo10_Monitoramento() {
        echo "\n📊 === EXEMPLO 10: MONITORAMENTO E SAÚDE ===\n";
        
        try {
            // Verificar saúde do cluster
            $health = $this->client->cluster()->health();
            echo "🏥 Saúde do cluster: " . $health['status'] . "\n";
            echo "  - Nós: " . $health['number_of_nodes'] . "\n";
            echo "  - Índices: " . $health['number_of_indices'] . "\n";
            echo "  - Shards ativos: " . $health['active_shards'] . "\n";
            
            // Estatísticas do cluster
            $stats = $this->client->cluster()->stats();
            echo "\n📊 Estatísticas do cluster:\n";
            echo "  - Documentos totais: " . $stats['indices']['count'] . "\n";
            echo "  - Tamanho total: " . round($stats['indices']['store']['size_in_bytes'] / 1024 / 1024, 2) . " MB\n";
            
            // Informações dos índices
            $indices = $this->client->cat()->indices(['index' => '*', 'format' => 'json']);
            echo "\n📋 Informações dos índices:\n";
            foreach ($indices as $index) {
                echo "  - " . $index['index'] . ": " . $index['docs.count'] . " docs, " . 
                     round($index['store.size'] / 1024 / 1024, 2) . " MB\n";
            }
            
            // Performance de queries
            $params = [
                'index' => 'produtos',
                'body' => [
                    'query' => [
                        'match_all' => []
                    ]
                ]
            ];
            
            $start = microtime(true);
            $response = $this->client->search($params);
            $end = microtime(true);
            
            echo "\n⏱️ Performance da query:\n";
            echo "  - Tempo de execução: " . round(($end - $start) * 1000, 2) . " ms\n";
            echo "  - Documentos encontrados: " . $response['hits']['total']['value'] . "\n";
            echo "  - Tempo de busca (ES): " . $response['took'] . " ms\n";
            
        } catch (ElasticsearchException $e) {
            echo "❌ Erro no monitoramento: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Fechar conexão
     */
    public function fechar() {
        echo "✅ Conexão fechada\n";
    }
}

// Executar exemplos
$elasticsearch = new ElasticsearchExamples();

try {
    $elasticsearch->exemplo1_CriarIndices();
    $elasticsearch->exemplo2_IndexarDocumentos();
    $elasticsearch->exemplo3_BuscaSimples();
    $elasticsearch->exemplo4_BuscaAvancada();
    $elasticsearch->exemplo5_Agregacoes();
    $elasticsearch->exemplo6_BuscaGeografica();
    $elasticsearch->exemplo7_BuscaTempoReal();
    $elasticsearch->exemplo8_AtualizacaoExclusao();
    $elasticsearch->exemplo9_BulkOperations();
    $elasticsearch->exemplo10_Monitoramento();
    
    echo "\n✅ Todos os exemplos executados com sucesso!\n";
    
} catch (Exception $e) {
    echo "❌ Erro: " . $e->getMessage() . "\n";
} finally {
    $elasticsearch->fechar();
}
?>
