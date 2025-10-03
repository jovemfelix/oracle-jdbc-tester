# =========================================================================
# ESTÁGIO 1: Build (Compilação)
#
# Este estágio usa uma imagem completa com Maven e JDK para compilar o projeto.
# Os artefatos gerados aqui serão copiados para o próximo estágio.
# =========================================================================
FROM docker.io/library/maven:3.9-eclipse-temurin-17 AS builder

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia o pom.xml primeiro para aproveitar o cache de dependências do Docker.
# Se o pom.xml não mudar, as dependências não serão baixadas novamente.
COPY pom.xml .

# Baixa todas as dependências do projeto
RUN mvn dependency:go-offline

# Copia o restante do código-fonte
COPY src ./src

# Compila o projeto e gera o arquivo .jar. Pula os testes para um build mais rápido.
RUN mvn package -DskipTests


# =========================================================================
# ESTÁGIO 2: Run (Execução)
#
# Este estágio usa uma imagem JRE (Java Runtime Environment) leve,
# que é otimizada para produção e muito menor que a imagem de build.
# =========================================================================
FROM docker.io/library/eclipse-temurin:17-jre-focal

# Define o diretório de trabalho
WORKDIR /app

# Copia APENAS o .jar compilado do estágio 'builder' para a imagem final
COPY --from=builder /app/target/oracle-tester.jar .

CMD exec java -jar oracle-tester.jar