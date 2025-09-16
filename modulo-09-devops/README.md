# ⚙️ Módulo 9: DevOps e Operações NoSQL

## 🎯 **Objetivo do Módulo**

Este módulo aborda práticas DevOps aplicadas a bancos de dados NoSQL, incluindo automação, CI/CD, infraestrutura como código, monitoramento e operações em produção. Os alunos aprenderão a automatizar operações, implementar pipelines de deploy e gerenciar sistemas NoSQL em escala.

## 📚 **Tópicos Abordados**

### **9.1. Fundamentos de DevOps**

- ✅ **Cultura DevOps**: Colaboração, automação, feedback
- ✅ **Infrastructure as Code**: Terraform, CloudFormation
- ✅ **Configuration Management**: Ansible, Puppet, Chef
- ✅ **Containerization**: Docker, Kubernetes

### **9.2. Automação de Infraestrutura**

- ✅ **Provisioning**: Criação automática de recursos
- ✅ **Configuration**: Configuração automatizada
- ✅ **Orchestration**: Orquestração de serviços
- ✅ **Scaling**: Escalabilidade automática

### **9.3. CI/CD para NoSQL**

- ✅ **Continuous Integration**: Integração contínua
- ✅ **Continuous Deployment**: Deploy contínuo
- ✅ **Database Migrations**: Migrações de schema
- ✅ **Data Pipeline**: Pipelines de dados

### **9.4. Containerização**

- ✅ **Docker**: Containers para bancos NoSQL
- ✅ **Docker Compose**: Orquestração local
- ✅ **Kubernetes**: Orquestração em escala
- ✅ **Helm**: Gerenciamento de charts

### **9.5. Cloud Platforms**

- ✅ **AWS**: DynamoDB, DocumentDB, ElastiCache
- ✅ **Azure**: Cosmos DB, Redis Cache
- ✅ **Google Cloud**: Firestore, Bigtable, Memorystore
- ✅ **Multi-Cloud**: Estratégias híbridas

### **9.6. Monitoring e Observabilidade**

- ✅ **Application Monitoring**: APM, métricas
- ✅ **Infrastructure Monitoring**: Sistema, rede
- ✅ **Log Aggregation**: Centralização de logs
- ✅ **Distributed Tracing**: Rastreamento distribuído

### **9.7. Backup e Disaster Recovery**

- ✅ **Backup Strategies**: Estratégias de backup
- ✅ **Disaster Recovery**: Recuperação de desastres
- ✅ **High Availability**: Alta disponibilidade
- ✅ **Business Continuity**: Continuidade de negócios

### **9.8. Security Operations**

- ✅ **Security Scanning**: Escaneamento de segurança
- ✅ **Vulnerability Management**: Gerenciamento de vulnerabilidades
- ✅ **Compliance Automation**: Automação de compliance
- ✅ **Incident Response**: Resposta a incidentes

### **9.9. Performance Operations**

- ✅ **Load Testing**: Testes de carga
- ✅ **Performance Monitoring**: Monitoramento de performance
- ✅ **Capacity Planning**: Planejamento de capacidade
- ✅ **Optimization**: Otimização contínua

### **9.10. Site Reliability Engineering**

- ✅ **SRE Principles**: Princípios de SRE
- ✅ **Error Budgets**: Orçamentos de erro
- ✅ **SLIs/SLOs/SLAs**: Indicadores de nível de serviço
- ✅ **Chaos Engineering**: Engenharia do caos

## 💻 **Exemplos Práticos**

### **Estrutura de Exemplos**

