Projeto: Gerenciador de Eventos Universitários

Descrição

Este pequeno projeto Java modela eventos universitários (palestras, minicursos e seminários). O código-fonte está em `src/universidade/eventos/` e contém classes de domínio e uma classe `Main` com exemplos de uso.

Estrutura principal (em src/):
- universidade/eventos/
  - Local.java
  - Sala.java
  - Auditorio.java
  - Laboratorio.java
  - PessoaResponsavel.java
  - Instrutor.java
  - Organizador.java
  - Participante.java
  - Evento.java
  - Palestra.java
  - Minicurso.java
  - Seminario.java
  - Main.java

Pré-requisitos

- Java JDK 11+ (javac e java no PATH). Para checar se o JDK está instalado, execute no PowerShell:

```powershell
javac -version
java -version
```

Se `javac` não for encontrado, instale o JDK (por exemplo Temurin/Adoptium, OpenJDK ou Oracle JDK) e adicione `bin` ao PATH.

Compilação e execução (PowerShell)

1. Na raiz do projeto (onde está a pasta `src`), compile tudo e coloque as classes em `out`:

```powershell
New-Item -ItemType Directory -Path out -Force;
javac -d out @(Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

2. Execute a aplicação:

```powershell
java -cp out universidade.eventos.Main
```

Script útil

Você pode usar o `build_and_run.ps1` (fornecido) para compilar e executar automaticamente.

Saída esperada (exemplo)

Ao executar `Main`, verá descrições dos eventos e resultados de inscrições, por exemplo:

Palestra: Introdução à IA - 2025-11-27 | Auditório Central (endereço: Av. Principal, 500, capacidade: 200) | cap=100 | inscritos=0 | Instrutor: Dra. Maria <maria@uni.edu>, área=IA

Minicurso: Hands-on Java - 2025-12-07 | Laboratório - Lab de Computação (endereço: Rua 2, 50, capacidade: 20), computadores=15 | cap=20 | inscritos=3 | duracao=8h

...

Problema identificado durante a tentativa de compilação automática

Ao tentar compilar neste ambiente, o comando `javac` não foi encontrado. Isso significa que o JDK não está instalado ou não está disponível no PATH nesta máquina. O código-fonte foi criado com sucesso; apenas a compilação local exige o JDK.

Próximos passos (sugestões)

- Instalar JDK e executar os comandos acima para compilar/rodar.
- Posso adicionar testes JUnit para `Evento` e `EventService` (se desejar), ou implementar persistência em JSON.
- Quer que eu gere um pequeno conjunto de testes JUnit agora?
