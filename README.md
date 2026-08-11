Sobre o Projeto
Este repositório contém um projeto prático desenvolvido com o propósito de exercitar e demonstrar a criação de testes unitários em Java. Utilizando o framework JUnit 5 (Jupiter) e o gerenciador de dependências Maven, o sistema implementa e testa regras de negócio focadas na verificação de maioridade de usuários, filtragem de listas e tratamento de exceções.

Este código serve como base de estudo para a compreensão de asserções avançadas, ciclo de vida dos testes, estruturação de classes e configuração de dependências em projetos Java.
Tecnologias Utilizadas
Java

JUnit 5 (Jupiter)

Apache Maven

Estrutura do Código
O projeto segue uma arquitetura simples dividida por responsabilidades:

Model.Pessoa: Classe de domínio que encapsula as propriedades da entidade, como a idade.

Service.PessoaService: Classe de serviço responsável pela lógica de negócio. Contém a validação de maioridade individual, regras contra valores nulos (IllegalArgumentException) e filtragem de listas de pessoas utilizando Java Streams.

PessoaServiceTest: Suíte de testes automatizados que garante o funcionamento esperado do serviço. Utiliza anotações do JUnit como @Test, @BeforeEach (para inicialização de contexto) e @DisplayName (para legibilidade), além de asserções para booleanos, listas e lançamento de exceções (assertThrows).