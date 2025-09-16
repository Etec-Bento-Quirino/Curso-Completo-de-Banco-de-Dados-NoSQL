/**
 * Exemplo Prático: Comparação de Tipos de Dados NoSQL
 * 
 * Este arquivo demonstra como os mesmos dados são representados
 * em diferentes bancos NoSQL, mostrando as características
 * específicas de cada tipo de estrutura.
 */

// ========================================
// DADOS DE EXEMPLO - E-commerce
// ========================================

const produtoEcommerce = {
  id: "PROD001",
  nome: "Smartphone XYZ",
  descricao: "Smartphone com câmera de 48MP e bateria de longa duração",
  preco: 1299.99,
  categoria: "Eletrônicos",
  marca: "TechBrand",
  especificacoes: {
    tela: "6.1 polegadas",
    memoria: "128GB",
    ram: "8GB",
    sistema: "Android 13",
    bateria: "4000mAh"
  },
  cores: ["Preto", "Branco", "Azul"],
  estoque: {
    armazem_sp: 50,
    armazem_rj: 30,
    armazem_mg: 20
  },
  avaliacoes: [
    {
      usuario: "João Silva",
      nota: 5,
      comentario: "Excelente produto!",
      data: "2025-01-10"
    },
    {
      usuario: "Maria Santos",
      nota: 4,
      comentario: "Muito bom, recomendo!",
      data: "2025-01-12"
    }
  ],
  tags: ["smartphone", "android", "camera", "bateria"],
  ativo: true,
  data_cadastro: "2025-01-01T10:00:00Z",
  data_atualizacao: "2025-01-15T14:30:00Z"
};

// ========================================
// MONGODB - REPRESENTAÇÃO DOCUMENTO
// ========================================

const produtoMongoDB = {
  _id: ObjectId("507f1f77bcf86cd799439011"), // ObjectId único do MongoDB
  id: "PROD001",
  nome: "Smartphone XYZ",
  descricao: "Smartphone com câmera de 48MP e bateria de longa duração",
  preco: NumberDecimal("1299.99"), // Tipo decimal para precisão
  categoria: "Eletrônicos",
  marca: "TechBrand",
  especificacoes: {
    tela: "6.1 polegadas",
    memoria: "128GB",
    ram: "8GB",
    sistema: "Android 13",
    bateria: "4000mAh"
  },
  cores: ["Preto", "Branco", "Azul"], // Array nativo
  estoque: {
    armazem_sp: 50,
    armazem_rj: 30,
    armazem_mg: 20
  },
  avaliacoes: [
    {
      usuario: "João Silva",
      nota: 5,
      comentario: "Excelente produto!",
      data: new Date("2025-01-10") // Tipo Date nativo
    },
    {
      usuario: "Maria Santos",
      nota: 4,
      comentario: "Muito bom, recomendo!",
      data: new Date("2025-01-12")
    }
  ],
  tags: ["smartphone", "android", "camera", "bateria"],
  ativo: true,
  data_cadastro: new Date("2025-01-01T10:00:00Z"),
  data_atualizacao: new Date("2025-01-15T14:30:00Z"),
  // Campos adicionais específicos do MongoDB
  version: 1,
  metadata: {
    source: "api",
    processed: true
  }
};

// ========================================
// REDIS - REPRESENTAÇÃO KEY-VALUE
// ========================================

// Estratégia 1: Uma chave principal com JSON serializado
const redisStrategy1 = {
  "produto:PROD001": JSON.stringify(produtoEcommerce)
};

// Estratégia 2: Múltiplas chaves para diferentes campos
const redisStrategy2 = {
  // String para dados básicos
  "produto:PROD001:nome": "Smartphone XYZ",
  "produto:PROD001:preco": "1299.99",
  "produto:PROD001:categoria": "Eletrônicos",
  "produto:PROD001:ativo": "true",
  
  // Hash para especificações
  "produto:PROD001:especificacoes": {
    "tela": "6.1 polegadas",
    "memoria": "128GB",
    "ram": "8GB",
    "sistema": "Android 13",
    "bateria": "4000mAh"
  },
  
  // Hash para estoque
  "produto:PROD001:estoque": {
    "armazem_sp": "50",
    "armazem_rj": "30",
    "armazem_mg": "20"
  },
  
  // List para cores
  "produto:PROD001:cores": ["Preto", "Branco", "Azul"],
  
  // Set para tags (garante unicidade)
  "produto:PROD001:tags": ["smartphone", "android", "camera", "bateria"],
  
  // Sorted Set para avaliações (ordenado por nota)
  "produto:PROD001:avaliacoes": {
    "João Silva:5": "Excelente produto!",
    "Maria Santos:4": "Muito bom, recomendo!"
  }
};

// ========================================
// CASSANDRA - REPRESENTAÇÃO COLUMN FAMILY
// ========================================

