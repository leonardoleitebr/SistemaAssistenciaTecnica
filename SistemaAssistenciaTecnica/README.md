# Sistema de Assistência Técnica

Projeto desenvolvido em Java utilizando Swing, Spring Boot e Spring Data JPA, com banco de dados MySQL.

## Integrantes

- Kauã Iago:
- Leonardo de Oliveira:

## Funcionalidades

- Cadastro de clientes.
- Cadastro, consulta, edição e exclusão de ordens de serviço.
- Cada ordem de serviço pertence a um cliente.
- Verificação dos campos obrigatórios.
- O valor do serviço não pode ser negativo.
- Os dados ficam salvos no banco de dados mesmo depois de fechar o sistema.

## Requisitos

- JDK 17 ou superior.
- Eclipse IDE com suporte a projetos Maven.
- MySQL instalado e configurado.
- Conexão com a internet para baixar as dependências do Maven.

## Como importar no Eclipse

1. Extraia o arquivo ZIP em uma pasta de sua preferência.
2. Abra o Eclipse e acesse File > Import.
3. Escolha Maven > Existing Maven Projects e clique em Next.
4. Em Root Directory, selecione a pasta SistemaAssistenciaTecnica.
5. Marque o arquivo pom.xml e clique em Finish.
6. Aguarde o Maven baixar as dependências.
7. Abra a classe SistemaAssistenciaTecnicaApplication.java.
8. Clique com o botão direito e escolha Run As > Java Application.

## Banco de dados

O projeto utiliza MySQL para armazenar os dados.

Antes de executar o sistema, é necessário ter o MySQL instalado e criar o banco de dados utilizado pelo projeto.

As configurações de conexão, como endereço, porta, nome do banco, usuário e senha, ficam no arquivo application.properties.

Confira essas informações antes de iniciar a aplicação.

## Demonstração

1. Cadastre um cliente.
2. Cadastre uma ordem de serviço vinculada a esse cliente.
3. Consulte a ordem na tabela.
4. Selecione uma ordem e altere alguma informação.
5. Exclua uma ordem de serviço.
6. Tente cadastrar uma ordem com valor negativo para testar a validação.
7. Feche e abra novamente o sistema para verificar se os dados continuam salvos.

## Organização do projeto

- view: contém as telas do sistema.
- controller: recebe as ações realizadas nas telas.
- service: realiza as validações e aplica as regras do sistema.
- repository: faz a comunicação com o banco de dados.
- model: contém as classes Cliente e OrdemServico.

O funcionamento segue esta ordem: View → Controller → Service → Repository → Banco de dados.

## Uso de inteligência artificial

Foi utilizado o ChatGPT como ferramenta de apoio durante o desenvolvimento do projeto.

A inteligência artificial ajudou a entender partes do código, identificar erros que estavam acontecendo com a conexão com o banco de dados e auxiliar na correção de alguns problemas encontrados durante o desenvolvimento.

Todo o código foi revisado e testado pelos integrantes durante o desenvolvimento do projeto.