```
modulo-09-devops/
├── exemplos/
│   ├── docker/
│   │   ├── docker-compose.yml          # Orquestração local
│   │   ├── Dockerfile.mongodb          # Container MongoDB
│   │   └── Dockerfile.redis            # Container Redis
│   ├── kubernetes/
│   │   ├── mongodb-deployment.yaml     # Deploy MongoDB
│   │   ├── redis-deployment.yaml       # Deploy Redis
│   │   └── helm-charts/                # Charts Helm
│   ├── terraform/
│   │   ├── aws-infrastructure.tf       # Infraestrutura AWS
│   │   ├── azure-infrastructure.tf     # Infraestrutura Azure
│   │   └── gcp-infrastructure.tf       # Infraestrutura GCP
│   ├── ansible/
│   │   ├── mongodb-playbook.yml        # Playbook MongoDB
│   │   ├── redis-playbook.yml          # Playbook Redis
│   │   └── cassandra-playbook.yml      # Playbook Cassandra
│   └── ci-cd/
│       ├── jenkins-pipeline.groovy     # Pipeline Jenkins
│       ├── gitlab-ci.yml               # Pipeline GitLab
│       └── github-actions.yml          # Actions GitHub
├── projetos/
│   ├── infraestrutura-completa/        # Infraestrutura completa
│   ├── pipeline-ci-cd/                 # Pipeline CI/CD
│   └── monitoring-stack/               # Stack de monitoramento
└── exercicios/
    ├── containerizacao/                # Exercícios de containerização
    ├── orquestracao/                   # Exercícios de orquestração
    └── monitoramento/                  # Exercícios de monitoramento
```

### **Projetos Incluídos**

- **Infraestrutura Completa**: Setup completo com IaC
- **Pipeline CI/CD**: Pipeline automatizado de deploy
- **Monitoring Stack**: Stack completo de monitoramento

## 🎯 **Projeto do Módulo: Pipeline de Deploy para MongoDB**

Desenvolva um pipeline completo de deploy para uma aplicação MongoDB, incluindo:

### **Requisitos Funcionais**

1. **Infraestrutura Automatizada**:
   - Provisioning automático
   - Configuração automatizada
   - Scaling automático
   - Backup automático

2. **Pipeline CI/CD**:
   - Integração contínua
   - Testes automatizados
   - Deploy contínuo
   - Rollback automático

3. **Monitoramento**:
   - Métricas em tempo real
   - Alertas automáticos
   - Dashboards operacionais
   - Logs centralizados

4. **Operações**:
   - Backup e restore
   - Disaster recovery
   - Performance tuning
   - Security scanning

### **Requisitos Técnicos**

1. **Automação**:
   - Infrastructure as Code
   - Configuration Management
   - Container Orchestration
   - CI/CD Pipeline

2. **Monitoramento**:
   - Application Performance Monitoring
   - Infrastructure Monitoring
   - Log Aggregation
   - Distributed Tracing

3. **Segurança**:
   - Security Scanning
   - Compliance Automation
   - Access Control
   - Audit Logging

### **Entregáveis**

1. **Código Fonte**: Pipeline completo de deploy
2. **Documentação**: Arquitetura, procedimentos, runbooks
3. **Relatório**: Análise de performance e operações
4. **Apresentação**: Demonstração das funcionalidades

## 🛠️ **Ferramentas e Tecnologias**

### **Containerização**

- **Docker**: Containerização de aplicações
- **Kubernetes**: Orquestração de containers
- **Helm**: Gerenciamento de charts
- **Docker Compose**: Orquestração local

### **Infrastructure as Code**

- **Terraform**: Provisioning de infraestrutura
- **CloudFormation**: Infraestrutura AWS
- **Azure Resource Manager**: Infraestrutura Azure
- **Google Cloud Deployment Manager**: Infraestrutura GCP

### **Configuration Management**

- **Ansible**: Automação de configuração
- **Puppet**: Gerenciamento de configuração
- **Chef**: Automação de infraestrutura
- **SaltStack**: Automação de configuração

### **CI/CD**

- **Jenkins**: Automação de CI/CD
- **GitLab CI**: Pipeline integrado
- **GitHub Actions**: Actions automatizadas
- **Azure DevOps**: DevOps completo

### **Monitoramento**

