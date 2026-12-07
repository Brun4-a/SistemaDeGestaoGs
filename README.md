# Sistema de Gestão de Serviços (GS SAT)

## Status do Projeto
🚧 Em desenvolvimento 🚧

## Tecnologias Aplicadas
* **Java** (Java SE / Swing para interface gráfica)
* **MySQL** (Banco de dados relacional)
* **JDBC** (Conectividade com banco de dados)
* **NetBeans IDE** (Ambiente de desenvolvimento)
* **Git e GitHub** (Versionamento de código)

## Time de Desenvolvedores
* Bruna (Desenvolvedora Principal)

## Objetivo do Software
O sistema tem como objetivo informatizar e centralizar o controle de ordens de serviço, permitindo o gerenciamento seguro de chamados técnicos, rastreamento de origens de atendimento, categorização de demandas e controle de materiais consumidos em cada operação.

## Funcionalidades do Sistema (Requisitos)
* **Autenticação de Usuários:** Tela de login validada diretamente no banco de dados com proteção contra SQL Injection e alternância de visualização de senha.
* **Listagem de Ordens de Serviço:** Painel principal que consulta e exibe em tempo real os serviços cadastrados, integrando dados de categorias e origens via banco relacional.
* **Cadastro de Novos Serviços:** Formulário modal para abertura de novas ordens com seleção dinâmica de categoria, origem e registro automático de baixa de materiais nas observações.
* **Persistência de Dados:** Integração completa com banco de dados MySQL através do padrão arquitetural DAO (Data Access Object) e arquivo externo de propriedades (`config.properties`).

---
*Repositório atualizado com sucesso durante a etapa de versionamento.*
