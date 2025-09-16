# 📄 Módulo 2: MongoDB - Banco de Documentos

## 🎯 **Objetivo do Módulo**

Este módulo aprofunda os conceitos e práticas do MongoDB, o principal banco de dados NoSQL orientado a documentos. Os alunos aprenderão a modelar dados, executar operações CRUD avançadas, trabalhar com agregações complexas e otimizar a performance de aplicações MongoDB.

## 📚 **Tópicos Abordados**

### **2.1. Introdução ao MongoDB**

- ✅ **O que é MongoDB**: Banco de documentos, BSON, coleções e documentos
- ✅ **Arquitetura**: Sharding, replicação, balanceamento de carga
- ✅ **Instalação e Configuração**: MongoDB Community Server, MongoDB Atlas
- ✅ **Ferramentas**: MongoDB Compass, MongoDB Shell, drivers

### **2.2. Modelagem de Dados em Documentos**

- ✅ **Estratégias de Modelagem**: Embedding vs Referencing
- ✅ **Schema Design**: Flexibilidade, normalização e desnormalização
- ✅ **Padrões de Modelagem**: One-to-One, One-to-Many, Many-to-Many
- ✅ **Considerações de Performance**: Tamanho de documentos, profundidade

### **2.3. Tipos de Dados BSON**

- ✅ **Tipos Primitivos**: String, Number, Boolean, Date, Null
- ✅ **Tipos Especiais**: ObjectId, Binary, Code, Decimal128
- ✅ **Tipos Compostos**: Array, Object, RegExp
- ✅ **Tipos Geográficos**: Point, LineString, Polygon

### **2.4. Operações CRUD Avançadas**

- ✅ **Create**: insertOne, insertMany, upsert
- ✅ **Read**: find, findOne, projections, sorting, limiting
- ✅ **Update**: updateOne, updateMany, array operators
- ✅ **Delete**: deleteOne, deleteMany, soft delete

### **2.5. Queries e Filtros Complexos**

- ✅ **Operadores de Comparação**: $eq, $ne, $gt, $gte, $lt, $lte, $in, $nin
- ✅ **Operadores Lógicos**: $and, $or, $not, $nor
- ✅ **Operadores de Array**: $all, $elemMatch, $size
- ✅ **Operadores de Existência**: $exists, $type

### **2.6. Agregação e Pipelines**

- ✅ **Pipeline Stages**: $match, $group, $sort, $limit, $skip
- ✅ **Operadores de Agregação**: $sum, $avg, $min, $max, $count
- ✅ **Operadores de Array**: $push, $addToSet, $unwind
- ✅ **Joins**: $lookup, $graphLookup

### **2.7. Índices e Performance**

- ✅ **Tipos de Índices**: Single, Compound, Multikey, Text, Geospatial
- ✅ **Índices Especiais**: TTL, Partial, Sparse, Unique
- ✅ **Análise de Performance**: explain(), profiler
- ✅ **Estratégias de Otimização**: Index hints, covered queries

### **2.8. Transações e Consistência**

- ✅ **Transações ACID**: Início, commit, rollback
- ✅ **Isolamento**: Read concerns, write concerns
- ✅ **Replica Sets**: Consistência eventual, strong consistency
- ✅ **Sharding**: Distribuição de dados, chunk balancing

### **2.9. Busca de Texto e Geográfica**

- ✅ **Full-Text Search**: Índices de texto, scoring, stemming
- ✅ **Geospatial Queries**: $near, $geoWithin, $geoIntersects
- ✅ **GeoJSON**: Tipos de geometria, coordenadas
- ✅ **Busca Híbrida**: Combinando texto e geografia

### **2.10. Change Streams e Tempo Real**

- ✅ **Change Streams**: Monitoramento de mudanças
- ✅ **Eventos**: insert, update, delete, replace
- ✅ **Filtros**: Por operação, por namespace, por documento
- ✅ **Aplicações**: Replicação, cache invalidation, analytics

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-02-mongodb/
├── exemplos/
│   ├── javascript/
│   │   └── mongodb_exemplos.js          # Exemplos completos em JS
│   ├── csharp/
│   │   └── MongoDBExamples.cs           # Exemplos completos em C#
│   ├── php/
│   │   └── mongodb_exemplos.php         # Exemplos em PHP
│   └── java/
│       └── MongoDBExamples.java         # Exemplos em Java
├── projetos/
│   ├── sistema-ecommerce/               # Sistema de e-commerce
│   ├── blog-cms/                       # Sistema de blog/CMS
│   └── analytics-dashboard/            # Dashboard de analytics
└── exercicios/
    ├── modelagem-dados/                # Exercícios de modelagem
    ├── queries-complexas/              # Exercícios de queries
    └── otimizacao-performance/         # Exercícios de performance
