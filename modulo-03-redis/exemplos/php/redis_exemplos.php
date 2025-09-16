<?php
/**
 * Exemplos Práticos Redis com PHP
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Redis usando PHP
 */

require_once 'vendor/autoload.php';

use Predis\Client;

class RedisExamples {
    private $redis;
    
    public function __construct() {
        $this->redis = new Client([
            'scheme' => 'tcp',
            'host'   => 'localhost',
            'port'   => 6379,
            'password' => 'redis123',
            'database' => 0
        ]);
        
        echo "✅ Conectado ao Redis com sucesso!\n";
    }
    
    /**
     * Exemplo 1: Tipos de Dados Redis - Strings
     */
    public function exemploStrings() {
        echo "\n📊 === EXEMPLO 1: TIPOS DE DADOS - STRINGS ===\n";
        
        // String simples
        $this->redis->set('usuario:123:nome', 'João Silva');
        $this->redis->set('usuario:123:email', 'joao@email.com');
        $this->redis->set('usuario:123:idade', '30');
        
        // String com expiração (TTL)
        $this->redis->setex('sessao:abc123', 3600, 'usuario:123'); // Expira em 1 hora
        
        // String com JSON
        $usuario = [
            'nome' => 'Maria Santos',
            'email' => 'maria@email.com',
            'idade' => 28,
            'preferencias' => [
                'idioma' => 'pt-BR',
                'tema' => 'escuro',
                'notificacoes' => true
            ]
        ];
        
        $this->redis->set('usuario:456', json_encode($usuario));
        
        // Incremento e decremento
        $this->redis->set('contador:visitas', 0);
        $this->redis->incr('contador:visitas');
        $this->redis->incrby('contador:visitas', 5);
        
        // Buscar valores
        $nome = $this->redis->get('usuario:123:nome');
        $visitas = $this->redis->get('contador:visitas');
        
        echo "Nome do usuário: $nome\n";
        echo "Total de visitas: $visitas\n";
        
        // Verificar TTL
        $ttl = $this->redis->ttl('sessao:abc123');
        echo "TTL da sessão: $ttl segundos\n";
    }
    
    /**
     * Exemplo 2: Tipos de Dados Redis - Hashes
     */
    public function exemploHashes() {
        echo "\n🔑 === EXEMPLO 2: TIPOS DE DADOS - HASHES ===\n";
        
        // Hash para produto
        $this->redis->hset('produto:001', [
            'nome' => 'Smartphone XYZ',
            'preco' => '1299.99',
            'categoria' => 'Eletrônicos',
            'marca' => 'TechBrand',
            'ativo' => 'true'
        ]);
        
        // Hash para especificações
        $this->redis->hset('produto:001:especificacoes', [
            'tela' => '6.1 polegadas',
            'memoria' => '128GB',
            'ram' => '8GB',
            'sistema' => 'Android 13',
            'bateria' => '4000mAh'
        ]);
        
        // Hash para estoque
        $this->redis->hset('produto:001:estoque', [
            'armazem_sp' => '50',
            'armazem_rj' => '30',
            'armazem_mg' => '20',
            'total' => '100'
        ]);
        
        // Operações com hash
        $this->redis->hincrby('produto:001:estoque', 'armazem_sp', -5); // Decrementar
        
        // Buscar dados do hash
        $produto = $this->redis->hgetall('produto:001');
        $especificacoes = $this->redis->hgetall('produto:001:especificacoes');
        $estoque = $this->redis->hgetall('produto:001:estoque');
        
        echo "Produto: " . json_encode($produto, JSON_PRETTY_PRINT) . "\n";
        echo "Especificações: " . json_encode($especificacoes, JSON_PRETTY_PRINT) . "\n";
        echo "Estoque: " . json_encode($estoque, JSON_PRETTY_PRINT) . "\n";
    }
    
