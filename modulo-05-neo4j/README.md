# 🌳 Módulo 5: Neo4j - Banco de Grafos

## 🎯 **Objetivo do Módulo**

Este módulo explora o Neo4j como banco de dados de grafos líder de mercado, focado em relacionamentos e conexões complexas entre dados. Os alunos aprenderão a modelar dados em grafos, trabalhar com Cypher Query Language e implementar algoritmos de grafos para análise avançada.

## 📚 **Tópicos Abordados**

### **5.1. Introdução ao Neo4j**

- ✅ **O que é Neo4j**: Banco de grafos nativo, ACID compliance
- ✅ **Conceitos de Grafos**: Nós, relacionamentos, propriedades, labels
- ✅ **Arquitetura**: Property graph model, storage engine
- ✅ **Casos de Uso**: Redes sociais, recomendação, fraud detection, knowledge graphs

### **5.2. Modelo de Dados em Grafos**

- ✅ **Property Graph**: Nós, edges, propriedades, labels
- ✅ **Node Labels**: Categorização, herança, múltiplas labels
- ✅ **Relationship Types**: Direcionais, não-direcionais, tipados
- ✅ **Properties**: Tipos de dados, indexação, constraints

### **5.3. Cypher Query Language**

- ✅ **Syntax Básica**: MATCH, RETURN, WHERE, CREATE
- ✅ **Patterns**: Node patterns, relationship patterns
- ✅ **Clauses**: WITH, ORDER BY, LIMIT, SKIP
- ✅ **Functions**: Agregação, string, temporal, espacial

### **5.4. Operações CRUD**

- ✅ **Create**: Nós, relacionamentos, propriedades
- ✅ **Read**: Queries simples e complexas
- ✅ **Update**: SET, REMOVE, MERGE
- ✅ **Delete**: DELETE, DETACH DELETE

### **5.5. Tipos de Dados Neo4j**

- ✅ **Tipos Primitivos**: String, Integer, Float, Boolean
- ✅ **Tipos Temporais**: Date, Time, DateTime, LocalDateTime
- ✅ **Tipos Espaciais**: Point, LineString, Polygon
- ✅ **Tipos Especiais**: Duration, List, Map

### **5.6. Queries Avançadas**

- ✅ **Joins**: OPTIONAL MATCH, LEFT JOIN
- ✅ **Subqueries**: CALL, YIELD, WITH
- ✅ **UNION**: Combinação de resultados
- ✅ **EXISTS**: Verificação de existência

### **5.7. Algoritmos de Grafos**

- ✅ **Path Finding**: shortestPath, allShortestPaths
- ✅ **Centrality**: PageRank, Betweenness, Closeness
- ✅ **Community Detection**: Label Propagation, Louvain
- ✅ **Similarity**: Jaccard, Cosine, Euclidean

### **5.8. Índices e Constraints**

- ✅ **Single Property Index**: Performance, uniqueness
- ✅ **Composite Index**: Múltiplas propriedades
- ✅ **Full-Text Index**: Busca de texto
- ✅ **Constraints**: UNIQUE, NOT NULL, EXISTS

### **5.9. APOC e Extensões**

- ✅ **APOC Library**: Procedures e functions
- ✅ **Data Import/Export**: CSV, JSON, XML
- ✅ **Graph Algorithms**: Algoritmos avançados
- ✅ **Utilities**: String, date, math functions

### **5.10. Performance e Otimização**

