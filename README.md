# Sistema de Biblioteca Escolar

Projeto acadêmico desenvolvido em dupla para as disciplinas de Programação Orientada a Objetos e Banco de Dados, no curso técnico em Desenvolvimento de Sistemas.

O sistema modela o funcionamento de uma biblioteca escolar, com controle de alunos, acervo (livros, revistas e jornais), empréstimos, devoluções, ocorrências e multas.

## Tecnologias

- **Java** — modelagem orientada a objetos
- **MySQL** — modelagem e manipulação do banco de dados

## Estrutura do projeto

```
biblioteca-escolar/
├── src/
│   ├── Main.java               # Demonstração do fluxo de empréstimo e ocorrência
│   ├── Aluno.java              # Entidade aluno
│   ├── Acervo.java             # Entidade item do acervo
│   ├── Emprestimo.java         # Entidade empréstimo
│   ├── Ocorrencia.java         # Entidade ocorrência/multa
│   ├── TipoItem.java           # Enum: livro, revista, jornal
│   ├── TipoOcorrencia.java     # Enum: atraso, dano, perda
│   ├── StatusEmprestimo.java   # Enum: ativo, devolvido, atrasado, extraviado
│   └── StatusPagamento.java    # Enum: pendente, pago, isento
└── database/
    └── biblioteca_escola.sql   # Criação das tabelas e operações CRUD
```

## Conceitos aplicados

- Classes, atributos, construtores, getters e setters
- Encapsulamento e associação entre objetos (`Emprestimo` relaciona `Aluno` e `Acervo`; `Ocorrencia` relaciona um `Emprestimo`)
- Enums para representar status e tipos com segurança
- `java.time.LocalDate` para datas de empréstimo, devolução e registro
- Modelagem relacional com chaves primárias e estrangeiras
- Operações CRUD completas em SQL
- Consultas com `JOIN`, `LIKE` e `ORDER BY`
- Controle de estoque do acervo e de multas por ocorrência

## Como executar a parte em Java

Com o JDK instalado, na raiz do projeto:

```bash
javac src/*.java
java -cp src Main
```

A saída demonstra um relatório de ocorrência de atraso, navegando entre os objetos relacionados.

## Como executar o banco de dados

Com o MySQL instalado, execute o script:

```bash
mysql -u root -p < database/biblioteca_escola.sql
```

O script cria o banco `biblioteca_escola`, as tabelas `Alunos`, `Acervo`, `Emprestimos` e `Ocorrencias`, insere dados de exemplo e demonstra consultas, atualizações e exclusões.

> Os dados pessoais usados nos exemplos são fictícios.

## Autores

- Gabriel Landim Silveira — [GitHub](https://github.com/landim-xz)
- Arthur de Oliveira
