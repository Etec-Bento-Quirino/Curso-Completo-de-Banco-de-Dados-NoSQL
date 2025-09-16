# 🚀 Como Iniciar o Curso de NoSQL

## 📋 **Pré-requisitos**

### **Software Necessário**
- ✅ **Docker Desktop** - Para executar os bancos de dados
- ✅ **Node.js** (versão 16+) - Para executar os exemplos
- ✅ **Git** - Para controle de versão
- ✅ **VS Code** - Editor recomendado

### **Extensões VS Code Recomendadas**
- MongoDB for VS Code
- Redis
- Cypher Query Language
- Elasticsearch

## 🛠️ **Setup Inicial**

### **1. Clone o Repositório**
```bash
git clone https://github.com/jackson-sa/curso-bancos-dados-nosql.git
cd curso-bancos-dados-nosql
```

### **2. Instale as Dependências**
```bash
npm install
```

### **3. Configure as Variáveis de Ambiente**
```bash
cp env.example .env
# Edite o arquivo .env com suas configurações
```

### **4. Inicie os Bancos de Dados**
```bash
# Iniciar todos os bancos com Docker
docker-compose up -d

# Verificar se todos estão rodando
docker-compose ps
```

### **5. Verificar Conectividade**
```bash
# Testar conexões
npm run setup
```

## 🎯 **Estrutura do Curso**

```
curso-bancos-dados-nosql/
├── modulo-01-fundamentos-nosql/     # Conceitos básicos
├── modulo-02-mongodb/               # Banco de documentos
├── modulo-03-redis/                 # Cache e key-value
├── modulo-04-cassandra/             # Banco de colunas
├── modulo-05-neo4j/                 # Banco de grafos
├── modulo-06-elasticsearch/         # Search engine
├── modulo-07-performance/           # Otimização
├── modulo-08-seguranca/             # Segurança
├── modulo-09-devops/                # Integração
├── modulo-10-projeto-final/         # Projeto integrador
├── exemplos/                        # Exemplos práticos
├── scripts/                         # Scripts de setup
└── projetos/                        # Projetos finais
```

## 📚 **Ordem de Estudo**

### **Fase 1: Fundamentos (Módulo 1)**
1. Conceitos de NoSQL
2. Tipos de dados NoSQL
3. CAP Theorem
4. Escalabilidade

### **Fase 2: Bancos Específicos (Módulos 2-6)**
1. MongoDB (Documentos)
2. Redis (Cache)
3. Cassandra (Colunas)
4. Neo4j (Grafos)
5. Elasticsearch (Busca)

### **Fase 3: Avançado (Módulos 7-10)**
1. Performance
2. Segurança
3. DevOps
4. Projeto Final

## 🌐 **Interfaces Web Disponíveis**

Após iniciar o Docker Compose, você terá acesso a:

| Serviço | URL | Usuário | Senha |
|---------|-----|---------|-------|
| **MongoDB Express** | http://localhost:8081 | admin | admin123 |
| **Redis Commander** | http://localhost:8082 | - | - |
| **Neo4j Browser** | http://localhost:7474 | neo4j | neo4j123 |
| **Kibana** | http://localhost:5601 | - | - |
| **Aplicação** | http://localhost:3000 | - | - |

## 🎮 **Primeiros Passos**

### **1. Teste o MongoDB**
```bash
# Conectar ao MongoDB
docker exec -it nosql_mongodb mongosh -u admin -p password123

# Criar primeiro documento
use curso_nosql
db.produtos.insertOne({nome: "Teste", preco: 100})
```

### **2. Teste o Redis**
```bash
# Conectar ao Redis
docker exec -it nosql_redis redis-cli -a redis123

# Criar primeira chave
SET teste "Hello Redis"
GET teste
```

### **3. Teste o Neo4j**
```bash
# Acesse http://localhost:7474
# Execute: CREATE (n:Teste {nome: "Hello Neo4j"}) RETURN n
```

## 📖 **Recursos Adicionais**

### **Documentação Oficial**
- [MongoDB Docs](https://docs.mongodb.com/)
- [Redis Docs](https://redis.io/documentation)
- [Cassandra Docs](https://cassandra.apache.org/doc/)
- [Neo4j Docs](https://neo4j.com/docs/)
- [Elasticsearch Docs](https://www.elastic.co/guide/)

### **Livros Recomendados**
- "NoSQL Distilled" - Martin Fowler
- "MongoDB: The Definitive Guide" - Kristina Chodorow
- "Redis in Action" - Josiah Carlson
- "Learning Neo4j" - Rik Van Bruggen

## 🆘 **Problemas Comuns**

### **Docker não inicia**
```bash
# Verificar se Docker Desktop está rodando
docker --version
docker-compose --version
```

### **Porta já em uso**
```bash
# Verificar processos usando as portas
netstat -tulpn | grep :27017
netstat -tulpn | grep :6379
```

### **Erro de conexão**
```bash
# Verificar logs dos containers
docker-compose logs mongodb
docker-compose logs redis
```

## 🎯 **Objetivos de Aprendizado**

Ao final do curso, você será capaz de:

- ✅ **Escolher** o banco NoSQL adequado para cada cenário
- ✅ **Projetar** esquemas eficientes
- ✅ **Implementar** soluções NoSQL robustas
- ✅ **Otimizar** performance
- ✅ **Integrar** múltiplos bancos em uma arquitetura

## 🚀 **Vamos Começar!**

1. **Configure o ambiente** seguindo os passos acima
2. **Acesse o Módulo 1** para começar os fundamentos
3. **Execute os exemplos** práticos
4. **Participe da comunidade** para tirar dúvidas

---

**Bons estudos! 🎓**

*ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL*
