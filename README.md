# 📅 Agendar Horários - API de Agendamento

Uma API RESTful robusta desenvolvida em **Spring Boot** para gerenciar agendamentos de serviços de forma simples e eficiente.

## 🎯 Sobre o Projeto

O **Agendar Horários** é uma aplicação backend que permite criar, consultar, atualizar e deletar agendamentos de serviços. Ideal para empresas de prestação de serviços como salões, clínicas, consultórios e similares.

### Características Principais

✅ Criar novos agendamentos  
✅ Validar conflitos de horário (mesmo serviço não pode ter dois agendamentos no mesmo horário)  
✅ Buscar agendamentos por data e cliente  
✅ Atualizar agendamentos existentes  
✅ Deletar agendamentos  
✅ Banco de dados em memória (H2) para testes  
✅ Console H2 para visualizar dados  

## 🛠️ Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **Spring Boot 4.1.0** - Framework web
- **Spring Data JPA** - Persistência de dados
- **Hibernate 7.4.1** - ORM
- **H2 Database** - Banco de dados em memória
- **Lombok** - Redução de boilerplate
- **Maven** - Gerenciador de dependências
- **Tomcat 11.0.22** - Servidor de aplicação

## 📋 Pré-requisitos

- **Java 21** ou superior
- **Maven 3.6** ou superior
- **Git** (opcional, para clonar o repositório)

## 🚀 Instalação e Configuração

### 1. Clonar o repositório

