/**
 * Exemplos Práticos Redis com JavaScript/Node.js
 * 
 * Este arquivo demonstra como trabalhar com tipos de dados NoSQL
 * específicos do Redis usando JavaScript
 */

const redis = require('redis');

class RedisExamples {
    constructor() {
        this.client = null;
        this.subscriber = null;
        this.publisher = null;
    }

    // Conectar ao Redis
    async conectar() {
        try {
            this.client = redis.createClient({
                host: 'localhost',
                port: 6379,
                password: 'redis123', // Se senha estiver configurada
                retry_strategy: (options) => {
                    if (options.error && options.error.code === 'ECONNREFUSED') {
                        return new Error('Servidor Redis recusou a conexão');
                    }
                    if (options.total_retry_time > 1000 * 60 * 60) {
                        return new Error('Tempo limite de retry atingido');
                    }
                    if (options.attempt > 10) {
                        return undefined;
                    }
                    return Math.min(options.attempt * 100, 3000);
                }
            });

            this.client.on('error', (err) => {
                console.error('❌ Erro Redis:', err);
            });

            this.client.on('connect', () => {
                console.log('✅ Conectado ao Redis com sucesso!');
            });

            await this.client.connect();
        } catch (error) {
            console.error('❌ Erro ao conectar ao Redis:', error);
            throw error;
        }
    }

    // Exemplo 1: Tipos de Dados Redis - Strings
    async exemplo1_Strings() {
        console.log('\n📊 === EXEMPLO 1: TIPOS DE DADOS - STRINGS ===\n');

        try {
            // String simples
            await this.client.set('usuario:123:nome', 'João Silva');
            await this.client.set('usuario:123:email', 'joao@email.com');
            await this.client.set('usuario:123:idade', '30');

            // String com expiração (TTL)
            await this.client.setEx('sessao:abc123', 3600, 'usuario:123'); // Expira em 1 hora

            // String com JSON
            const usuario = {
                nome: 'Maria Santos',
                email: 'maria@email.com',
                idade: 28,
                preferencias: {
                    idioma: 'pt-BR',
                    tema: 'escuro',
                    notificacoes: true
                }
            };

            await this.client.set('usuario:456', JSON.stringify(usuario));

            // Incremento e decremento
            await this.client.set('contador:visitas', '0');
            await this.client.incr('contador:visitas');
            await this.client.incrBy('contador:visitas', 5);

            // Buscar valores
            const nome = await this.client.get('usuario:123:nome');
            const visitas = await this.client.get('contador:visitas');
            const usuarioCompleto = JSON.parse(await this.client.get('usuario:456'));

            console.log('Nome do usuário:', nome);
            console.log('Total de visitas:', visitas);
            console.log('Usuário completo:', usuarioCompleto);

            // Verificar TTL
            const ttl = await this.client.ttl('sessao:abc123');
            console.log('TTL da sessão:', ttl, 'segundos');

        } catch (error) {
            console.error('❌ Erro com strings:', error);
        }
    }

    // Exemplo 2: Tipos de Dados Redis - Hashes
    async exemplo2_Hashes() {
        console.log('\n🔑 === EXEMPLO 2: TIPOS DE DADOS - HASHES ===\n');

        try {
            // Hash para produto
            await this.client.hSet('produto:001', {
                nome: 'Smartphone XYZ',
                preco: '1299.99',
                categoria: 'Eletrônicos',
                marca: 'TechBrand',
                ativo: 'true'
            });

            // Hash para especificações
            await this.client.hSet('produto:001:especificacoes', {
                tela: '6.1 polegadas',
                memoria: '128GB',
                ram: '8GB',
                sistema: 'Android 13',
                bateria: '4000mAh'
            });

            // Hash para estoque
            await this.client.hSet('produto:001:estoque', {
                armazem_sp: '50',
                armazem_rj: '30',
                armazem_mg: '20',
                total: '100'
            });

            // Operações com hash
            await this.client.hIncrBy('produto:001:estoque', 'armazem_sp', -5); // Decrementar

            // Buscar dados do hash
            const produto = await this.client.hGetAll('produto:001');
            const especificacoes = await this.client.hGetAll('produto:001:especificacoes');
            const estoque = await this.client.hGetAll('produto:001:estoque');

            console.log('Produto:', produto);
            console.log('Especificações:', especificacoes);
            console.log('Estoque:', estoque);

            // Buscar campo específico
            const preco = await this.client.hGet('produto:001', 'preco');
            console.log('Preço do produto:', preco);

        } catch (error) {
            console.error('❌ Erro com hashes:', error);
        }
    }

