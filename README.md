# Flappy Bird (Java)

Jogo Flappy Bird em Java — implementação simples usando Swing.

**Sobre**
- Projeto de exemplo com física básica, canos gerados aleatoriamente e sistema de pontuação.

**Pré-requisitos**
- JDK 17+
- (Opcional) IDE como IntelliJ IDEA, Eclipse ou VS Code com suporte Java

**Estrutura do projeto**
- `src/` — código-fonte (`App.java`, `FlappyBird.java`)
- `bin/` — classes compiladas (gerado ao compilar)
- `lib/` — dependências (se houver)

**Como compilar (linha de comando)**
1. Abra um terminal na raiz do projeto.
2. Compile as classes:

```bash
javac -d bin src\\*.java
```

3. Execute:

```bash
java -cp bin App
```

**Como executar na IDE**
- Importe o projeto como um projeto Java simples e execute a classe `App`.

**Controles**
- `SPACE`: inicia o jogo e faz o pássaro bater as asas (subir).
- Após `Game Over`: pressione qualquer tecla para reiniciar; então pressione `SPACE` para começar novamente.

**Notas de implementação**
- As imagens do jogo (`flappybird.png`, `flappybirdbg.png`, `toppipe.png`, `bottompipe.png`) são carregadas via `getResource` a partir do mesmo pacote do código.
- A geração de canos e a lógica de colisão estão em `FlappyBird.java`.

**Contribuições**
- Pull requests são bem-vindos. Sugestões: adicionar som, menu inicial, persistência de high-score, configurações de dificuldade.

**Licença**
- Projeto sem licença explícita. Se desejar, adicione uma licença (por exemplo MIT) antes de distribuir.
