# TresTelasJava

**Aluno:** Riquelmy Borges Galvão
**Turma:** G101662

## Objetivo
Aplicação Android em Java composta por três telas (`MainActivity`, `SecondActivity` e `ThirdActivity`), comparando duas abordagens de retorno de dados para a tela inicial:

* **SecondActivity (sem launcher):** recebe o nome enviado pela `MainActivity`, exibe uma saudação e devolve a cidade abrindo a `MainActivity` novamente com `startActivity` (sem usar `setResult` nem `finish()`).
* **ThirdActivity (com launcher):** recebe o nome enviado pela `MainActivity`, exibe uma saudação e devolve a cor favorita através de `ActivityResultLauncher` (`setResult(RESULT_OK, ...)` e `finish()`), tratando também o cancelamento (`RESULT_CANCELED`) com a mensagem `"Nenhuma cor escolhida"`.
-
