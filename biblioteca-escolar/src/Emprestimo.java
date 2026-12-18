import java.time.LocalDate;

public class Emprestimo {
    private Integer idEmprestimo;
    private Aluno aluno; 
    private Acervo item; 
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private StatusEmprestimo statusEmprestimo;

    public Emprestimo() {}

    public Emprestimo(Integer idEmprestimo, Aluno aluno, Acervo item, LocalDate dataEmprestimo, 
                      LocalDate dataDevolucaoPrevista, LocalDate dataDevolucaoReal, StatusEmprestimo statusEmprestimo) {
        this.idEmprestimo = idEmprestimo;
        this.aluno = aluno;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataDevolucaoReal = dataDevolucaoReal;
        this.statusEmprestimo = statusEmprestimo;
    }

    public Integer getIdEmprestimo() { return idEmprestimo; }
    public void setIdEmprestimo(Integer idEmprestimo) { this.idEmprestimo = idEmprestimo; }

    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }

    public Acervo getItem() { return item; }
    public void setItem(Acervo item) { this.item = item; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }

    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) { this.dataDevolucaoReal = dataDevolucaoReal; }

    public StatusEmprestimo getStatusEmprestimo() { return statusEmprestimo; }
    public void setStatusEmprestimo(StatusEmprestimo statusEmprestimo) { this.statusEmprestimo = statusEmprestimo; }
}