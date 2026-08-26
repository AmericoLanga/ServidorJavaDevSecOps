#--- build (compilacao) ---
FROM eclipse-temurin:17-jdk-alpine AS builder

#criando a pasta app dentro do container/ e copiando tudo que estiver na mesma pasta do container para dentro da pasta do container app
WORKDIR /app 
COPY . /app

#compila o meu codigo java
RUN javac *.java

#criar uma imagem limpa... runtimr seguro
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

#actualizando 
RUN apk update && apk upgrade --no-cache

#criar utilizador sem previlegio
RUN addgroup -S devsecops && adduser -S devsecops -G devsecops

#prepara logs epermissoes, dando o previlegio ao utilizador criado
RUN mkdir -p /var/log && \
    touch /var/log/meu-servidor.log && \
    chown -R devsecops:devsecops /var/log/meu-servidor.log

#copia os ficheiros compilados e a keystor TLS da etapa anterior
COPY --from=builder /app/*.class /app/
COPY --from=builder /app/servidor.jks /app/

#dar a posse das pastas ao novo utilizador 
RUN chown -R devsecops:devsecops /app
WORKDIR /app

#mudar para utilizador seguro
USER devsecops
#expor a porta do meu servidor java1
EXPOSE 8082

#execucao cintando TLS e manter o servidor ativo
CMD ["sh", "-c", "java -Djavax.net.ssl.keyStore=servidor.jks -Djavax.net.ssl.keyStorePassword=$KEYSTORE_PASSWORD ServidorPOO"]