const cassandraSchema = `
CREATE TABLE produtos (
  id TEXT PRIMARY KEY,
  nome TEXT,
  descricao TEXT,
  preco DECIMAL,
  categoria TEXT,
  marca TEXT,
  especificacoes MAP<TEXT, TEXT>,
  cores LIST<TEXT>,
  estoque MAP<TEXT, INT>,
  tags SET<TEXT>,
  ativo BOOLEAN,
  data_cadastro TIMESTAMP,
  data_atualizacao TIMESTAMP
);

CREATE TABLE avaliacoes (
  produto_id TEXT,
  usuario TEXT,
  nota INT,
  comentario TEXT,
  data TIMESTAMP,
  PRIMARY KEY (produto_id, usuario, data)
);
`;

const cassandraData = {
  // Tabela produtos
  produtos: {
    id: "PROD001",
    nome: "Smartphone XYZ",
    descricao: "Smartphone com câmera de 48MP e bateria de longa duração",
    preco: 1299.99,
    categoria: "Eletrônicos",
    marca: "TechBrand",
    especificacoes: {
      "tela": "6.1 polegadas",
      "memoria": "128GB",
      "ram": "8GB",
      "sistema": "Android 13",
      "bateria": "4000mAh"
    },
    cores: ["Preto", "Branco", "Azul"],
    estoque: {
      "armazem_sp": 50,
      "armazem_rj": 30,
      "armazem_mg": 20
    },
    tags: new Set(["smartphone", "android", "camera", "bateria"]),
    ativo: true,
    data_cadastro: "2025-01-01 10:00:00",
    data_atualizacao: "2025-01-15 14:30:00"
  },
  
  // Tabela avaliacoes (normalizada)
  avaliacoes: [
    {
      produto_id: "PROD001",
      usuario: "João Silva",
      nota: 5,
      comentario: "Excelente produto!",
      data: "2025-01-10 00:00:00"
    },
    {
      produto_id: "PROD001",
      usuario: "Maria Santos",
      nota: 4,
      comentario: "Muito bom, recomendo!",
      data: "2025-01-12 00:00:00"
    }
  ]
};

// ========================================
// NEO4J - REPRESENTAÇÃO GRAPH
// ========================================

const neo4jQueries = `
// Criar nó do produto
CREATE (p:Produto {
  id: "PROD001",
  nome: "Smartphone XYZ",
  descricao: "Smartphone com câmera de 48MP e bateria de longa duração",
  preco: 1299.99,
  ativo: true,
  data_cadastro: datetime('2025-01-01T10:00:00Z'),
  data_atualizacao: datetime('2025-01-15T14:30:00Z')
})

// Criar nós de categoria e marca
CREATE (c:Categoria {nome: "Eletrônicos"})
CREATE (m:Marca {nome: "TechBrand"})

// Criar relacionamentos
CREATE (p)-[:PERTENCE_A]->(c)
CREATE (p)-[:FABRICADO_POR]->(m)

// Criar especificações como nós
CREATE (s1:Especificacao {tipo: "tela", valor: "6.1 polegadas"})
CREATE (s2:Especificacao {tipo: "memoria", valor: "128GB"})
CREATE (s3:Especificacao {tipo: "ram", valor: "8GB"})

// Relacionar especificações ao produto
CREATE (p)-[:TEM_ESPECIFICACAO]->(s1)
CREATE (p)-[:TEM_ESPECIFICACAO]->(s2)
CREATE (p)-[:TEM_ESPECIFICACAO]->(s3)

// Criar nós de cores
CREATE (cor1:Cor {nome: "Preto"})
CREATE (cor2:Cor {nome: "Branco"})
CREATE (cor3:Cor {nome: "Azul"})

// Relacionar cores ao produto
CREATE (p)-[:DISPONIVEL_EM]->(cor1)
CREATE (p)-[:DISPONIVEL_EM]->(cor2)
CREATE (p)-[:DISPONIVEL_EM]->(cor3)

// Criar nós de armazéns
CREATE (a1:Armazem {nome: "SP", cidade: "São Paulo"})
CREATE (a2:Armazem {nome: "RJ", cidade: "Rio de Janeiro"})
CREATE (a3:Armazem {nome: "MG", cidade: "Belo Horizonte"})

// Relacionar estoque
CREATE (p)-[:ESTOQUE {quantidade: 50}]->(a1)
CREATE (p)-[:ESTOQUE {quantidade: 30}]->(a2)
CREATE (p)-[:ESTOQUE {quantidade: 20}]->(a3)

// Criar nós de usuários e avaliações
CREATE (u1:Usuario {nome: "João Silva"})
CREATE (u2:Usuario {nome: "Maria Santos"})

CREATE (u1)-[:AVALIOU {
  nota: 5,
  comentario: "Excelente produto!",
  data: date('2025-01-10')
}]->(p)

CREATE (u2)-[:AVALIOU {
  nota: 4,
  comentario: "Muito bom, recomendo!",
  data: date('2025-01-12')
}]->(p)
`;