- ✅ **Query Optimization**: EXPLAIN, PROFILE
- ✅ **Indexing Strategy**: Quando criar índices
- ✅ **Memory Management**: Heap, page cache
- ✅ **Monitoring**: Neo4j Browser, Neo4j Desktop

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-05-neo4j/
├── exemplos/
│   ├── java/
│   │   └── Neo4jExamples.java          # Exemplos completos em Java
│   ├── javascript/
│   │   └── neo4j_exemplos.js           # Exemplos em JavaScript
│   ├── csharp/
│   │   └── Neo4jExamples.cs            # Exemplos em C#
│   └── php/
│       └── neo4j_exemplos.php          # Exemplos em PHP
├── projetos/
│   ├── rede-social/                    # Rede social com recomendação
│   ├── sistema-fraude/                 # Detecção de fraude
│   └── knowledge-graph/                # Grafo de conhecimento
└── exercicios/
    ├── modelagem-grafos/               # Exercícios de modelagem
    ├── queries-cypher/                 # Exercícios de Cypher
    └── algoritmos-grafos/              # Exercícios de algoritmos
```

### **Projetos Incluídos**

- **Rede Social**: Sistema de amizades e recomendação
- **Sistema de Fraude**: Detecção de padrões suspeitos
- **Knowledge Graph**: Grafo de conhecimento empresarial

## 🎯 **Projeto do Módulo: Sistema de Recomendação**

Desenvolva um sistema completo de recomendação baseado em grafos, incluindo:

### **Requisitos Funcionais**

1. **Modelagem de Dados**:
   - Usuários, produtos, categorias
   - Relacionamentos de compra, visualização
   - Avaliações e preferências

2. **Sistema de Recomendação**:
   - Recomendações colaborativas
   - Filtros baseados em conteúdo
   - Recomendações híbridas

3. **Análise de Comportamento**:
   - Padrões de navegação
   - Análise de comunidades
   - Detecção de influenciadores

4. **Interface de Usuário**:
   - Dashboard de recomendações
   - Visualização de grafos
   - Métricas de performance

### **Requisitos Técnicos**

1. **Modelagem**:
   - Grafo bem estruturado
   - Relacionamentos otimizados
   - Propriedades relevantes

2. **Algoritmos**:
   - PageRank para influência
   - Community detection
   - Path finding para similaridade

3. **Performance**:
   - Queries otimizadas
   - Índices estratégicos
   - Cache de resultados

### **Entregáveis**

1. **Código Fonte**: Sistema de recomendação completo
2. **Documentação**: Modelagem de grafo, algoritmos
3. **Relatório**: Análise de performance e precisão
4. **Apresentação**: Demonstração das funcionalidades

## 🛠️ **Ferramentas e Tecnologias**

### **Neo4j**

- **Neo4j Community**: Versão open source
- **Neo4j Enterprise**: Versão comercial
- **Neo4j Aura**: Serviço em nuvem
- **Neo4j Desktop**: Ambiente de desenvolvimento

### **Ferramentas de Desenvolvimento**

- **Neo4j Browser**: Interface web
- **Neo4j Bloom**: Visualização de grafos
- **APOC Library**: Extensões e procedures
- **Graph Algorithms**: Algoritmos avançados

### **Drivers e SDKs**

- **Java**: Neo4j Java Driver
- **JavaScript**: neo4j-driver
- **C#**: Neo4j .NET Driver
- **PHP**: neo4j-php-client

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender modelo de grafos
- ✅ Dominar Cypher Query Language
- ✅ Entender algoritmos de grafos

### **Práticas**

- ✅ Modelar dados em grafos
- ✅ Escrever queries Cypher eficientes
- ✅ Implementar algoritmos de grafos
- ✅ Otimizar performance

### **Avançadas**

- ✅ Projetar knowledge graphs
- ✅ Implementar sistemas de recomendação
- ✅ Detectar fraudes e anomalias
- ✅ Analisar redes sociais

## 🔧 **Comandos Cypher Essenciais**

### **CRUD Básico**

```cypher
// Criar nós
CREATE (u:User {name: 'João', email: 'joao@email.com'})
CREATE (p:Product {name: 'Smartphone', price: 999.99})

// Criar relacionamentos
MATCH (u:User), (p:Product)
WHERE u.name = 'João' AND p.name = 'Smartphone'
CREATE (u)-[:PURCHASED {date: datetime(), rating: 5}]->(p)

