# 🏗️ Módulo 1: Fundamentos de NoSQL

## 🎯 **Objetivo do Módulo**

Este módulo introduz os conceitos fundamentais dos bancos de dados NoSQL, explorando as diferenças em relação aos bancos relacionais tradicionais. Os alunos aprenderão sobre os diferentes tipos de bancos NoSQL, seus tipos de dados específicos, o CAP Theorem e estratégias de escalabilidade e particionamento.

## 📚 **Tópicos Abordados**

### **1.1. Conceitos Fundamentais**

- ✅ **Diferenças SQL vs NoSQL**: Schema, escalabilidade, consistência, transações
- ✅ **Vantagens e Desvantagens**: Flexibilidade, performance, maturidade
- ✅ **Casos de Uso**: Quando usar NoSQL vs SQL
- ✅ **Evolução**: História e tendências dos bancos NoSQL

### **1.2. Tipos de Dados NoSQL**

- ✅ **Estruturas Fundamentais**: JSON/BSON, Key-Value, Column Family, Graph
- ✅ **Tipos por Banco**: MongoDB BSON, Redis structures, Cassandra CQL, Neo4j nodes
- ✅ **Elasticsearch Fields**: Text, keyword, geo_point, object types
- ✅ **Comparação**: Como os mesmos dados são representados em diferentes bancos

### **1.3. CAP Theorem**

- ✅ **Conceitos**: Consistency, Availability, Partition tolerance
- ✅ **Escolhas de Design**: Como bancos NoSQL fazem suas escolhas CAP
- ✅ **Trade-offs**: Análise de compromissos entre consistência, disponibilidade e particionamento
- ✅ **Casos Práticos**: Aplicação do CAP Theorem em cenários reais

### **1.4. Escalabilidade e Particionamento**

- ✅ **Escalabilidade Vertical vs Horizontal**: Scale up vs Scale out
- ✅ **Estratégias de Sharding**: Fragmentação de dados
- ✅ **Replicação**: Alta disponibilidade e balanceamento de carga
- ✅ **Consistência Eventual**: Trade-offs de consistência em sistemas distribuídos

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-01-fundamentos-nosql/
├── exemplos/
│   └── tipos_dados_comparacao.js        # Comparação de tipos entre bancos
├── projetos/
│   ├── sistema-ecommerce/               # Sistema de e-commerce
│   ├── rede-social/                     # Rede social
│   └── plataforma-iot/                  # Plataforma IoT
└── exercicios/
    ├── mapeamento-tipos/                # Exercícios de mapeamento
    ├── analise-cap-theorem/             # Exercícios CAP Theorem
    └── estrategias-particionamento/     # Exercícios de particionamento
```

### **Projetos Incluídos**

- **Sistema de E-commerce**: Múltiplos tipos de dados e relacionamentos
- **Rede Social**: Grafos e relacionamentos complexos
- **Plataforma IoT**: Time-series e dados de sensores

## 🎯 **Projeto do Módulo: Sistema de Comparação de Tipos de Dados**

Desenvolva um sistema que demonstre como os mesmos dados podem ser representados e manipulados em diferentes bancos NoSQL:

### **Requisitos Funcionais**

1. **Modelagem de Dados**:
   - Sistema de usuários com perfis complexos
   - Produtos com especificações técnicas
   - Pedidos e transações
   - Relacionamentos sociais

2. **Implementação Multi-Banco**:
   - MongoDB para perfis de usuários
   - Redis para cache e sessões
   - Cassandra para dados transacionais
   - Neo4j para relacionamentos
   - Elasticsearch para busca

3. **Comparação de Performance**:
   - Benchmarks de operações CRUD
   - Análise de consumo de recursos
   - Comparação de latência
   - Análise de escalabilidade

### **Requisitos Técnicos**

1. **Dados de Teste**:
   - 100.000 usuários
   - 1.000.000 produtos
   - 10.000.000 pedidos
   - Relacionamentos complexos

2. **Métricas**:
   - Tempo de resposta
   - Throughput
   - Uso de memória
   - Uso de disco

3. **Relatórios**:
   - Comparação de performance
   - Análise de trade-offs
   - Recomendações de uso

### **Entregáveis**

1. **Código Fonte**: Sistema completo de comparação
2. **Documentação**: Análise de tipos de dados e performance
3. **Relatório**: Comparação detalhada entre bancos
4. **Apresentação**: Demonstração dos resultados

## 🛠️ **Ferramentas e Tecnologias**

### **Bancos de Dados**

- **MongoDB**: Banco de documentos
- **Redis**: Cache e chave-valor
- **Cassandra**: Banco colunar
- **Neo4j**: Banco de grafos
- **Elasticsearch**: Busca e análise

### **Ferramentas de Desenvolvimento**

- **Docker**: Containers para bancos
- **Docker Compose**: Orquestração local
- **Benchmarking**: Ferramentas de performance
- **Monitoring**: Monitoramento de recursos

### **Linguagens de Programação**

- **JavaScript**: Node.js para desenvolvimento
- **Python**: Análise de dados e benchmarking
- **Java**: Aplicações enterprise
- **Go**: Performance e concorrência

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender diferenças entre SQL e NoSQL
- ✅ Dominar tipos de dados NoSQL
- ✅ Entender CAP Theorem
- ✅ Conhecer estratégias de escalabilidade

### **Práticas**

- ✅ Implementar dados em múltiplos bancos
- ✅ Comparar performance entre bancos
- ✅ Analisar trade-offs de cada abordagem
- ✅ Escolher banco adequado para cada caso

### **Avançadas**

- ✅ Projetar arquiteturas híbridas
- ✅ Otimizar para diferentes tipos de dados
- ✅ Implementar estratégias de particionamento
- ✅ Monitorar e analisar performance

## 📈 **Comparação SQL vs NoSQL**

### **SQL (Relacional)**

```
┌─────────────────┬─────────────────────────────────┐
│ Aspecto         │ Característica                  │
├─────────────────┼─────────────────────────────────┤
│ Schema          │ Rígido e pré-definido          │
│ Escalabilidade  │ Vertical (mais CPU/RAM)        │
│ ACID            │ Suporte completo               │
│ Joins           │ Complexos e poderosos          │
│ Consistência    │ Forte                          │
│ Transações      │ Multi-tabela                   │
└─────────────────┴─────────────────────────────────┘
```

### **NoSQL (Não-Relacional)**

```
┌─────────────────┬─────────────────────────────────┐
│ Aspecto         │ Característica                  │
├─────────────────┼─────────────────────────────────┤
│ Schema          │ Flexível e dinâmico            │
│ Escalabilidade  │ Horizontal (mais servidores)   │
│ ACID            │ Suporte limitado               │
│ Joins           │ Limitados ou inexistentes      │
│ Consistência    │ Eventual ou fraca              │
│ Transações      │ Limitadas                      │
└─────────────────┴─────────────────────────────────┘
```

## 🔧 **Tipos de Dados por Banco**

### **MongoDB - BSON Types**

```javascript
{
  // Tipos primitivos
  string: "texto",
  int32: NumberInt(42),
  int64: NumberLong(123456789012345),
  double: 3.14159,
  boolean: true,
  
  // Tipos especiais
  objectId: ObjectId("507f1f77bcf86cd799439011"),
  date: new Date("2025-01-15"),
  binary: BinData(0, "SGVsbG8gV29ybGQ="),
  code: Code("function() { return 'Hello'; }"),
  decimal128: NumberDecimal("123.456"),
  
  // Tipos compostos
  array: [1, 2, 3, "quatro"],
  embedded: {
    campo1: "valor1",
    campo2: "valor2"
  }
}
```

### **Redis - Data Structures**

```bash
# String
SET usuario:123 "João Silva"