    /**
     * Exemplo 3: Tipos de Dados Redis - Lists
     */
    public function exemploLists() {
        echo "\n📋 === EXEMPLO 3: TIPOS DE DADOS - LISTS ===\n";
        
        // Lista para carrinho de compras
        $this->redis->lpush('carrinho:user123', 'produto:001', 'produto:002', 'produto:003');
        
        // Lista para histórico de navegação
        $this->redis->rpush('historico:user123', 'pagina:inicio', 'pagina:produtos', 'pagina:carrinho');
        
        // Lista para fila de processamento
        $this->redis->lpush('fila:emails', 'email:001', 'email:002', 'email:003');
        
        // Operações com listas
        $carrinho = $this->redis->lrange('carrinho:user123', 0, -1);
        $historico = $this->redis->lrange('historico:user123', 0, -1);
        
        // Processar fila (FIFO)
        $email = $this->redis->rpop('fila:emails');
        
        echo "Carrinho: " . implode(', ', $carrinho) . "\n";
        echo "Histórico: " . implode(' → ', $historico) . "\n";
        echo "Email processado: $email\n";
        
        // Adicionar item ao carrinho
        $this->redis->lpush('carrinho:user123', 'produto:004');
        
        // Remover item do carrinho
        $this->redis->lrem('carrinho:user123', 1, 'produto:002');
        
        $carrinhoAtualizado = $this->redis->lrange('carrinho:user123', 0, -1);
        echo "Carrinho atualizado: " . implode(', ', $carrinhoAtualizado) . "\n";
    }
    
    /**
     * Exemplo 4: Tipos de Dados Redis - Sets
     */
    public function exemploSets() {
        echo "\n🎯 === EXEMPLO 4: TIPOS DE DADOS - SETS ===\n";
        
        // Set para tags de produtos
        $this->redis->sadd('tags:produto:001', 'smartphone', 'android', 'camera', 'bateria');
        $this->redis->sadd('tags:produto:002', 'notebook', 'gamer', 'performance', 'bateria');
        $this->redis->sadd('tags:produto:003', 'tablet', 'apple', 'produtividade');
        
        // Set para usuários online
        $this->redis->sadd('usuarios:online', 'user123', 'user456', 'user789');
        
        // Set para categorias
        $this->redis->sadd('categorias:ativas', 'eletrônicos', 'informática', 'games');
        
        // Operações com sets
        $tagsProduto1 = $this->redis->smembers('tags:produto:001');
        $usuariosOnline = $this->redis->smembers('usuarios:online');
        
        // Intersecção de tags (produtos similares)
        $tagsComuns = $this->redis->sinter('tags:produto:001', 'tags:produto:002');
        
        // União de tags
        $todasTags = $this->redis->sunion('tags:produto:001', 'tags:produto:002', 'tags:produto:003');
        
        // Verificar se item existe no set
        $isOnline = $this->redis->sismember('usuarios:online', 'user123');
        
        echo "Tags do produto 001: " . implode(', ', $tagsProduto1) . "\n";
        echo "Usuários online: " . implode(', ', $usuariosOnline) . "\n";
        echo "Tags comuns (produto 001 e 002): " . implode(', ', $tagsComuns) . "\n";
        echo "Todas as tags: " . implode(', ', $todasTags) . "\n";
        echo "User123 está online: " . ($isOnline ? 'Sim' : 'Não') . "\n";
    }
    
    /**
     * Exemplo 5: Tipos de Dados Redis - Sorted Sets
     */
    public function exemploSortedSets() {
        echo "\n📊 === EXEMPLO 5: TIPOS DE DADOS - SORTED SETS ===\n";
        
        // Sorted Set para ranking de produtos (por vendas)
        $this->redis->zadd('ranking:produtos', [
            100 => 'produto:001',
            95 => 'produto:002',
            87 => 'produto:003',
            92 => 'produto:004'
        ]);
        
        // Sorted Set para leaderboard de usuários
        $this->redis->zadd('leaderboard:usuarios', [
            1500 => 'user123',
            1200 => 'user456',
            1800 => 'user789',
            1350 => 'user101'
        ]);
        
        // Sorted Set para cache com TTL (score = timestamp)
        $timestamp = time();
        $this->redis->zadd('cache:ttl', [
            $timestamp + 3600 => 'dados:temp1',
            $timestamp + 7200 => 'dados:temp2',
            $timestamp + 1800 => 'dados:temp3'
        ]);
        
        // Operações com sorted sets
        $topProdutos = $this->redis->zrevrange('ranking:produtos', 0, 2, 'WITHSCORES');
        $topUsuarios = $this->redis->zrevrange('leaderboard:usuarios', 0, -1, 'WITHSCORES');
        
        // Incrementar score
        $this->redis->zincrby('ranking:produtos', 10, 'produto:001');
        
        // Buscar por range de score
        $produtosEntre80e95 = $this->redis->zrangebyscore('ranking:produtos', 80, 95);
        
        // Contar elementos
        $totalProdutos = $this->redis->zcard('ranking:produtos');
        
        echo "Top 3 produtos: " . json_encode($topProdutos, JSON_PRETTY_PRINT) . "\n";
        echo "Leaderboard completo: " . json_encode($topUsuarios, JSON_PRETTY_PRINT) . "\n";
        echo "Produtos entre 80-95 pontos: " . implode(', ', $produtosEntre80e95) . "\n";
        echo "Total de produtos no ranking: $totalProdutos\n";
    }
    