```

### **Projetos Incluídos**

- **Sistema de E-commerce**: Produtos, pedidos, usuários, categorias
- **Blog/CMS**: Posts, comentários, tags, autores
- **Dashboard de Analytics**: Métricas, relatórios, visualizações

## 🎯 **Projeto do Módulo: Sistema de Gerenciamento de Produtos**

Desenvolva um sistema completo de gerenciamento de produtos para uma loja online, incluindo:

### **Requisitos Funcionais**

1. **Gestão de Produtos**:
   - Cadastro com especificações técnicas
   - Categorias e subcategorias
   - Controle de estoque por armazém
   - Preços e promoções

2. **Gestão de Usuários**:
   - Perfis de clientes e administradores
   - Histórico de compras
   - Listas de desejos

3. **Sistema de Pedidos**:
   - Carrinho de compras
   - Processamento de pedidos
   - Rastreamento de entregas

4. **Analytics e Relatórios**:
   - Produtos mais vendidos
   - Análise de comportamento
   - Métricas de performance

### **Requisitos Técnicos**

1. **Modelagem de Dados**:
   - Documentos bem estruturados
   - Relacionamentos otimizados
   - Índices estratégicos

2. **Performance**:
   - Queries otimizadas
   - Agregações eficientes
   - Monitoramento de performance

3. **Funcionalidades Avançadas**:
   - Busca de texto completo
   - Filtros geográficos
   - Change streams para tempo real

### **Entregáveis**

1. **Código Fonte**: Aplicação completa funcional
2. **Documentação**: Modelagem de dados, queries, índices
3. **Relatório**: Análise de performance e otimizações
4. **Apresentação**: Demonstração das funcionalidades

## 🛠️ **Ferramentas e Tecnologias**

### **MongoDB**

- **MongoDB Community Server**: Servidor local
- **MongoDB Atlas**: Serviço em nuvem
- **MongoDB Compass**: Interface gráfica
- **MongoDB Shell**: Linha de comando

### **Drivers e SDKs**

- **JavaScript**: MongoDB Node.js Driver
- **C#**: MongoDB .NET Driver
- **PHP**: MongoDB PHP Library
- **Java**: MongoDB Java Driver

### **Ferramentas de Desenvolvimento**

- **Docker**: Containers para desenvolvimento
- **Postman**: Testes de API
- **Robo 3T**: Cliente alternativo
- **Studio 3T**: IDE para MongoDB

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender a arquitetura do MongoDB
- ✅ Dominar modelagem de documentos
- ✅ Entender tipos de dados BSON

### **Práticas**

- ✅ Implementar operações CRUD eficientes
- ✅ Criar pipelines de agregação complexos
- ✅ Otimizar queries e índices
- ✅ Trabalhar com transações

### **Avançadas**

- ✅ Implementar busca de texto e geográfica
- ✅ Configurar change streams
- ✅ Monitorar e otimizar performance
- ✅ Projetar arquiteturas escaláveis

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Trabalhar com bancos de dados de documentos em produção
- Otimizar aplicações MongoDB complexas
- Implementar funcionalidades avançadas de busca e analytics
- Prosseguir para o Módulo 3: Redis - Cache e Key-Value

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [MongoDB Manual](https://docs.mongodb.com/)
- [MongoDB University](https://university.mongodb.com/)
- [MongoDB Blog](https://www.mongodb.com/blog)

### **Comunidade**

- [MongoDB Community Forums](https://community.mongodb.com/)
- [Stack Overflow - MongoDB](https://stackoverflow.com/questions/tagged/mongodb)
- [Reddit - r/MongoDB](https://www.reddit.com/r/MongoDB/)

### **Livros Recomendados**

- "MongoDB: The Definitive Guide" - O'Reilly
- "MongoDB Applied Design Patterns" - O'Reilly
- "MongoDB in Action" - Manning

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
