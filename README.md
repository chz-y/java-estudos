# java-estudos

Exercícios do meu plano de estudos de Java, rumo a Spring Boot.

## Estrutura

| Pasta | Conteúdo |
| --- | --- |
| `src/fase01` | Fundamentos: tipos, laços, arrays, switch, métodos |
| `src/fase02` | Orientação a objetos |
| `src/fase03` | Exceções, coleções, streams e datas |
| `src/algoritmos` | Trilha de algoritmos e estruturas de dados |

## Como rodar

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out fase01.diagnostico.Main
```