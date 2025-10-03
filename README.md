# Testador de Conexão Oracle com Spring Boot
Este é um projeto simples em Spring Boot projetado para um único propósito: testar se a aplicação consegue se conectar a um banco de dados Oracle usando as credenciais e a URL fornecidas.

## Pré-requisitos
Java (JDK) 17 ou superior.

Apache Maven 3.6 ou superior.

Acesso a um banco de dados Oracle.

## Como Configurar e Executar
Siga os passos abaixo para testar sua conexão.

1. Configure a Conexão
Abra o arquivo src/main/resources/application.properties.

Edite as seguintes propriedades com os dados do seu banco de dados:

```ini
spring.datasource.url: A URL JDBC do seu banco. Lembre-se de substituir <host>, <port> e o serviço/SID.
spring.datasource.username: O usuário para conectar.
spring.datasource.password: A senha do usuário.
```

2. Compile o Projeto
Navegue até a pasta raiz do projeto pelo seu terminal e execute o comando Maven para compilar e empacotar a aplicação em um arquivo .jar.
```sh
mvn clean package
```

Este comando irá baixar as dependências e criar um arquivo executável na pasta target/.

3. Execute o Teste
Após a compilação, execute o arquivo .jar gerado com o seguinte comando:
```sh
java -jar target/oracle-tester.jar
```
A aplicação irá iniciar, tentar se conectar ao banco, imprimir o resultado no console e então finalizar.

Exemplos de Saída
Saída em caso de SUCESSO
Se a conexão for estabelecida corretamente, você verá uma mensagem similar a esta no final do log:

```sh
=================================================
INICIANDO TESTE DE CONEXÃO COM O BANCO DE DADOS ORACLE...
=================================================

*************************************************
*** CONEXÃO COM O ORACLE BEM-SUCEDIDA!       ***
*************************************************


Saída em caso de FALHA
Se houver um problema (URL errada, senha incorreta, firewall, etc.), você verá uma mensagem de erro clara, seguida do detalhe técnico da exceção:

=================================================
INICIANDO TESTE DE CONEXÃO COM O BANCO DE DADOS ORACLE...
=================================================

!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
!!!  FALHA AO CONECTAR COM O ORACLE.                      !!!
!!!  Verifique as configurações no                        !!!
!!!  'application.properties' e o erro abaixo:          !!!
!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!


org.springframework.jdbc.CannotGetJdbcConnectionException: Failed to obtain JDBC Connection
    at org.springframework.jdbc.datasource.DataSourceUtils.getConnection(DataSourceUtils.java:83)
    ...
Caused by: java.sql.SQLRecoverableException: IO Error: The Network Adapter could not establish the connection
    ...
```