# Hash
HSET produto:001 nome "Smartphone" preco 1299.99

# List
LPUSH carrinho:user123 "produto:001" "produto:002"

# Set
SADD tags:produto001 "eletrônicos" "smartphone"

# Sorted Set
ZADD ranking:produtos 100 "produto:001" 95 "produto:002"
```

### **Cassandra - CQL Types**

```sql
CREATE TABLE usuarios (
  id UUID PRIMARY KEY,
  nome TEXT,
  idade INT,
  salario DECIMAL,
  ativo BOOLEAN,
  data_nascimento DATE,
  timestamp_criacao TIMESTAMP,
  precos MAP<TEXT, DECIMAL>,
  tags SET<TEXT>,
  historico LIST<TIMESTAMP>
);
```

### **Neo4j - Graph Types**

```cypher
CREATE (p:Pessoa {
  nome: "João Silva",
  idade: 30,
  email: "joao@email.com",
  data_nascimento: date('1994-01-15'),
  salario: 5000.00
})

CREATE (p1:Pessoa {nome: "João"})-[:AMIGO_DE {
  desde: date('2020-01-01'),
  proximidade: 0.8
}]->(p2:Pessoa {nome: "Maria"})
```

### **Elasticsearch - Field Types**

```json
{
  "mappings": {
    "properties": {
      "nome": {"type": "text"},
      "idade": {"type": "integer"},
      "salario": {"type": "double"},
      "ativo": {"type": "boolean"},
      "data_cadastro": {"type": "date"},
      "localizacao": {"type": "geo_point"},
      "tags": {"type": "keyword"},
      "endereco": {
        "type": "object",
        "properties": {
          "rua": {"type": "text"},
          "cidade": {"type": "keyword"},
          "cep": {"type": "keyword"}
        }
      }
    }
  }
}
```

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Entender as características de cada tipo de banco NoSQL
- Escolher o banco adequado para cada cenário
- Implementar dados em múltiplos bancos
- Prosseguir para o Módulo 2: MongoDB - Banco de Documentos

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [NoSQL Database Types](https://nosql-database.org/)
- [CAP Theorem](https://en.wikipedia.org/wiki/CAP_theorem)
- [NoSQL vs SQL](https://www.mongodb.com/nosql-explained/nosql-vs-sql)

### **Comunidade**

- [NoSQL Community](https://nosql-database.org/)
- [Stack Overflow - NoSQL](https://stackoverflow.com/questions/tagged/nosql)
- [Reddit - r/nosql](https://www.reddit.com/r/nosql/)

### **Livros Recomendados**

- "NoSQL Distilled" - Pramod Sadalage
- "Seven Databases in Seven Weeks" - Eric Redmond
- "Designing Data-Intensive Applications" - Martin Kleppmann

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