    // Exemplo 3: Tipos de Dados Redis - Lists
    async exemplo3_Lists() {
        console.log('\n📋 === EXEMPLO 3: TIPOS DE DADOS - LISTS ===\n');

        try {
            // Lista para carrinho de compras
            await this.client.lPush('carrinho:user123', 'produto:001', 'produto:002', 'produto:003');

            // Lista para histórico de navegação
            await this.client.rPush('historico:user123', 'pagina:inicio', 'pagina:produtos', 'pagina:carrinho');

            // Lista para fila de processamento
            await this.client.lPush('fila:emails', 'email:001', 'email:002', 'email:003');

            // Operações com listas
            const carrinho = await this.client.lRange('carrinho:user123', 0, -1);
            const historico = await this.client.lRange('historico:user123', 0, -1);

            // Processar fila (FIFO)
            const email = await this.client.rPop('fila:emails');

            console.log('Carrinho:', carrinho);
            console.log('Histórico:', historico.join(' → '));
            console.log('Email processado:', email);

            // Adicionar item ao carrinho
            await this.client.lPush('carrinho:user123', 'produto:004');

            // Remover item do carrinho
            await this.client.lRem('carrinho:user123', 1, 'produto:002');

            const carrinhoAtualizado = await this.client.lRange('carrinho:user123', 0, -1);
            console.log('Carrinho atualizado:', carrinhoAtualizado);

            // Obter tamanho da lista
            const tamanhoCarrinho = await this.client.lLen('carrinho:user123');
            console.log('Tamanho do carrinho:', tamanhoCarrinho);

        } catch (error) {
            console.error('❌ Erro com lists:', error);
        }
    }

    // Exemplo 4: Tipos de Dados Redis - Sets
    async exemplo4_Sets() {
        console.log('\n🎯 === EXEMPLO 4: TIPOS DE DADOS - SETS ===\n');

        try {
            // Set para tags de produtos
            await this.client.sAdd('tags:produto:001', 'smartphone', 'android', 'camera', 'bateria');
            await this.client.sAdd('tags:produto:002', 'notebook', 'gamer', 'performance', 'bateria');
            await this.client.sAdd('tags:produto:003', 'tablet', 'apple', 'produtividade');

            // Set para usuários online
            await this.client.sAdd('usuarios:online', 'user123', 'user456', 'user789');

            // Set para categorias
            await this.client.sAdd('categorias:ativas', 'eletrônicos', 'informática', 'games');

            // Operações com sets
            const tagsProduto1 = await this.client.sMembers('tags:produto:001');
            const usuariosOnline = await this.client.sMembers('usuarios:online');

            // Intersecção de tags (produtos similares)
            const tagsComuns = await this.client.sInter('tags:produto:001', 'tags:produto:002');

            // União de tags
            const todasTags = await this.client.sUnion('tags:produto:001', 'tags:produto:002', 'tags:produto:003');

            // Verificar se item existe no set
            const isOnline = await this.client.sIsMember('usuarios:online', 'user123');

            console.log('Tags do produto 001:', tagsProduto1);
            console.log('Usuários online:', usuariosOnline);
            console.log('Tags comuns (produto 001 e 002):', tagsComuns);
            console.log('Todas as tags:', todasTags);
            console.log('User123 está online:', isOnline ? 'Sim' : 'Não');

            // Diferença de sets
            const tagsExclusivas = await this.client.sDiff('tags:produto:001', 'tags:produto:002');
            console.log('Tags exclusivas do produto 001:', tagsExclusivas);

        } catch (error) {
            console.error('❌ Erro com sets:', error);
        }
    }