// ========================================
// ELASTICSEARCH - REPRESENTAÇÃO SEARCH ENGINE
// ========================================

const elasticsearchMapping = {
  "mappings": {
    "properties": {
      "id": {
        "type": "keyword"
      },
      "nome": {
        "type": "text",
        "analyzer": "portuguese"
      },
      "descricao": {
        "type": "text",
        "analyzer": "portuguese"
      },
      "preco": {
        "type": "double"
      },
      "categoria": {
        "type": "keyword"
      },
      "marca": {
        "type": "keyword"
      },
      "especificacoes": {
        "type": "object",
        "properties": {
          "tela": {"type": "text"},
          "memoria": {"type": "keyword"},
          "ram": {"type": "keyword"},
          "sistema": {"type": "keyword"},
          "bateria": {"type": "keyword"}
        }
      },
      "cores": {
        "type": "keyword"
      },
      "estoque": {
        "type": "object",
        "properties": {
          "armazem_sp": {"type": "integer"},
          "armazem_rj": {"type": "integer"},
          "armazem_mg": {"type": "integer"}
        }
      },
      "avaliacoes": {
        "type": "nested",
        "properties": {
          "usuario": {"type": "keyword"},
          "nota": {"type": "integer"},
          "comentario": {"type": "text"},
          "data": {"type": "date"}
        }
      },
      "tags": {
        "type": "keyword"
      },
      "ativo": {
        "type": "boolean"
      },
      "data_cadastro": {
        "type": "date"
      },
      "data_atualizacao": {
        "type": "date"
      }
    }
  }
};

const elasticsearchDocument = {
  "id": "PROD001",
  "nome": "Smartphone XYZ",
  "descricao": "Smartphone com câmera de 48MP e bateria de longa duração",
  "preco": 1299.99,
  "categoria": "Eletrônicos",
  "marca": "TechBrand",
  "especificacoes": {
    "tela": "6.1 polegadas",
    "memoria": "128GB",
    "ram": "8GB",
    "sistema": "Android 13",
    "bateria": "4000mAh"
  },
  "cores": ["Preto", "Branco", "Azul"],
  "estoque": {
    "armazem_sp": 50,
    "armazem_rj": 30,
    "armazem_mg": 20
  },
  "avaliacoes": [
    {
      "usuario": "João Silva",
      "nota": 5,
      "comentario": "Excelente produto!",
      "data": "2025-01-10T00:00:00Z"
    },
    {
      "usuario": "Maria Santos",
      "nota": 4,
      "comentario": "Muito bom, recomendo!",
      "data": "2025-01-12T00:00:00Z"
    }
  ],
  "tags": ["smartphone", "android", "camera", "bateria"],
  "ativo": true,
  "data_cadastro": "2025-01-01T10:00:00Z",
  "data_atualizacao": "2025-01-15T14:30:00Z"
};

// ========================================
// COMPARAÇÃO DE PERFORMANCE
// ========================================

const performanceComparison = {
  "Operação": "Busca por produtos com preço entre 1000 e 1500",
  "Dados": "1 milhão de produtos",
  "Resultados": {
    "MongoDB": {
      "Tempo": "~50ms",
      "Indexação": "Índice em preço",
      "Observações": "Otimizado para consultas em documentos"
    },
    "Redis": {
      "Tempo": "~5ms",
      "Indexação": "Sorted Set por preço",
      "Observações": "Mais rápido, mas limitado por memória"
    },
    "Cassandra": {
      "Tempo": "~100ms",
      "Indexação": "Índice secundário em preço",
      "Observações": "Performance depende do particionamento"
    },
    "Neo4j": {
      "Tempo": "~200ms",
      "Indexação": "Índice em propriedade preço",
      "Observações": "Otimizado para relacionamentos, não para filtros"
    },
    "Elasticsearch": {
      "Tempo": "~30ms",
      "Indexação": "Inverted index",
      "Observações": "Excelente para busca full-text e analytics"
    }
  }
};

// ========================================
// EXPORTAÇÃO DOS EXEMPLOS
// ========================================

module.exports = {
  produtoEcommerce,
  produtoMongoDB,
  redisStrategy1,
  redisStrategy2,
  cassandraSchema,
  cassandraData,
  neo4jQueries,
  elasticsearchMapping,
  elasticsearchDocument,
  performanceComparison
};

console.log("✅ Exemplo de tipos de dados NoSQL carregado com sucesso!");
console.log("📊 Comparação entre MongoDB, Redis, Cassandra, Neo4j e Elasticsearch");
console.log("🎯 Demonstração prática de diferentes estruturas de dados");