- **Prometheus**: Coleta de métricas
- **Grafana**: Visualização e dashboards
- **ELK Stack**: Logs e análise
- **Jaeger**: Distributed tracing

## 📊 **Métricas de Aprendizagem**

### **Conceituais**

- ✅ Compreender princípios DevOps
- ✅ Dominar automação de infraestrutura
- ✅ Entender CI/CD para bancos de dados

### **Práticas**

- ✅ Implementar Infrastructure as Code
- ✅ Configurar pipelines CI/CD
- ✅ Automatizar operações
- ✅ Monitorar sistemas

### **Avançadas**

- ✅ Projetar arquiteturas DevOps
- ✅ Implementar SRE practices
- ✅ Otimizar operações
- ✅ Gerenciar sistemas em escala

## 🔧 **Implementação Prática**

### **Docker Compose**

```yaml
# docker-compose.yml
version: '3.8'
services:
  mongodb:
    image: mongo:latest
    container_name: mongodb
    ports:
      - '27017:27017'
    environment:
      MONGO_INITDB_ROOT_USERNAME: admin
      MONGO_INITDB_ROOT_PASSWORD: password
    volumes:
      - mongodb_data:/data/db
      - ./init-scripts:/docker-entrypoint-initdb.d
    networks:
      - nosql-network

  redis:
    image: redis:latest
    container_name: redis
    ports:
      - '6379:6379'
    volumes:
      - redis_data:/data
    networks:
      - nosql-network

  app:
    build: .
    container_name: nosql-app
    ports:
      - '3000:3000'
    environment:
      - MONGODB_URI=mongodb://admin:password@mongodb:27017
      - REDIS_URL=redis://redis:6379
    depends_on:
      - mongodb
      - redis
    networks:
      - nosql-network

volumes:
  mongodb_data:
  redis_data:

networks:
  nosql-network:
    driver: bridge
```

### **Kubernetes Deployment**

```yaml
# mongodb-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: mongodb
  labels:
    app: mongodb
spec:
  replicas: 3
  selector:
    matchLabels:
      app: mongodb
  template:
    metadata:
      labels:
        app: mongodb
    spec:
      containers:
        - name: mongodb
          image: mongo:latest
          ports:
            - containerPort: 27017
          env:
            - name: MONGO_INITDB_ROOT_USERNAME
              value: 'admin'
            - name: MONGO_INITDB_ROOT_PASSWORD
              valueFrom:
                secretKeyRef:
                  name: mongodb-secret
                  key: password
          volumeMounts:
            - name: mongodb-storage
              mountPath: /data/db
      volumes:
        - name: mongodb-storage
          persistentVolumeClaim:
            claimName: mongodb-pvc
---
apiVersion: v1
kind: Service
metadata:
  name: mongodb-service
spec:
  selector:
    app: mongodb
  ports:
    - port: 27017
      targetPort: 27017
  type: ClusterIP
```

### **Terraform Infrastructure**

```hcl
# main.tf
provider "aws" {
  region = "us-west-2"
}

resource "aws_instance" "mongodb" {
  ami           = "ami-0c02fb55956c7d4"
  instance_type = "t3.medium"

  tags = {
    Name = "mongodb-server"
  }
}

resource "aws_security_group" "mongodb" {
  name_prefix = "mongodb-"

  ingress {
    from_port   = 27017
    to_port     = 27017
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}
```

### **Ansible Playbook**

```yaml
# mongodb-playbook.yml
---
- name: Install and configure MongoDB
  hosts: mongodb_servers
  become: yes
  tasks:
    - name: Import MongoDB GPG key
      apt_key:
        url: https://www.mongodb.org/static/pgp/server-4.4.asc
        state: present

    - name: Add MongoDB repository
      apt_repository:
        repo: 'deb [ arch=amd64,arm64 ] https://repo.mongodb.org/apt/ubuntu focal/mongodb-org/4.4 multiverse'
        state: present

    - name: Install MongoDB
      apt:
        name: mongodb-org
        state: present
        update_cache: yes

    - name: Start MongoDB service
      systemd:
        name: mongod
        state: started
        enabled: yes

    - name: Configure MongoDB
      template:
        src: mongod.conf.j2
        dest: /etc/mongod.conf
      notify: restart mongod

  handlers:
    - name: restart mongod
      systemd:
        name: mongod
        state: restarted
```

