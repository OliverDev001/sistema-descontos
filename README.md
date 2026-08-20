# Sistema de Descontos — Design Patterns com Java e Spring

API REST de pedidos que aplica três padrões de projeto (GoF) de forma integrada: **Singleton**, **Strategy** e **Facade**.

> Projeto desenvolvido como evolução do Lab "Explorando Padrões de Projetos na Prática com Java" — Trilha Santander 2026 (Java Backend / DIO).

✅ **Testes unitários:** `mvn test` → `BUILD SUCCESS`

---

## Padrões de Projeto aplicados

| Padrão | Onde está | Para quê serve aqui |
|---|---|---|
| **Strategy** | `strategy/` | Permite trocar a regra de desconto (Natal, Black Friday, sem desconto) sem usar `if/else`, apenas trocando o parâmetro da requisição |
| **Facade** | `facade/PedidoFacade.java` | Esconde do Controller a complexidade de orquestrar Estoque, Desconto, Imposto e Pagamento em uma única chamada |
| **Singleton** | `singleton/ConfiguracaoSistema.java` | Garante uma única instância de configuração global (taxa de imposto), implementado "na unha" para reforçar o conceito clássico do GoF |

---

## Estrutura de pastas

```
sistema-descontos/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   ├── java/com/matheus/descontos/
    │   │   ├── DescontosApplication.java      → classe principal (main)
    │   │   ├── strategy/
    │   │   │   ├── DescontoStrategy.java      → interface do Strategy
    │   │   │   ├── DescontoNatal.java         → 10% de desconto
    │   │   │   ├── DescontoBlackFriday.java   → 30% de desconto
    │   │   │   └── SemDesconto.java           → sem desconto (padrão)
    │   │   ├── facade/
    │   │   │   └── PedidoFacade.java          → orquestra o fluxo do pedido
    │   │   ├── singleton/
    │   │   │   └── ConfiguracaoSistema.java   → configuração global (imposto)
    │   │   ├── controller/
    │   │   │   └── PedidoController.java      → endpoint REST
    │   │   ├── service/
    │   │   │   ├── EstoqueService.java        → simula reserva de estoque
    │   │   │   └── PagamentoService.java      → simula cobrança
    │   │   └── model/
    │   │       └── Pedido.java                → objeto recebido pela API
    │   └── resources/
    │       └── application.properties         → configurações do Spring
    └── test/
        └── java/com/matheus/descontos/
            ├── strategy/
            │   ├── DescontoNatalTest.java
            │   ├── DescontoBlackFridayTest.java
            │   └── SemDescontoTest.java
            └── singleton/
                └── ConfiguracaoSistemaTest.java
```

---

## Pré-requisitos

- **JDK 17+** instalado (`java -version` para conferir — testado com JDK 21)
- **Maven** instalado (`mvn -version` para conferir)
- **VS Code** instalado
- Um cliente de API para testar (Postman, Insomnia, extensão REST Client do VS Code, ou `curl`/`Invoke-RestMethod`)

> ⚠️ **Importante:** clone/mantenha o projeto **fora de pastas sincronizadas por OneDrive, Google Drive ou similares**. A sincronização em tempo real pode travar arquivos da pasta `target/` durante o build e causar erros como `ClassNotFoundException` mesmo com o código correto.

---

## Passo a passo: configurando o VS Code do zero para Spring Boot

### 1. Instalar o JDK

Baixe e instale o **Eclipse Temurin JDK 17 ou 21** (recomendado, gratuito): https://adoptium.net/

Depois de instalar, confirme no terminal:
```bash
java -version
```
Deve aparecer a versão instalada. Se aparecer uma versão diferente ou erro de "comando não encontrado", o JDK não está no `PATH` — reinstale marcando a opção "Set JAVA_HOME" durante a instalação (Windows) ou configure manualmente a variável de ambiente.

### 2. Instalar o Maven

Baixe em https://maven.apache.org/download.cgi, extraia e adicione a pasta `bin` ao `PATH`. Confirme com:
```bash
mvn -version
```

### 3. Instalar as extensões do VS Code

Abra o VS Code, vá em **Extensions** (ícone de quadrados, `Ctrl+Shift+X`) e instale, **nesta ordem**:

1. **Extension Pack for Java** (da Microsoft) — inclui suporte a Java, Debugger, Test Runner e Maven, tudo junto
2. **Spring Boot Extension Pack** (da VMware/Pivotal) — inclui Spring Boot Tools, Spring Initializr, Spring Boot Dashboard

