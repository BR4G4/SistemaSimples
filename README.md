![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
# 📦 Gerenciador de Inventário Simples

Sistema criado como um desafio criado com o Gemini. Sistema para gerenciamento de um estoque de loja via console, utilizando a arquitetura MVC(Model-View-Controller), foco do desadio é aperfeiçoar e aprender novas técnicas e comando em Java.

## 🚀 Tecnologias e Conceitos
- **Linguagem:** Java 25.
- **Arquitetura:** MVC.
- **Recursos:** Java Streams, Optional API, Generics.
- **Tratamento de Erros:** Try-Catch para entradas inválidas.
- **Inteligência Artificial:** [Gemini](https://gemini.google.com/app) e [Copilot](https://github.com/copilot).

## 🛠️ Funcionalidades
- **Listar:** Exibe todos os produtos cadastrados.
- **Buscar:** Localiza produtos pelo nome (Case Insensitive).
- **Cadastrar:** Adiciona novos produtos com validação de dados.
- **Deletar:** Remove produtos existentes da lista.
- **Modificar o preço/quantidade** Modifica o preço ou quantidade no produto existente.

## 📁 Estrutura do projeto
- `model`: Representação do objeto Produto.
- `repository`: Gerenciamento de persistência de dados (ArrayList).
- `controller`: Lógica de negócio e ponte entre View e Repository.
- `view`: Interface de interação com o usuário via console.

## 💻 Como rodar o programa.
- 1. Clone o repositório;
- 2. Abra sua IDE de escolha;
- 3. Execute a class `App.java`.

## 🧠 Aprendizados
Nesse programa aprendi novos tecnicas como o `Optional`, e resolvi duvidas que eu tinha como nas `Exception` e nas classe como `view` - como eu consigo rodar o programa sem ficar programando na class `App.java` -, meu foco é crescer como um programador e aprender novas técnicas de programação.

## 🗺️ Roadmap / Próximos Passos
Aqui estão as funcionalidades que pretendo implementar para evoluir o sistema:

- [X] **Abstração por Interfaces:** Implementar interfaces nos Repositories para facilitar a troca de fontes de dados.
- [ ] **Persistência em Banco de Dados:** Migrar do armazenamento em memória (ArrayList) para um banco de dados real (H2 ou MySQL).
- [X] **Soft Delete (Exclusão Lógica):** Em vez de apagar o produto, adicionar um status `ativo/inativo` para que o item possa ser recuperado.
- [ ] **Integração com Spring Boot:** Transformar este CLI em uma API REST completa.
- [ ] **Histórico de Logs:** Registrar todas as ações realizadas no sistema para auditoria.