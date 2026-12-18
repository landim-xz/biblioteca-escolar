// Projeto acadêmico de Programação Orientada a Objetos
// Autores: Gabriel Landim Silveira e Arthur de Oliveira

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        
        Aluno aluno = new Aluno(
            1, 
            "Aluno Exemplo", 
            "20260001", 
            "Desenvolvimento de Sistemas - 2º Período", 
            "aluno.exemplo@email.com", 
            LocalDate.now()
        );

        Acervo livro = new Acervo(
            101, 
            TipoItem.LIVRO, 
            "Lógica de Programação com JavaScript", 
            "Edécio Fernando", 
            "Tecnologia", 
            2022, 
            352, 
            5, 
            4, 
            "ISBN-1234"
        );

        Emprestimo emprestimo = new Emprestimo(
            1001, 
            aluno, 
            livro, 
            LocalDate.now().minusDays(10), 
            LocalDate.now().minusDays(3), 
            null, 
            StatusEmprestimo.ATRASADO
        );

        Ocorrencia multa = new Ocorrencia(
            5001,
            emprestimo,
            TipoOcorrencia.ATRASO,
            "Atraso de 3 dias na devolução do item.",
            15.50,
            StatusPagamento.PENDENTE,
            LocalDate.now()
        );

        System.out.println("=== RELATÓRIO DE OCORRÊNCIA ===");
        System.out.println("Aluno: " + multa.getEmprestimo().getAluno().getNome());
        System.out.println("Livro: " + multa.getEmprestimo().getItem().getTitulo());
        System.out.println("Status do Empréstimo: " + multa.getEmprestimo().getStatusEmprestimo());
        System.out.println("Tipo de Ocorrência: " + multa.getTipo());
        System.out.println("Descrição: " + multa.getDescricao());
        System.out.println("Valor da Multa: R$ " + multa.getValorMulta());
        System.out.println("Status do Pagamento: " + multa.getStatusPagamento());
    }
}