    // Exemplo 5: Tipos de Dados Redis - Sorted Sets
    async exemplo5_SortedSets() {
        console.log('\n📊 === EXEMPLO 5: TIPOS DE DADOS - SORTED SETS ===\n');

        try {
            // Sorted Set para ranking de produtos (por vendas)
            await this.client.zAdd('ranking:produtos', [
                { score: 100, value: 'produto:001' },
                { score: 95, value: 'produto:002' },
                { score: 87, value: 'produto:003' },
                { score: 92, value: 'produto:004' }
            ]);

            // Sorted Set para leaderboard de usuários
            await this.client.zAdd('leaderboard:usuarios', [
                { score: 1500, value: 'user123' },
                { score: 1200, value: 'user456' },
                { score: 1800, value: 'user789' },
                { score: 1350, value: 'user101' }
            ]);

            // Sorted Set para cache com TTL (score = timestamp)
            const timestamp = Date.now();
            await this.client.zAdd('cache:ttl', [
                { score: timestamp + 3600000, value: 'dados:temp1' },
                { score: timestamp + 7200000, value: 'dados:temp2' },
                { score: timestamp + 1800000, value: 'dados:temp3' }
            ]);

            // Operações com sorted sets
            const topProdutos = await this.client.zRangeWithScores('ranking:produtos', 0, 2, { REV: true });
            const topUsuarios = await this.client.zRangeWithScores('leaderboard:usuarios', 0, -1, { REV: true });

            // Incrementar score
            await this.client.zIncrBy('ranking:produtos', 10, 'produto:001');

            // Buscar por range de score
            const produtosEntre80e95 = await this.client.zRangeByScore('ranking:produtos', 80, 95);

            // Contar elementos
            const totalProdutos = await this.client.zCard('ranking:produtos');

            console.log('Top 3 produtos:', topProdutos);
            console.log('Leaderboard completo:', topUsuarios);
            console.log('Produtos entre 80-95 pontos:', produtosEntre80e95);
            console.log('Total de produtos no ranking:', totalProdutos);

            // Buscar rank de um elemento
            const rankProduto = await this.client.zRevRank('ranking:produtos', 'produto:001');
            console.log('Rank do produto 001:', rankProduto + 1);

        } catch (error) {
            console.error('❌ Erro com sorted sets:', error);
        }
    }

    // Exemplo 6: Redis Streams
    async exemplo6_Streams() {
        console.log('\n🌊 === EXEMPLO 6: REDIS STREAMS ===\n');

        try {
            // Stream para eventos de sistema
            const evento1 = await this.client.xAdd('stream:sistema', '*', {
                tipo: 'usuario_cadastrado',
                usuario_id: '123',
                email: 'novo@email.com',
                timestamp: new Date().toISOString()
            });

            const evento2 = await this.client.xAdd('stream:sistema', '*', {
                tipo: 'produto_visualizado',
                produto_id: '001',
                usuario_id: '123',
                timestamp: new Date().toISOString()
            });

            // Stream para logs de aplicação
            await this.client.xAdd('stream:logs', '*', {
                nivel: 'INFO',
                mensagem: 'Aplicação iniciada',
                servidor: 'web01',
                timestamp: new Date().toISOString()
            });

            // Ler eventos do stream
            const eventos = await this.client.xRange('stream:sistema', '-', '+', { COUNT: 10 });

            console.log('Eventos do sistema:', eventos);

            // Criar grupo de consumidores
            try {
                await this.client.xGroupCreate('stream:sistema', 'grupo_processamento', '$', {
                    MKSTREAM: true
                });
                console.log('✅ Grupo de consumidores criado');
            } catch (err) {
                console.log('⚠️ Grupo já existe ou erro:', err.message);
            }

            // Ler eventos do grupo
            const eventosGrupo = await this.client.xReadGroup(
                'grupo_processamento',
                'consumidor_1',
                { key: 'stream:sistema', id: '>' },
                { COUNT: 5, BLOCK: 1000 }
            );

            console.log('Eventos do grupo:', eventosGrupo);

        } catch (error) {
            console.error('❌ Erro com streams:', error);
        }
    }

