# Aula JPA / Hibernate com banco em memória

Exemplo de mapeamento objeto-relacional com JPA e Hibernate, baseado na apostila *Nivelamento: mapeamento objeto-relacional com JPA / Hibernate*, do Prof. Dr. Nelio Alves ([educandoweb.com](https://educandoweb.com)).

A apostila usa MySQL com XAMPP. Este projeto usa o **H2 em memória**, então não é preciso instalar nem configurar um banco de dados.

## O que o programa faz

1. Insere três pessoas no banco
2. Lista as pessoas cadastradas
3. Busca uma pessoa pelo id
4. Remove essa pessoa e lista novamente

## Tecnologias

| Item | Versão |
|---|---|
| Java | 17 ou 21 |
| Hibernate (JPA, pacote `javax.persistence`) | 5.6.15.Final |
| H2 Database | 2.1.214 |
| Maven | já incluído no IntelliJ |

## Como executar no IntelliJ IDEA

1. Abra **File → Open** e selecione a pasta `aulajpamaven` (a que contém o `pom.xml`).
2. Se o IntelliJ perguntar, confirme em **Trust Project**.
3. Aguarde o Maven baixar as dependências. Na primeira vez é preciso ter internet.
4. Em **File → Project Structure → Project**, confira se o SDK é o 17 ou o 21.
5. Escolha a configuração **Programa** no topo da janela e clique em **Run**, ou abra `Programa.java` e clique na seta verde ao lado do `main`.

## Resultado esperado

O console também mostra os comandos SQL gerados e os logs do Hibernate. Sem eles, a saída é:

```text
=== Pessoas cadastradas ===
Pessoa [id=1, nome=Carlos da Silva, email=carlos@gmail.com]
Pessoa [id=2, nome=Joaquim Torres, email=joaquim@gmail.com]
Pessoa [id=3, nome=Ana Maria, email=ana@gmail.com]

=== Busca pelo id 2 ===
Pessoa [id=2, nome=Joaquim Torres, email=joaquim@gmail.com]

=== Após remover o id 2 ===
Pessoa [id=1, nome=Carlos da Silva, email=carlos@gmail.com]
Pessoa [id=3, nome=Ana Maria, email=ana@gmail.com]

Pronto!
```

## Estrutura

```text
aulajpamaven
├── .run/Programa.run.xml          configuração de execução do IntelliJ
├── pom.xml                        dependências do Maven
└── src/main
    ├── java
    │   ├── aplicacao/Programa.java    programa principal
    │   └── dominio/Pessoa.java        entidade mapeada com JPA
    └── resources/META-INF
        └── persistence.xml            configuração da JPA e do H2
```

## Os dados somem ao encerrar

O banco existe apenas na memória, enquanto o programa está em execução. Para manter os dados entre execuções, troque a URL no `persistence.xml` para gravar em arquivo:

```xml
<property name="javax.persistence.jdbc.url" value="jdbc:h2:file:./dados/aulajpa"/>
```

Nesse caso, cada execução insere as três pessoas de novo. Acrescente também `dados/` ao `.gitignore`.

## Diferenças em relação à apostila

| Apostila | Este projeto |
|---|---|
| MySQL com XAMPP | H2 em memória |
| Eclipse / STS | IntelliJ IDEA |
| Hibernate 5.4.12 | Hibernate 5.6.15, compatível com o H2 2.x |
| `hibernate-entitymanager` | removido, pois o `hibernate-core` já o inclui |