Depois de instalar, **reinicie o VS Code** (importante — evita a maioria dos erros de "extensão não carregou corretamente").

### 4. Abrir o projeto

```bash
cd sistema-descontos
code .
```

Na primeira vez que abrir, o VS Code vai mostrar uma notificação tipo *"Import Maven project?"* ou vai começar a indexar sozinho (aparece uma barra de progresso "Java: Loading projects..." no canto inferior direito). **Espere terminar** antes de mexer em qualquer arquivo — mexer durante essa indexação é a causa mais comum de erro falso de "não encontra o pacote".

### 5. Rodar a aplicação

Três formas, use a que preferir:

**A) Pelo botão Run (mais simples):**
Abra `DescontosApplication.java` → vai aparecer um botão `▶ Run` flutuando em cima do método `main` → clique nele.

**B) Pela Spring Boot Dashboard:**
Na barra lateral esquerda, ícone da folha do Spring → aparece `sistema-descontos` na lista → clique no ▶ ao lado.

**C) Pelo terminal integrado (`Ctrl+``):**
```bash
mvn clean compile spring-boot:run
```

Se subir corretamente, você verá no terminal algo como:
```
Started DescontosApplication in X.XXX seconds
```

### 6. Testar a API

Com a aplicação rodando, faça um `POST` para `http://localhost:8080/pedidos?desconto=blackfriday`:

```json
{
  "cliente": "Matheus",
  "valorTotal": 200.00
}
```

**Via `curl` (Linux/Mac):**
```bash
curl -X POST "http://localhost:8080/pedidos?desconto=blackfriday" \
  -H "Content-Type: application/json" \
  -d '{"cliente": "Matheus", "valorTotal": 200.00}'
```

**Via PowerShell (Windows):**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/pedidos?desconto=blackfriday" -Method Post -ContentType "application/json" -Body '{"cliente": "Matheus", "valorTotal": 200.00}'
```

Resposta esperada: `147` (200 com 30% de desconto = 140, + 5% de imposto do Singleton = 147).

Outras estratégias disponíveis: `?desconto=natal` (10% off), ou sem parâmetro (sem desconto).

### 7. Rodar os testes

Pela interface: clique no ícone de frasco (Testing) na barra lateral → `Run All Tests`.

Pelo terminal:
```bash
mvn test
```

---

## Erros comuns e como resolver

| Erro | Causa provável | Como corrigir |
|---|---|---|
| `The import org.springframework cannot be resolved` | Projeto Maven ainda não foi baixado/indexado | `Ctrl+Shift+P` → `Java: Clean Java Language Server Workspace` → Restart |
| `Java: Loading projects...` travado para sempre | Falta de conexão para baixar dependências do Maven, ou JDK errado configurado | Confira sua internet; depois `Ctrl+Shift+P` → `Java: Configure Java Runtime` e confirme se está apontando pro JDK correto |
| `Could not find or load main class` / `ClassNotFoundException` mesmo após `mvn clean compile` | Projeto dentro de pasta sincronizada por OneDrive/Google Drive travando o `target/` | Mova o projeto para uma pasta fora da sincronização (ex: `C:\Projetos\`) e tente novamente |
| `Port 8080 was already in use` | Já existe outro processo (ou outra instância da própria aplicação) usando a porta | Pare a aplicação anterior, ou mude a porta em `application.properties`: `server.port=8081` |
| Botão `▶ Run` não aparece em cima do `main` | Extension Pack for Java não terminou de indexar, ou não foi instalado corretamente | Reinicie o VS Code; confirme as extensões do passo 3 estão instaladas e habilitadas |
| `Cannot find symbol` em classes que claramente existem / "Incorrect Package" | Pasta física de um pacote não bate com o `package` declarado no arquivo (comum após renomear pastas manualmente) | Use o rename do próprio VS Code (clique direito → Rename → "update references"), ou `Ctrl+Shift+H` para Find & Replace em massa, restringindo por `*.java` |
| Erro 400 `Bad Request` ao chamar a API | Corpo do JSON inválido ou faltando `Content-Type: application/json` no header | Confirme o header e que o JSON está bem formado (aspas duplas, vírgulas corretas) |
| Erro 400 com mensagem sobre `valorTotal` ou `cliente` | Validação do Bean Validation (`@NotBlank`/`@Positive`) barrou o corpo enviado | Envie `cliente` preenchido e `valorTotal` maior que zero |

---

## Autor

Oliver — projeto desenvolvido como parte da trilha Santander 2026 (Java Backend), DIO.