    // Exemplo 7: HyperLogLog para Contagem Única
    async exemplo7_HyperLogLog() {
        console.log('\n🔢 === EXEMPLO 7: HYPERLOGLOG ===\n');

        try {
            // HyperLogLog para contagem de visitantes únicos
            await this.client.pfAdd('visitors:daily:2025-01-15', 'user123', 'user456', 'user789', 'user123'); // user123 duplicado

            await this.client.pfAdd('visitors:daily:2025-01-16', 'user123', 'user101', 'user202');

            // Contar visitantes únicos
            const visitors15 = await this.client.pfCount('visitors:daily:2025-01-15');
            const visitors16 = await this.client.pfCount('visitors:daily:2025-01-16');

            // Unir contagens de múltiplos dias
            const visitorsTotal = await this.client.pfCount('visitors:daily:2025-01-15', 'visitors:daily:2025-01-16');

            console.log('Visitantes únicos em 15/01:', visitors15);
            console.log('Visitantes únicos em 16/01:', visitors16);
            console.log('Total de visitantes únicos:', visitorsTotal);

            // HyperLogLog para contagem de IPs únicos
            const ips = ['192.168.1.1', '192.168.1.2', '192.168.1.1', '10.0.0.1', '10.0.0.2'];
            await this.client.pfAdd('ips:unique', ...ips);

            const uniqueIPs = await this.client.pfCount('ips:unique');
            console.log('IPs únicos:', uniqueIPs);

            // Merge de HyperLogLogs
            await this.client.pfMerge('visitors:total', 'visitors:daily:2025-01-15', 'visitors:daily:2025-01-16');
            const visitorsMerged = await this.client.pfCount('visitors:total');
            console.log('Visitantes após merge:', visitorsMerged);

        } catch (error) {
            console.error('❌ Erro com HyperLogLog:', error);
        }
    }

    // Exemplo 8: Bitmaps para Analytics
    async exemplo8_Bitmaps() {
        console.log('\n📈 === EXEMPLO 8: BITMAPS ===\n');

        try {
            // Bitmap para tracking de usuários ativos por dia
            await this.client.setBit('users:active:2025-01-15', 123, 1); // Usuario 123 ativo
            await this.client.setBit('users:active:2025-01-15', 456, 1); // Usuario 456 ativo
            await this.client.setBit('users:active:2025-01-15', 789, 1); // Usuario 789 ativo

            await this.client.setBit('users:active:2025-01-16', 123, 1); // Usuario 123 ativo
            await this.client.setBit('users:active:2025-01-16', 101, 1); // Usuario 101 ativo

            // Contar usuários ativos por dia
            const active15 = await this.client.bitCount('users:active:2025-01-15');
            const active16 = await this.client.bitCount('users:active:2025-01-16');

            // Operação AND para usuários ativos em ambos os dias
            await this.client.bitOp('AND', 'users:active:both', 'users:active:2025-01-15', 'users:active:2025-01-16');
            const activeBoth = await this.client.bitCount('users:active:both');

            // Operação OR para usuários ativos em qualquer dia
            await this.client.bitOp('OR', 'users:active:any', 'users:active:2025-01-15', 'users:active:2025-01-16');
            const activeAny = await this.client.bitCount('users:active:any');

            console.log('Usuários ativos em 15/01:', active15);
            console.log('Usuários ativos em 16/01:', active16);
            console.log('Usuários ativos em ambos os dias:', activeBoth);
            console.log('Usuários ativos em qualquer dia:', activeAny);

            // Verificar se usuário específico estava ativo
            const user123Active15 = await this.client.getBit('users:active:2025-01-15', 123);
            console.log('Usuário 123 estava ativo em 15/01:', user123Active15 ? 'Sim' : 'Não');

            // Bitmap para tracking de características de produtos
            await this.client.setBit('produto:caracteristicas:camera', 1, 1); // Produto 1 tem câmera
            await this.client.setBit('produto:caracteristicas:camera', 2, 1); // Produto 2 tem câmera
            await this.client.setBit('produto:caracteristicas:gamer', 2, 1); // Produto 2 é gamer
            await this.client.setBit('produto:caracteristicas:gamer', 3, 1); // Produto 3 é gamer

            const produtosComCamera = await this.client.bitCount('produto:caracteristicas:camera');
            const produtosGamer = await this.client.bitCount('produto:caracteristicas:gamer');

            console.log('Produtos com câmera:', produtosComCamera);
            console.log('Produtos gamer:', produtosGamer);

        } catch (error) {
            console.error('❌ Erro com bitmaps:', error);
        }
    }

