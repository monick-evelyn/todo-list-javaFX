# Minhas tarefas

Gerenciador de tarefas em JavaFX para o laboratório de programação orientada a eventos. Usa Java 21, Maven e o tema claro PrimerLight do projeto base.

## Compilar e executar localmente

Instale o JDK 21 e confira a versão com `java -version`. Abra um terminal na pasta do projeto, onde está o `pom.xml`. O Maven Wrapper baixa o Maven automaticamente, sem exigir uma instalação separada. Use uma conexão com a internet na primeira execução para baixar o Maven e as dependências.

| Objetivo | Linux e macOS | Windows (PowerShell) |
| --- | --- | --- |
| Compilar e gerar o JAR | `./mvnw clean package` | `.\mvnw.cmd clean package` |
| Abrir a aplicação JavaFX | `./mvnw javafx:run` | `.\mvnw.cmd javafx:run` |

O comando `javafx:run` também compila o projeto. Depois de empacotar, você pode abrir a aplicação diretamente com `java -jar target/lab-todo-1.0-SNAPSHOT.jar`. Execute a aplicação em uma sessão gráfica para abrir a janela do JavaFX.

## Atividade

Edite apenas [TarefasApp.java](src/main/java/edu/ui/TarefasApp.java). Os pontos marcados com `TODO` indicam onde implementar o exercício. A janela começa com a lista vazia e o botão de remoção desabilitado.

1. Adicione tarefas pelo botão **Adicionar** e pela tecla Enter no campo. As duas ações devem ter o mesmo comportamento. Após uma inclusão válida, limpe o campo e devolva o foco a ele.
2. Rejeite títulos vazios ou compostos apenas por espaços. Exiba uma mensagem de validação e oculte-a quando o usuário voltar a editar o campo.
3. Marque e desmarque tarefas pela caixa de seleção e atualize a aparência da linha.
4. Habilite **Remover selecionada** somente quando houver uma tarefa selecionada. Ao clicar no botão, remova a tarefa selecionada.
5. Atualize o resumo de tarefas pendentes e concluídas após cada inclusão, remoção ou mudança no estado de conclusão.

Teste cada comportamento na janela. As tarefas ficam em memória durante a execução.
