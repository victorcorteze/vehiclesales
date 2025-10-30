# 🛒 Vehicle Sales

## Descrição do Projeto
API RESTful para gerenciamento de vendas de veículos, incluindo funcionalidades para criar reservas, emitir códigos de pagamento, gerenciar veículos e processar notificações de pagamento via webhooks. A aplicação é desenvolvida em Java com Spring Boot e utiliza um banco de dados H2 em memória para armazenamento temporário dos dados.
---

## 📚 Tecnologias Utilizadas
- Java 17
- Spring Boot
- H2
- AWS App Runner
- Maven

---

## 🚀 Como Executar o Projeto Localmente
### Pré-requisitos
- Java 17 instalado
- Maven instalado
- Git instalado
- IDE de sua preferência (IntelliJ, Eclipse, etc.)
- Postman ou qualquer outra ferramenta para testar APIs REST

### Passos para Executar
```sh
git clone https://github.com/victorcorteze/vehiclesales.git
cd vehiclesales
```
Abra o projeto em sua IDE favorita e execute a classe principal `VehicleSalesApplication.java`.

A aplicação estará disponível em `http://localhost:8080`.
---

## 📦 Endpoints Disponíveis
### Veículos
- `GET /vehicles` - Lista todos os veículos disponíveis.
- `GET /vehicles/{id}` - Obtém detalhes de um veículo específico.
- `POST /vehicles` - Adiciona um novo veículo.
- `PUT /vehicles/{id}` - Atualiza um veículo existente.

---
