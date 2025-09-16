# 📊 Módulo 4: Cassandra - Banco Colunar Distribuído

## 🎯 **Objetivo do Módulo**

Este módulo explora o Apache Cassandra como banco de dados NoSQL colunar distribuído, projetado para alta disponibilidade e escalabilidade linear. Os alunos aprenderão a modelar dados para Cassandra, trabalhar com CQL e implementar soluções distribuídas robustas.

## 📚 **Tópicos Abordados**

### **4.1. Introdução ao Cassandra**

- ✅ **O que é Cassandra**: Banco colunar, distribuído, sem ponto único de falha
- ✅ **Arquitetura**: Ring topology, consistent hashing, gossip protocol
- ✅ **Características**: AP do CAP, eventual consistency, alta disponibilidade
- ✅ **Casos de Uso**: Time-series, IoT, analytics, aplicações globais

### **4.2. Arquitetura Distribuída**

- ✅ **Ring Topology**: Nós, tokens, vnodes
- ✅ **Partitioning**: Partition key, clustering columns
- ✅ **Replicação**: Replication factor, consistency levels
- ✅ **Consistency Hashing**: Distribuição uniforme, rebalancing

### **4.3. Modelagem de Dados**

- ✅ **Query-Driven Design**: Modelar para queries, não para normalização
- ✅ **Denormalização**: Trade-offs, duplicação controlada
- ✅ **Partition Keys**: Estratégias de distribuição
- ✅ **Clustering Columns**: Ordenação e agrupamento

### **4.4. CQL (Cassandra Query Language)**

- ✅ **DDL**: CREATE, ALTER, DROP (keyspaces, tables, indexes)
- ✅ **DML**: INSERT, UPDATE, DELETE, SELECT
- ✅ **Tipos de Dados**: Primitivos, coleções, UDTs
- ✅ **Constraints**: PRIMARY KEY, clustering order

### **4.5. Tipos de Dados Cassandra**

- ✅ **Tipos Primitivos**: text, int, bigint, float, double, boolean
- ✅ **Tipos Temporais**: timestamp, date, time, duration
- ✅ **Tipos Únicos**: uuid, timeuuid, blob, decimal
- ✅ **Coleções**: list, set, map
- ✅ **UDTs**: User-defined types, nested structures

### **4.6. Índices e Performance**

- ✅ **Índices Secundários**: Quando usar, limitações
- ✅ **SASI**: SSTable Attached Secondary Index
- ✅ **Materialized Views**: Views materializadas, limitações
- ✅ **ALLOW FILTERING**: Uso cuidadoso, performance

### **4.7. Consistência e Replicação**

- ✅ **Consistency Levels**: ONE, QUORUM, ALL, LOCAL\_\*
- ✅ **Read/Write Paths**: Coordenadores, replicas
- ✅ **Hinted Handoff**: Recuperação de falhas temporárias
- ✅ **Anti-Entropy**: Repair, merkle trees

### **4.8. Operações Avançadas**

- ✅ **Batch Operations**: Atomic batches, logged batches
- ✅ **Prepared Statements**: Performance, security
- ✅ **Lightweight Transactions**: IF EXISTS, IF NOT EXISTS
- ✅ **Counters**: Incremental counters, limitações

### **4.9. Time-Series e IoT**

- ✅ **Modelagem Time-Series**: TTL, wide rows
- ✅ **Data Modeling**: Partições temporais, agregações
- ✅ **IoT Patterns**: Sensores, telemetria, analytics
- ✅ **Data Lifecycle**: TTL, tombstone management

### **4.10. Monitoramento e Tuning**

- ✅ **Nodetool**: Comandos de administração
- ✅ **Métricas**: JVM, Cassandra, sistema
- ✅ **Performance Tuning**: JVM, compaction, caching
- ✅ **Troubleshooting**: Logs, debugging, recovery

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-04-cassandra/
├── exemplos/
│   ├── csharp/
│   │   └── cassandra_exemplos.cs       # Exemplos completos em C#
│   ├── java/
│   │   └── CassandraExamples.java      # Exemplos completos em Java
│   ├── javascript/
│   │   └── cassandra_exemplos.js       # Exemplos em JavaScript
│   └── php/
│       └── cassandra_exemplos.php      # Exemplos em PHP
├── projetos/
│   ├── sistema-telemetria/             # Sistema de telemetria IoT
│   ├── analytics-dashboard/            # Dashboard de analytics
│   └── sistema-notificacoes/           # Sistema de notificações
└── exercicios/
    ├── modelagem-dados/                # Exercícios de modelagem
    ├── queries-cql/                    # Exercícios de CQL
    └── performance-tuning/             # Exercícios de performance
