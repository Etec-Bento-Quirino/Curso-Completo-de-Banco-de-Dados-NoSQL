# ⚡ Módulo 3: Redis - Banco Chave-Valor e Cache

## 🎯 **Objetivo do Módulo**

Este módulo explora o Redis como banco de dados chave-valor de alta performance, sistema de cache distribuído e plataforma de mensageria. Os alunos aprenderão a utilizar todos os tipos de dados Redis, implementar estratégias de cache eficientes e construir sistemas de tempo real.

## 📚 **Tópicos Abordados**

### **3.1. Introdução ao Redis**

- ✅ **O que é Redis**: In-memory data store, persistência opcional
- ✅ **Arquitetura**: Single-threaded, master-slave, cluster
- ✅ **Casos de Uso**: Cache, sessões, filas, pub/sub, contadores
- ✅ **Instalação**: Redis Server, Redis CLI, configuração

### **3.2. Tipos de Dados Redis**

- ✅ **Strings**: Valores simples, operações numéricas, TTL
- ✅ **Hashes**: Objetos, campos múltiplos, operações atômicas
- ✅ **Lists**: Filas, pilhas, operações de início/fim
- ✅ **Sets**: Conjuntos únicos, operações de conjunto
- ✅ **Sorted Sets**: Rankings, leaderboards, range queries

### **3.3. Tipos de Dados Avançados**

- ✅ **HyperLogLog**: Contagem aproximada, cardinalidade única
- ✅ **Bitmaps**: Flags, analytics, operações bitwise
- ✅ **Streams**: Log de eventos, consumidores, grupos
- ✅ **Geospatial**: Coordenadas, distâncias, áreas

### **3.4. Operações Básicas**

- ✅ **Comandos Fundamentais**: SET, GET, DEL, EXISTS, TTL
- ✅ **Operações Atômicas**: INCR, DECR, APPEND, STRLEN
- ✅ **Expiração**: EXPIRE, EXPIREAT, PERSIST, TTL
- ✅ **Transações**: MULTI, EXEC, DISCARD, WATCH

### **3.5. Estratégias de Cache**

- ✅ **Cache-Aside**: Application-managed cache
- ✅ **Write-Through**: Sincronização imediata
- ✅ **Write-Behind**: Sincronização assíncrona
- ✅ **Refresh-Ahead**: Pré-carregamento proativo

### **3.6. Pub/Sub e Mensageria**

- ✅ **Publish/Subscribe**: Canais, padrões, wildcards
- ✅ **Streams**: Mensageria persistente, consumidores
- ✅ **Consumer Groups**: Processamento distribuído
- ✅ **Acknowledgment**: Confirmação de processamento

### **3.7. Lua Scripts**

- ✅ **Scripting**: Operações atômicas complexas
- ✅ **EVAL/EVALSHA**: Execução de scripts
- ✅ **Parâmetros**: KEYS, ARGV, variáveis
- ✅ **Rate Limiting**: Controle de taxa com scripts

### **3.8. Persistência e Backup**

- ✅ **RDB**: Snapshots, ponto no tempo
- ✅ **AOF**: Append-only file, durabilidade
- ✅ **Híbrida**: RDB + AOF, melhor dos dois mundos
- ✅ **Backup**: Estratégias de backup e recovery

### **3.9. Clustering e Alta Disponibilidade**

- ✅ **Master-Slave**: Replicação, failover
- ✅ **Redis Cluster**: Sharding automático
- ✅ **Sentinel**: Monitoramento e failover automático
- ✅ **Consistência**: Eventual vs Strong consistency

### **3.10. Monitoramento e Performance**

- ✅ **Comandos de Monitoramento**: INFO, MONITOR, SLOWLOG
- ✅ **Métricas**: Memória, conexões, comandos
- ✅ **Performance**: Latência, throughput, otimização
- ✅ **Debugging**: Logs, profiling, troubleshooting

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-03-redis/
├── exemplos/
│   ├── javascript/
│   │   └── redis_exemplos.js           # Exemplos completos em JS
│   ├── php/
│   │   └── redis_exemplos.php          # Exemplos completos em PHP
│   ├── csharp/
│   │   └── RedisExamples.cs            # Exemplos em C#
│   └── java/
│       └── RedisExamples.java          # Exemplos em Java
├── projetos/
│   ├── sistema-cache/                  # Sistema de cache distribuído
│   ├── chat-tempo-real/                # Chat em tempo real
│   └── analytics-dashboard/            # Dashboard de analytics
└── exercicios/
    ├── tipos-dados/                    # Exercícios com tipos de dados
    ├── cache-strategies/               # Exercícios de cache
    └── pub-sub/                        # Exercícios de pub/sub