    /**
     * Exemplo 6: Redis Streams
     */
    public function exemploStreams() {
        echo "\n🌊 === EXEMPLO 6: REDIS STREAMS ===\n";
        
        // Stream para eventos de sistema
        $evento1 = $this->redis->xadd('stream:sistema', '*', [
            'tipo' => 'usuario_cadastrado',
            'usuario_id' => '123',
            'email' => 'novo@email.com',
            'timestamp' => date('Y-m-d H:i:s')
        ]);
        
        $evento2 = $this->redis->xadd('stream:sistema', '*', [
            'tipo' => 'produto_visualizado',
            'produto_id' => '001',
            'usuario_id' => '123',
            'timestamp' => date('Y-m-d H:i:s')
        ]);
        
        // Stream para logs de aplicação
        $this->redis->xadd('stream:logs', '*', [
            'nivel' => 'INFO',
            'mensagem' => 'Aplicação iniciada',
            'servidor' => 'web01',
            'timestamp' => date('Y-m-d H:i:s')
        ]);
        
        // Ler eventos do stream
        $eventos = $this->redis->xrange('stream:sistema', '-', '+', 'COUNT', 10);
        
        echo "Eventos do sistema: " . json_encode($eventos, JSON_PRETTY_PRINT) . "\n";
        
        // Criar grupo de consumidores
        try {
            $this->redis->xgroup('CREATE', 'stream:sistema', 'grupo_processamento', '$', 'MKSTREAM');
            echo "✅ Grupo de consumidores criado\n";
        } catch (Exception $e) {
            echo "⚠️ Grupo já existe ou erro: " . $e->getMessage() . "\n";
        }
    }
    
    /**
     * Exemplo 7: HyperLogLog para Contagem Única
     */
    public function exemploHyperLogLog() {
        echo "\n🔢 === EXEMPLO 7: HYPERLOGLOG ===\n";
        
        // HyperLogLog para contagem de visitantes únicos
        $this->redis->pfadd('visitors:daily:2025-01-15', 'user123', 'user456', 'user789', 'user123'); // user123 duplicado
        
        $this->redis->pfadd('visitors:daily:2025-01-16', 'user123', 'user101', 'user202');
        
        // Contar visitantes únicos
        $visitors15 = $this->redis->pfcount('visitors:daily:2025-01-15');
        $visitors16 = $this->redis->pfcount('visitors:daily:2025-01-16');
        
        // Unir contagens de múltiplos dias
        $visitorsTotal = $this->redis->pfcount('visitors:daily:2025-01-15', 'visitors:daily:2025-01-16');
        
        echo "Visitantes únicos em 15/01: $visitors15\n";
        echo "Visitantes únicos em 16/01: $visitors16\n";
        echo "Total de visitantes únicos: $visitorsTotal\n";
        
        // HyperLogLog para contagem de IPs únicos
        $ips = ['192.168.1.1', '192.168.1.2', '192.168.1.1', '10.0.0.1', '10.0.0.2'];
        foreach ($ips as $ip) {
            $this->redis->pfadd('ips:unique', $ip);
        }
        
        $uniqueIPs = $this->redis->pfcount('ips:unique');
        echo "IPs únicos: $uniqueIPs\n";
    }
    