### **Jenkins Pipeline**

```groovy
// Jenkinsfile
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'docker build -t nosql-app:${BUILD_NUMBER} .'
            }
        }

        stage('Test') {
            steps {
                sh 'docker run --rm nosql-app:${BUILD_NUMBER} npm test'
            }
        }

        stage('Deploy') {
            steps {
                sh 'kubectl set image deployment/nosql-app nosql-app=nosql-app:${BUILD_NUMBER}'
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        failure {
            emailext (
                subject: "Build Failed: ${env.JOB_NAME} - ${env.BUILD_NUMBER}",
                body: "Build failed. Check console output.",
                to: "admin@company.com"
            )
        }
    }
}
```

## 📈 **Monitoramento e Observabilidade**

### **Métricas Essenciais**

- **Application Metrics**: Response time, throughput, errors
- **Infrastructure Metrics**: CPU, memory, disk, network
- **Database Metrics**: Query performance, connections, locks
- **Business Metrics**: User activity, transactions, revenue

### **Alerting Strategy**

- **Critical Alerts**: System down, data loss, security breach
- **Warning Alerts**: High CPU, slow queries, disk space
- **Info Alerts**: Deployments, configuration changes
- **Escalation**: Automatic escalation based on severity

### **Dashboard Design**

- **Executive Dashboard**: High-level business metrics
- **Operations Dashboard**: System health and performance
- **Development Dashboard**: Application metrics and errors
- **Security Dashboard**: Security events and compliance

## 🚀 **Casos de Uso Práticos**

### **E-commerce**

- **Black Friday Preparation**: Scaling for traffic spikes
- **Multi-region Deployment**: Global availability
- **A/B Testing**: Feature flags and experimentation
- **Performance Optimization**: Continuous improvement

### **SaaS Platform**

- **Multi-tenant Architecture**: Isolated data and performance
- **Auto-scaling**: Dynamic resource allocation
- **Blue-green Deployment**: Zero-downtime deployments
- **Disaster Recovery**: Cross-region backup and failover

### **IoT Platform**

- **High-throughput Data**: Real-time data ingestion
- **Edge Computing**: Distributed processing
- **Data Pipeline**: ETL and analytics
- **Device Management**: Remote configuration and updates

### **Gaming Platform**

- **Global Distribution**: Low-latency worldwide access
- **Real-time Updates**: Live game updates
- **Player Analytics**: Behavior analysis and optimization
- **Anti-cheat Systems**: Security and fair play

## 🚀 **Próximos Passos**

Após completar este módulo, os alunos estarão preparados para:

- Implementar DevOps em sistemas NoSQL
- Automatizar operações de banco de dados
- Gerenciar sistemas em produção
- Prosseguir para o Módulo 10: Projeto Final Integrador

## 📚 **Recursos Adicionais**

### **Documentação Oficial**

- [Kubernetes Documentation](https://kubernetes.io/docs/)
- [Terraform Documentation](https://www.terraform.io/docs/)
- [Ansible Documentation](https://docs.ansible.com/)

### **Comunidade**

- [DevOps Community](https://devops.com/)
- [Stack Overflow - DevOps](https://stackoverflow.com/questions/tagged/devops)
- [Reddit - r/devops](https://www.reddit.com/r/devops/)

### **Livros Recomendados**

- "The DevOps Handbook" - Gene Kim
- "Site Reliability Engineering" - Google
- "Infrastructure as Code" - Kief Morris

---

**Desenvolvido com ❤️ para a comunidade de Banco de Dados brasileira**

_ETEC Bento Quirino - Curso Completo de Banco de Dados NoSQL_