```

### **Projetos Incluídos**

- **Sistema de Cache**: Cache distribuído para API
- **Chat em Tempo Real**: Sistema de mensagens com pub/sub
- **Dashboard de Analytics**: Métricas em tempo real

## 🎯 **Projeto do Módulo: Sistema de Cache para E-commerce**

Desenvolva um sistema completo de cache para uma plataforma de e-commerce, incluindo:

### **Requisitos Funcionais**

1. **Cache de Produtos**:
   - Cache de informações de produtos
   - Invalidação inteligente
   - Cache warming

2. **Cache de Sessões**:
   - Sessões de usuário distribuídas
   - Carrinho de compras
   - Preferências do usuário

3. **Cache de Resultados**:
   - Resultados de busca
   - Recomendações
   - Relatórios frequentes

4. **Sistema de Notificações**:
   - Notificações em tempo real
   - Eventos de sistema
   - Alertas de estoque

### **Requisitos Técnicos**

1. **Performance**:
   - Latência sub-milissegundo
   - Alta disponibilidade
   - Escalabilidade horizontal

2. **Funcionalidades**:
   - Múltiplos tipos de dados
   - Lua scripts para lógica complexa
   - Pub/Sub para tempo real

3. **Monitoramento**:
   - Métricas de performance
   - Alertas automáticos
   - Dashboard de monitoramento

### **Entregáveis**

1. **Código Fonte**: Sistema de cache completo
2. **Documentação**: Arquitetura, estratégias, métricas
3. **Relatório**: Análise de performance e otimizações
4. **Apresentação**: Demonstração das funcionalidades

## 🛠️ **Ferramentas e Tecnologias**

### **Redis**

- **Redis Server**: Servidor principal
- **Redis CLI**: Interface de linha de comando
- **Redis Sentinel**: Alta disponibilidade
- **Redis Cluster**: Escalabilidade horizontal

### **Ferramentas de Desenvolvimento**

- **RedisInsight**: Interface gráfica
- **Redis Commander**: Web UI
- **Docker**: Containers para desenvolvimento
- **Redis Stack**: Extensões avançadas

### **Drivers e SDKs**

- **JavaScript**: ioredis, node_redis
- **PHP**: phpredis, predis
- **C#**: StackExchange.Redis
- **Java**: Jedis, Lettuce

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender arquitetura in-memory
- ✅ Dominar tipos de dados Redis
- ✅ Entender estratégias de cache

### **Práticas**

- ✅ Implementar operações eficientes
- ✅ Criar sistemas de cache robustos
- ✅ Trabalhar com pub/sub
- ✅ Escrever Lua scripts

### **Avançadas**

- ✅ Otimizar performance
- ✅ Configurar clustering
- ✅ Monitorar e debugar
- ✅ Projetar arquiteturas escaláveis

## 🚀 **Casos de Uso Práticos**

### **E-commerce**

- Cache de produtos e categorias
- Sessões de usuário distribuídas
- Carrinho de compras persistente
- Notificações em tempo real

### **Gaming**

- Leaderboards e rankings
- Sessões de jogo
- Chat em tempo real
- Sistema de conquistas

### **Analytics**

- Contadores em tempo real
- Métricas de performance
- Dashboards dinâmicos
- Alertas automáticos

### **IoT**

- Dados de sensores
- Comandos de controle
- Agregações em tempo real
- Monitoramento de dispositivos

## 🔧 **Comandos Essenciais**

### **Strings**

```bash
SET key value [EX seconds] [PX milliseconds]
GET key
INCR key
DECR key
APPEND key value
```

### **Hashes**

```bash
HSET key field value
HGET key field
HGETALL key
HINCRBY key field increment
```

### **Lists**

```bash
LPUSH key value
RPUSH key value
LPOP key
RPOP key
LRANGE key start stop
```

### **Sets**

```bash
SADD key member
SMEMBERS key
SINTER key1 key2
SUNION key1 key2
```

### **Sorted Sets**

```bash
ZADD key score member
ZRANGE key start stop [WITHSCORES]
ZREVRANK key member
ZCOUNT key min max
```

## 📈 **Performance e Otimização**

### **Melhores Práticas**

- ✅ Usar tipos de dados apropriados
- ✅ Minimizar round-trips
- ✅ Usar pipelines para operações múltiplas
- ✅ Configurar TTL adequadamente

### **Monitoramento**

- ✅ Acompanhar uso de memória
- ✅ Monitorar latência de comandos
- ✅ Verificar slow queries
- ✅ Analisar padrões de acesso

### **Escalabilidade**

- ✅ Usar clustering quando necessário
- ✅ Implementar sharding manual
- ✅ Balancear carga adequadamente
- ✅ Planejar crescimento

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Implementar sistemas de cache de alta performance
- Construir aplicações em tempo real
- Otimizar aplicações existentes com Redis
- Prosseguir para o Módulo 4: Cassandra - Banco Colunar

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [Redis Documentation](https://redis.io/documentation)
- [Redis Commands](https://redis.io/commands)
- [Redis University](https://university.redis.com/)

### **Comunidade**

- [Redis Community](https://community.redis.com/)
- [Stack Overflow - Redis](https://stackoverflow.com/questions/tagged/redis)
- [Reddit - r/redis](https://www.reddit.com/r/redis/)

### **Livros Recomendados**

- "Redis in Action" - Manning
- "Redis Essentials" - Packt
- "Redis Cookbook" - O'Reilly

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