```bash
git clone https://github.com/arielesilvaa/agendar-horarios.git
cd agendar-horarios
2. Compilar o projeto
bash
mvn clean install
3. Executar uma aplicação
bash
mvn spring-boot:run
Ou execute um diretor de classe:

bash
java -jar target/agendar-horarios-1.0.0.jar
A aplicação será iniciada emhttp://localhost:8080

📊 Estrutura do Projeto
Código
agendar-horarios/
├── src/
│   ├── main/
│   │   ├── java/com/ariback/agendar_horarios/
│   │   │   ├── controller/
│   │   │   │   └── AgendamentoController.java
│   │   │   ├── service/
│   │   │   │   └── AgendamentoService.java
│   │   │   ├── infrastructure/
│   │   │   │   ├── entity/
│   │   │   │   │   └── Agendamento.java
│   │   │   │   └── repository/
│   │   │   │       └── AgendamentoRepository.java
│   │   │   └── AgendarHorariosApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application.yml
│   └── test/
├── pom.xml
└── README.md
📡 Pontos de extremidade da API
1. Criar Agendamento
PUBLICAR /agendamentos

bash
curl -X POST http://localhost:8080/agendamentos \
  -H "Content-Type: application/json" \
  -d '{
    "cliente": "João Silva",
    "servico": "Corte de Cabelo",
    "telefoneCliente": "11999999999",
    "profissional": "Carlos",
    "dataHoraAgendamento": "2026-06-20T14:30:00"
  }'
Corpo da solicitação:

JSON
{
  "cliente": "João Silva",
  "servico": "Corte de Cabelo",
  "telefoneCliente": "11999999999",
  "profissional": "Carlos",
  "dataHoraAgendamento": "2026-06-20T14:30:00"
}
Resposta (200 OK):

JSON
{
  "id": 1,
  "cliente": "João Silva",
  "servico": "Corte de Cabelo",
  "telefoneCliente": "11999999999",
  "profissional": "Carlos",
  "dataHoraAgendamento": "2026-06-20T14:30:00",
  "dataInsercao": "2026-06-17T10:15:30"
}
2. Buscar Agendamentos por Dados e Cliente
PEGAR /agendamentos/{data}/{cliente}

bash
curl -X GET http://localhost:8080/agendamentos/2026-06-20/João%20Silva
Resposta (200 OK):

JSON
[
  {
    "id": 1,
    "cliente": "João Silva",
    "servico": "Corte de Cabelo",
    "telefoneCliente": "11999999999",
    "profissional": "Carlos",
    "dataHoraAgendamento": "2026-06-20T14:30:00",
    "dataInsercao": "2026-06-17T10:15:30"
  },
  {
    "id": 2,
    "cliente": "João Silva",
    "servico": "Barba",
    "telefoneCliente": "11999999999",
    "profissional": "Carlos",
    "dataHoraAgendamento": "2026-06-20T15:30:00",
    "dataInsercao": "2026-06-17T10:20:00"
  }
]
3. Atualizar Agendamento
COLOCAR /agendamentos

bash
curl -X PUT http://localhost:8080/agendamentos \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "cliente": "João Silva",
    "servico": "Corte Premium",
    "telefoneCliente": "11999999999",
    "profissional": "Carlos",
    "dataHoraAgendamento": "2026-06-20T14:30:00"
  }'
Resposta (200 OK):

JSON
{
  "id": 1,
  "cliente": "João Silva",
  "servico": "Corte Premium",
  "telefoneCliente": "11999999999",
  "profissional": "Carlos",
  "dataHoraAgendamento": "2026-06-20T14:30:00",
  "dataInsercao": "2026-06-17T10:15:30"
}
4. Deletar Agendamento
EXCLUIR /agendamentos

bash
curl -X DELETE http://localhost:8080/agendamentos \
  -H "Content-Type: application/json" \
  -d '{
    "cliente": "João Silva",
    "dataHoraAgendamento": "2026-06-20T14:30:00"
  }'
Resposta (204 Sem conteúdo)

🧪 Testando com o carteiro
Coleção Importar
Abra o carteiro
Clique em Importar → Texto Bruto
Cole o conteúdo abaixo:
JSON
{
  "info": {
    "name": "Agendar Horários API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Criar Agendamento",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"cliente\": \"João Silva\",\n  \"servico\": \"Corte de Cabelo\",\n  \"telefoneCliente\": \"11999999999\",\n  \"profissional\": \"Carlos\",\n  \"dataHoraAgendamento\": \"2026-06-20T14:30:00\"\n}"
        },
        "url": {
          "raw": "http://localhost:8080/agendamentos",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["agendamentos"]
        }
      }
    },
    {
      "name": "Buscar Agendamentos",
      "request": {
        "method": "GET",
        "url": {
          "raw": "http://localhost:8080/agendamentos/2026-06-20/João Silva",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["agendamentos", "2026-06-20", "João Silva"]
        }
      }
    },
    {
      "name": "Atualizar Agendamento",
      "request": {
        "method": "PUT",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"id\": 1,\n  \"cliente\": \"João Silva\",\n  \"servico\": \"Corte Premium\",\n  \"telefoneCliente\": \"11999999999\",\n  \"profissional\": \"Carlos\",\n  \"dataHoraAgendamento\": \"2026-06-20T14:30:00\"\n}"
        },
        "url": {
          "raw": "http://localhost:8080/agendamentos",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["agendamentos"]
        }
      }
    },
    {
      "name": "Deletar Agendamento",
      "request": {
        "method": "DELETE",
        "header": [
          {
            "key": "Content-Type",
            "value": "application/json"
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "{\n  \"cliente\": \"João Silva\",\n  \"dataHoraAgendamento\": \"2026-06-20T14:30:00\"\n}"
        },
        "url": {
          "raw": "http://localhost:8080/agendamentos",
          "protocol": "http",
          "host": ["localhost"],
          "port": "8080",
          "path": ["agendamentos"]
        }
      }
    }
  ]
}
🗄️ Console H2
Acesse o console do banco de dados em:

Código
http://localhost:8080/h2-console
Credenciais:

URL JDBC: jdbc:h2:mem:agendamentos-db
Usuário: SA
Senha: (deixe em branco)
🐛 Tratamento de grupos
A API retorna as seguintes abordagens:

Erro	Código	Mensagem
Horário já preenchido	500	"Horário já está preenchido."
Agendamento não encontrado	500	"Agendamento não encontrado."
Horário não preenchido	500	"Horário NÃO está preenchido."
📝 Modelo de Dados
Entidade Agendamento
Java
@Entity
@Table(name = "agendamento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Agendamento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "cliente")
    private String cliente;
    
    @Column(name = "servico")
    private String servico;
    
    @Column(name = "telefone_cliente")
    private String telefoneCliente;
    
    @Column(name = "profissional")
    private String profissional;
    
    @Column(name = "data_hora_agendamento")
    private LocalDateTime dataHoraAgendamento;
    
    @Column(name = "data_insercao")
    private LocalDateTime dataInsercao;
}
🔄 Fluxo de Validação
Código
┌─────────────────────────────┐
│   Criar Agendamento         │
└──────────────┬──────────────┘
               │
               ▼
┌─────────────────────────────┐
│  Verificar Conflito         │
│  (mesma hora + serviço)     │
└──────────────┬──────────────┘
               │
        ┌──────┴──────┐
        │             │
       SIM           NÃO
        │             │
        ▼             ▼
    ❌ Erro      ✅ Salvar
📚 Documentação acrescental
Propriedades de Aplicação
propriedades
spring.application.name=agendar-horarios
spring.datasource.url=jdbc:h2:mem:agendamentos-db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
🤝 Contribuindo
Faça um Fork do projeto
Crie um branch para seu feature ( git checkout -b feature/AmazingFeature)
Comprometa suas mudanças ( git commit -m 'Add some AmazingFeature')
Empurre para um ramo ( git push origin feature/AmazingFeature)
Abra um Pull Request
📄 Licença
Este projeto está sob licença MIT . Veja o arquivo LICENSE para mais detalhes.

✉️ Contato
Autora: Ariele Silva
E-mail: arielefront@gmail.com
GitHub: @arielesilvaa
<div align="center">
⭐ Se este projeto foi útil, considere dar uma estrela! ⭐