    /**
     * Exemplo 8: Bitmaps para Analytics
     */
    public function exemploBitmaps() {
        echo "\n📈 === EXEMPLO 8: BITMAPS ===\n";
        
        // Bitmap para tracking de usuários ativos por dia
        $this->redis->setbit('users:active:2025-01-15', 123, 1); // Usuario 123 ativo
        $this->redis->setbit('users:active:2025-01-15', 456, 1); // Usuario 456 ativo
        $this->redis->setbit('users:active:2025-01-15', 789, 1); // Usuario 789 ativo
        
        $this->redis->setbit('users:active:2025-01-16', 123, 1); // Usuario 123 ativo
        $this->redis->setbit('users:active:2025-01-16', 101, 1); // Usuario 101 ativo
        
        // Contar usuários ativos por dia
        $active15 = $this->redis->bitcount('users:active:2025-01-15');
        $active16 = $this->redis->bitcount('users:active:2025-01-16');
        
        // Operação AND para usuários ativos em ambos os dias
        $this->redis->bitop('AND', 'users:active:both', 'users:active:2025-01-15', 'users:active:2025-01-16');
        $activeBoth = $this->redis->bitcount('users:active:both');
        
        // Operação OR para usuários ativos em qualquer dia
        $this->redis->bitop('OR', 'users:active:any', 'users:active:2025-01-15', 'users:active:2025-01-16');
        $activeAny = $this->redis->bitcount('users:active:any');
        
        echo "Usuários ativos em 15/01: $active15\n";
        echo "Usuários ativos em 16/01: $active16\n";
        echo "Usuários ativos em ambos os dias: $activeBoth\n";
        echo "Usuários ativos em qualquer dia: $activeAny\n";
        
        // Verificar se usuário específico estava ativo
        $user123Active15 = $this->redis->getbit('users:active:2025-01-15', 123);
        echo "Usuário 123 estava ativo em 15/01: " . ($user123Active15 ? 'Sim' : 'Não') . "\n";
    }
    
    /**
     * Exemplo 9: Pub/Sub para Comunicação
     */
    public function exemploPubSub() {
        echo "\n📡 === EXEMPLO 9: PUB/SUB ===\n";
        
        // Publicar mensagem em canal
        $this->redis->publish('canal:notificacoes', json_encode([
            'tipo' => 'email_enviado',
            'usuario' => 'user123',
            'assunto' => 'Bem-vindo!',
            'timestamp' => date('Y-m-d H:i:s')
        ]));
        
        $this->redis->publish('canal:logs', json_encode([
            'nivel' => 'WARNING',
            'mensagem' => 'Alto uso de CPU detectado',
            'servidor' => 'web01',
            'timestamp' => date('Y-m-d H:i:s')
        ]));
        
        echo "✅ Mensagens publicadas nos canais\n";
        
        // Simular subscriber (em aplicação real seria um processo separado)
        echo "📻 Para testar o Pub/Sub, execute em outro terminal:\n";
        echo "redis-cli -a redis123 SUBSCRIBE canal:notificacoes canal:logs\n";
    }
    
    /**
     * Exemplo 10: Lua Scripts para Operações Atômicas
     */
    public function exemploLuaScripts() {
        echo "\n🔧 === EXEMPLO 10: LUA SCRIPTS ===\n";
        
        // Script Lua para operação atômica de transferência de estoque
        $luaScript = "
            local produto_origem = KEYS[1]
            local produto_destino = KEYS[2]
            local quantidade = tonumber(ARGV[1])
            
            local estoque_origem = redis.call('HGET', produto_origem, 'estoque')
            local estoque_destino = redis.call('HGET', produto_destino, 'estoque')
            
            if estoque_origem == false then
                estoque_origem = 0
            else
                estoque_origem = tonumber(estoque_origem)
            end
            
            if estoque_destino == false then
                estoque_destino = 0
            else
                estoque_destino = tonumber(estoque_destino)
            end
            
            if estoque_origem < quantidade then
                return {err = 'Estoque insuficiente'}
            end
            
            redis.call('HINCRBY', produto_origem, 'estoque', -quantidade)
            redis.call('HINCRBY', produto_destino, 'estoque', quantidade)
            
            return {
                estoque_origem_final = redis.call('HGET', produto_origem, 'estoque'),
                estoque_destino_final = redis.call('HGET', produto_destino, 'estoque')
            }
        ";
        
        // Preparar dados de teste
        $this->redis->hset('produto:001', 'estoque', 100);
        $this->redis->hset('produto:002', 'estoque', 50);
        
        // Executar script Lua
        $resultado = $this->redis->eval($luaScript, 2, 'produto:001', 'produto:002', 10);
        
        echo "Resultado da transferência: " . json_encode($resultado, JSON_PRETTY_PRINT) . "\n";
    }
}

// Executar exemplos
$redis = new RedisExamples();

try {
    $redis->exemploStrings();
    $redis->exemploHashes();
    $redis->exemploLists();
    $redis->exemploSets();
    $redis->exemploSortedSets();
    $redis->exemploStreams();
    $redis->exemploHyperLogLog();
    $redis->exemploBitmaps();
    $redis->exemploPubSub();
    $redis->exemploLuaScripts();
    
    echo "\n✅ Todos os exemplos executados com sucesso!\n";
    
} catch (Exception $e) {
    echo "❌ Erro: " . $e->getMessage() . "\n";
}
?>