```

### **Projetos Incluídos**

- **Sistema de Telemetria IoT**: Coleta e análise de dados de sensores
- **Dashboard de Analytics**: Métricas e relatórios em tempo real
- **Sistema de Notificações**: Notificações escaláveis e distribuídas

## 🎯 **Projeto do Módulo: Sistema de Telemetria IoT**

Desenvolva um sistema completo de telemetria para dispositivos IoT, incluindo:

### **Requisitos Funcionais**

1. **Coleta de Dados**:
   - Dados de sensores em tempo real
   - Múltiplos tipos de dispositivos
   - Geolocalização e timestamp

2. **Armazenamento**:
   - Dados históricos eficientes
   - Compressão e TTL
   - Agregações temporais

3. **Análise**:
   - Alertas em tempo real
   - Dashboards interativos
   - Relatórios históricos

4. **Escalabilidade**:
   - Milhões de dispositivos
   - Bilhões de eventos
   - Crescimento global

### **Requisitos Técnicos**

1. **Modelagem**:
   - Partições temporais otimizadas
   - Wide rows para eficiência
   - Denormalização estratégica

2. **Performance**:
   - Ingestão de alta velocidade
   - Queries otimizadas
   - Compressão eficiente

3. **Disponibilidade**:
   - Zero downtime
   - Replicação geográfica
   - Recovery automático

### **Entregáveis**

1. **Código Fonte**: Sistema de telemetria completo
2. **Documentação**: Modelagem de dados, arquitetura
3. **Relatório**: Análise de performance e escalabilidade
4. **Apresentação**: Demonstração das funcionalidades

## 🛠️ **Ferramentas e Tecnologias**

### **Cassandra**

- **Apache Cassandra**: Servidor principal
- **DataStax Enterprise**: Versão comercial
- **ScyllaDB**: Alternativa de alta performance
- **Cassandra Cluster**: Setup distribuído

### **Ferramentas de Desenvolvimento**

- **cqlsh**: Cassandra Query Language Shell
- **DataStax Studio**: IDE para Cassandra
- **Cassandra Reaper**: Repair automation
- **Medusa**: Backup e restore

### **Drivers e SDKs**

- **C#**: DataStax C# Driver
- **Java**: DataStax Java Driver
- **JavaScript**: cassandra-driver
- **PHP**: PHP Driver for Apache Cassandra

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender arquitetura distribuída
- ✅ Dominar modelagem colunar
- ✅ Entender consistência eventual

### **Práticas**

- ✅ Modelar dados para Cassandra
- ✅ Escrever CQL eficiente
- ✅ Otimizar performance
- ✅ Trabalhar com time-series

### **Avançadas**

- ✅ Projetar arquiteturas distribuídas
- ✅ Otimizar para escala
- ✅ Monitorar e debugar clusters
- ✅ Implementar recovery strategies

## 🏗️ **Padrões de Modelagem**

### **Time-Series**

```cql
CREATE TABLE sensor_readings (
    device_id uuid,
    date text,
    timestamp timestamp,
    sensor_type text,
    value double,
    location text,
    PRIMARY KEY ((device_id, date), timestamp)
) WITH CLUSTERING ORDER BY (timestamp DESC);
```

### **Wide Rows**

```cql
CREATE TABLE user_activity (
    user_id uuid,
    date text,
    hour int,
    activity_type text,
    count counter,
    PRIMARY KEY ((user_id, date), hour)
);
```

### **Denormalized Lookups**

```cql
CREATE TABLE products_by_category (
    category text,
    product_id uuid,
    name text,
    price decimal,
    PRIMARY KEY (category, product_id)
);
```

## 🔧 **Comandos Essenciais**

### **CQL Básico**

```cql
-- Criar keyspace
CREATE KEYSPACE mykeyspace
WITH REPLICATION = {'class': 'SimpleStrategy', 'replication_factor': 3};

-- Criar tabela
CREATE TABLE users (
    id uuid PRIMARY KEY,
    name text,
    email text,
    created_at timestamp
);

-- Inserir dados
INSERT INTO users (id, name, email, created_at)
VALUES (uuid(), 'João', 'joao@email.com', toTimestamp(now()));

-- Consultar dados
SELECT * FROM users WHERE id = ?;
```

### **Nodetool**

```bash
# Status do cluster
nodetool status

# Informações do nó
nodetool info

# Compaction
nodetool compact

# Repair
nodetool repair
```

## 📈 **Performance e Otimização**

### **Melhores Práticas**

- ✅ Modelar para queries específicas
- ✅ Usar partition keys adequados
- ✅ Evitar hot spots
- ✅ Configurar TTL apropriadamente

### **Monitoramento**

- ✅ Acompanhar latência de reads/writes
- ✅ Monitorar uso de disco
- ✅ Verificar compactação
- ✅ Analisar garbage collection

### **Escalabilidade**

- ✅ Planejar crescimento
- ✅ Usar consistent hashing
- ✅ Implementar sharding adequado
- ✅ Balancear carga

## 🚀 **Casos de Uso Práticos**

### **IoT e Telemetria**

- Dados de sensores
- Telemetria de veículos
- Monitoramento ambiental
- Smart cities

### **Analytics e Big Data**

- Logs de aplicação
- Métricas de sistema
- Event tracking
- Business intelligence

### **E-commerce**

- Catálogo de produtos
- Histórico de pedidos
- Recomendações
- Analytics de comportamento

### **Gaming**

- Leaderboards
- Sessões de jogo
- Eventos de jogo
- Analytics de players

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Projetar sistemas distribuídos escaláveis
- Trabalhar com big data e time-series
- Implementar soluções de alta disponibilidade
- Prosseguir para o Módulo 5: Neo4j - Banco de Grafos

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [Apache Cassandra Documentation](https://cassandra.apache.org/doc/)
- [DataStax Academy](https://academy.datastax.com/)
- [CQL Reference](https://cassandra.apache.org/doc/latest/cql/)

### **Comunidade**

- [Cassandra Mailing Lists](http://cassandra.apache.org/community/)
- [Stack Overflow - Cassandra](https://stackoverflow.com/questions/tagged/cassandra)
- [Reddit - r/cassandra](https://www.reddit.com/r/cassandra/)

### **Livros Recomendados**

- "Cassandra: The Definitive Guide" - O'Reilly
- "Cassandra High Availability" - Packt
- "Learning Apache Cassandra" - Packt

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
