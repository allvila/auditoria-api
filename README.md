# 🛡️ API de Auditoria Corporativa (Security & Logging)

Um microsserviço backend focado em segurança de nível corporativo, projetado para interceptar, validar e registrar acessos utilizando o padrão OAuth2/OIDC com Keycloak e armazenamento persistente em Oracle DB.

## 🚀 Tecnologias Utilizadas

* **Java & Spring Boot:** Criação da API REST e injeção de dependências.
* **Keycloak (Docker):** Identity Provider (IdP) atuando como servidor de autorização autônomo para geração e validação de tokens JWT.
* **Oracle Database XE (Docker):** Banco de dados relacional para armazenamento imutável dos logs de auditoria.
* **MyBatis:** Mapeamento Objeto-Relacional (ORM) para controle direto de queries SQL otimizadas.
* **OAuth2 / JWT:** Padrão de segurança para proteção de rotas (Bearer Token).

## 🏗️ Arquitetura do Sistema

A aplicação simula uma infraestrutura de controle de acessos comum em ambientes críticos (como secretarias fiscais e judiciário):
1. O cliente solicita um `access_token` ao **Keycloak** via `client_credentials`.
2. A requisição chega à API REST com o token Bearer no cabeçalho.
3. O Spring Security valida a assinatura do JWT de forma isolada.
4. Em caso de sucesso (`200 OK`), o **MyBatis** registra instantaneamente a ação no banco **Oracle** garantindo rastreabilidade.

## ⚙️ Como Executar o Projeto

1. Suba a infraestrutura de contêineres (Keycloak e Oracle):
   ```bash
   docker-compose up -d