// Consultar dados
MATCH (u:User)-[:PURCHASED]->(p:Product)
RETURN u.name, p.name, p.price

// Atualizar propriedades
MATCH (u:User {name: 'João'})
SET u.lastLogin = datetime()
RETURN u

// Deletar nós e relacionamentos
MATCH (u:User {name: 'João'})
DETACH DELETE u
```

### **Queries Avançadas**

```cypher
// Path mais curto
MATCH (u1:User {name: 'João'}), (u2:User {name: 'Maria'})
MATCH path = shortestPath((u1)-[*]-(u2))
RETURN path

// Recomendações baseadas em amigos
MATCH (u:User {name: 'João'})-[:FRIEND]->(friend)-[:PURCHASED]->(p:Product)
WHERE NOT (u)-[:PURCHASED]->(p)
RETURN p.name, count(friend) as recommendations
ORDER BY recommendations DESC
LIMIT 5

// Algoritmo PageRank
CALL gds.pageRank.stream('user-graph')
YIELD nodeId, score
RETURN gds.util.asNode(nodeId).name AS name, score
ORDER BY score DESC
```

## 📈 **Performance e Otimização**

### **Melhores Práticas**

- ✅ Usar índices apropriados
- ✅ Limitar resultados com LIMIT
- ✅ Evitar queries cartesianas
- ✅ Usar PROFILE para análise

### **Monitoramento**

- ✅ Acompanhar tempo de queries
- ✅ Monitorar uso de memória
- ✅ Verificar locks e deadlocks
- ✅ Analisar logs de performance

### **Escalabilidade**

- ✅ Particionar grafos grandes
- ✅ Usar clustering quando necessário
- ✅ Implementar cache de queries
- ✅ Otimizar algoritmos

## 🚀 **Casos de Uso Práticos**

### **Rede Social**

- Conexões entre usuários
- Recomendações de amigos
- Análise de influência
- Detecção de comunidades

### **E-commerce**

- Recomendações de produtos
- Análise de cestas de compra
- Detecção de fraudes
- Segmentação de clientes

### **Knowledge Management**

- Grafo de conhecimento
- Busca semântica
- Análise de documentos
- Descoberta de insights

### **Fraud Detection**

- Detecção de padrões suspeitos
- Análise de transações
- Identificação de redes
- Scoring de risco

## 🧮 **Algoritmos de Grafos**

### **Centrality**

- **PageRank**: Influência e importância
- **Betweenness**: Intermediação
- **Closeness**: Proximidade
- **Degree**: Conectividade

### **Community Detection**

- **Label Propagation**: Comunidades simples
- **Louvain**: Comunidades modulares
- **Weakly Connected**: Componentes
- **Strongly Connected**: Componentes direcionais

### **Similarity**

- **Jaccard**: Similaridade de conjuntos
- **Cosine**: Similaridade vetorial
- **Euclidean**: Distância euclidiana
- **Pearson**: Correlação

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Projetar sistemas baseados em relacionamentos
- Implementar algoritmos de grafos avançados
- Construir sistemas de recomendação
- Prosseguir para o Módulo 6: Elasticsearch - Busca e Análise

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [Neo4j Documentation](https://neo4j.com/docs/)
- [Cypher Manual](https://neo4j.com/docs/cypher-manual/)
- [Graph Algorithms](https://neo4j.com/docs/graph-algorithms/)

### **Comunidade**

- [Neo4j Community](https://community.neo4j.com/)
- [Stack Overflow - Neo4j](https://stackoverflow.com/questions/tagged/neo4j)
- [Reddit - r/neo4j](https://www.reddit.com/r/neo4j/)

### **Livros Recomendados**

- "Graph Databases" - O'Reilly
- "Neo4j in Action" - Manning
- "Learning Neo4j" - Packt

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