    // Exemplo 9: Pub/Sub para Comunicação
    async exemplo9_PubSub() {
        console.log('\n📡 === EXEMPLO 9: PUB/SUB ===\n');

        try {
            // Criar subscriber
            this.subscriber = this.client.duplicate();
            await this.subscriber.connect();

            // Criar publisher
            this.publisher = this.client.duplicate();
            await this.publisher.connect();

            // Subscrever a canais
            await this.subscriber.subscribe('canal:notificacoes', (message, channel) => {
                console.log(`📨 Mensagem recebida no canal ${channel}:`, message);
            });

            await this.subscriber.subscribe('canal:logs', (message, channel) => {
                console.log(`📝 Log recebido no canal ${channel}:`, message);
            });

            // Publicar mensagens
            await this.publisher.publish('canal:notificacoes', JSON.stringify({
                tipo: 'email_enviado',
                usuario: 'user123',
                assunto: 'Bem-vindo!',
                timestamp: new Date().toISOString()
            }));

            await this.publisher.publish('canal:logs', JSON.stringify({
                nivel: 'WARNING',
                mensagem: 'Alto uso de CPU detectado',
                servidor: 'web01',
                timestamp: new Date().toISOString()
            }));

            console.log('✅ Mensagens publicadas nos canais');

            // Aguardar um pouco para receber as mensagens
            await new Promise(resolve => setTimeout(resolve, 1000));

        } catch (error) {
            console.error('❌ Erro com Pub/Sub:', error);
        }
    }

    // Exemplo 10: Lua Scripts para Operações Atômicas
    async exemplo10_LuaScripts() {
        console.log('\n🔧 === EXEMPLO 10: LUA SCRIPTS ===\n');

        try {
            // Script Lua para operação atômica de transferência de estoque
            const luaScript = `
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
            `;

            // Preparar dados de teste
            await this.client.hSet('produto:001', 'estoque', 100);
            await this.client.hSet('produto:002', 'estoque', 50);

            // Executar script Lua
            const resultado = await this.client.eval(luaScript, {
                keys: ['produto:001', 'produto:002'],
                arguments: ['10']
            });

            console.log('Resultado da transferência:', resultado);

            // Script para operação atômica de rate limiting
            const rateLimitScript = `
                local key = KEYS[1]
                local window = tonumber(ARGV[1])
                local limit = tonumber(ARGV[2])
                
                local current = redis.call('INCR', key)
                if current == 1 then
                    redis.call('EXPIRE', key, window)
                end
                
                if current <= limit then
                    return {allowed = true, remaining = limit - current}
                else
                    return {allowed = false, remaining = 0}
                end
            `;

            const rateLimitResult = await this.client.eval(rateLimitScript, {
                keys: ['rate_limit:user123'],
                arguments: ['60', '10'] // 10 requests por 60 segundos
            });

            console.log('Resultado do rate limiting:', rateLimitResult);

        } catch (error) {
            console.error('❌ Erro com Lua scripts:', error);
        }
    }

    // Fechar conexão
    async fechar() {
        try {
            if (this.subscriber) {
                await this.subscriber.quit();
            }
            if (this.publisher) {
                await this.publisher.quit();
            }
            if (this.client) {
                await this.client.quit();
            }
            console.log('✅ Conexões fechadas');
        } catch (error) {
            console.error('❌ Erro ao fechar conexões:', error);
        }
    }
}

// Executar exemplos
async function executarExemplos() {
    const redis = new RedisExamples();
    
    try {
        await redis.conectar();
        await redis.exemplo1_Strings();
        await redis.exemplo2_Hashes();
        await redis.exemplo3_Lists();
        await redis.exemplo4_Sets();
        await redis.exemplo5_SortedSets();
        await redis.exemplo6_Streams();
        await redis.exemplo7_HyperLogLog();
        await redis.exemplo8_Bitmaps();
        await redis.exemplo9_PubSub();
        await redis.exemplo10_LuaScripts();
        
    } catch (error) {
        console.error('❌ Erro geral:', error);
    } finally {
        await redis.fechar();
    }
}

// Executar se chamado diretamente
if (require.main === module) {
    executarExemplos();
}

module.exports = RedisExamples;
