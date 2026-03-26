# 🚀 QA Automation

Projeto de automação de testes E2E (UI) e API, utilizando boas práticas modernas de QA com foco em organização, escalabilidade e integração com CI/CD.

---

## 🧰 Tecnologias utilizadas

* Java 17+
* Selenium WebDriver 4
* Cucumber (BDD)
* Rest Assured
* JUnit 5
* Maven
* Jenkins (CI/CD)

---

## 🏗️ Arquitetura do projeto

Estrutura organizada seguindo boas práticas de automação:

```
src
├── main
│   └── java
│       └── core           # Configurações (DriverFactory, ConfigReader)
│
├── test
│   ├── java
│   │   ├── runners        # Runner do Cucumber
│   │   ├── steps          # Step Definitions (BDD)
│   │   ├── pages          # Page Objects (POM)
│   │   ├── hooks          # Hooks (Before/After)
│   │   └── api            # Testes de API (Rest Assured)
│   │
│   └── resources
│       ├── features       # Arquivos .feature (BDD)
│       └── config.properties
```

---

## 🌐 Plataformas utilizadas nos testes

Este projeto utiliza ambientes públicos para simulação de cenários reais:

### 🖥️ UI - SauceDemo

* Site: https://www.saucedemo.com
* Plataforma de e-commerce fake
* Usada para testes de login e fluxo de usuário
* Muito comum em automação com Selenium

### 🔗 API - Reqres

* Site: https://reqres.in
* API pública para testes
* Simula endpoints REST (GET, POST, PUT, DELETE)
* Ideal para aprendizado e testes com Rest Assured

---

## ⚙️ Configuração padrão

Arquivo `config.properties`:

```properties
baseUrl=https://www.saucedemo.com
apiHost=https://reqres.in
apiBasePath=/api
browser=chrome
headless=false
implicitWaitSeconds=5
explicitWaitSeconds=15
debugMode=true
stepDelayMs=1000
```

### 🔎 Comportamento padrão

* Navegador: **Google Chrome**
* Execução: **modo visual (headless=false)**

---

## 🚀 Como executar os testes

### ▶️ Testes UI (Cucumber)

```bash
mvn test -Dtest=RunCucumberTest
```

---

## 🔧 Sobrescrevendo parâmetros via linha de comando

```bash
mvn test -Dtest=RunCucumberTest -Dbrowser=chrome -Dheadless=true
```

---

## 🧪 Testes de API (Rest Assured)

### ▶️ Executar testes de API

```bash
mvn test -Dtest=UserApiTest
```

---

## 🔐 API Key — como funciona neste projeto

### ⚠️ Importante

A API do Reqres **não exige autenticação real**.

👉 Porém, neste projeto foi incluído o uso de `apiKey` para simular cenários reais de autenticação.

---

## 🔑 Como obter uma API Key (simulação)

Como o Reqres é uma API pública:

* Você NÃO precisa criar conta
* NÃO precisa gerar token real
* Qualquer valor pode ser usado como API Key

### ✅ Exemplo:

```bash
mvn test -Dtest=UserApiTest -DapiKey=123456
```

Ou:

```bash
mvn test -Dtest=UserApiTest -DapiKey=meu-token-teste
```

---

## 🧠 Por que usamos API Key mesmo assim?

Isso foi feito para simular um cenário real de mercado, onde APIs geralmente exigem:

* Autenticação via header (`x-api-key`)
* Tokens JWT
* OAuth2

Assim, o projeto fica mais próximo de ambientes reais de produção.

---

## 🔑 Prioridade da API Key

O projeto segue esta ordem:

1. `-DapiKey` (linha de comando)
2. Variável de ambiente `API_KEY`
3. `config.properties`

---

## 🧠 Boas práticas aplicadas

* ✔ Page Object Model (POM)
* ✔ BDD com Cucumber (Gherkin)
* ✔ Separação de responsabilidades (UI / API / Core)
* ✔ Configuração externa via properties
* ✔ Execução parametrizada via CLI
* ✔ Simulação de autenticação real em API
* ✔ Compatível com CI/CD
* ✔ Execução headless

---

## 🔄 Estratégia de execução

| Ambiente      | Configuração          |
| ------------- | --------------------- |
| Local (debug) | headless=false        |
| CI/CD         | headless=true         |
| API           | execução independente |

---

## 📸 Debug

```bash
mvn test -Dtest=RunCucumberTest -Dheadless=false
```

Recomendações:

* Rodar com navegador visível para debug
* Validar seletores
* Ajustar waits

---

## 🏁 CI/CD

Preparado para:

* Jenkins
* GitHub Actions (adaptável)
* Execução headless

---

## 📌 Próximas evoluções

* [ ] Screenshots automáticos
* [ ] Relatórios (Allure / ExtentReports)
* [ ] Execução paralela
* [ ] Docker
* [ ] Testes de performance

---

## 👨‍💻 Autor

**Danilo Henrique Barbosa Pires**

* GitHub: https://github.com/danilohbp
* LinkedIn: https://www.linkedin.com/in/danilohbp

---

## ⭐ Objetivo do projeto

Demonstrar:

* Automação UI + API
* Boas práticas de QA moderno
* Estrutura profissional
* Preparação para CI/CD
* Simulação de cenários reais

---