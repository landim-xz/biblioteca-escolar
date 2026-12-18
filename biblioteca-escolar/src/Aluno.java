import java.time.LocalDate;

public class Aluno {
    private Integer idAluno;
    private String nome;
    private String matricula;
    private String turma;
    private String email;
    private LocalDate dataCadastro;

    public Aluno() {}

    public Aluno(Integer idAluno, String nome, String matricula, String turma, String email, LocalDate dataCadastro) {
        this.idAluno = idAluno;
        this.nome = nome;
        this.matricula = matricula;
        this.turma = turma;
        this.email = email;
        this.dataCadastro = dataCadastro;
    }

    public Integer getIdAluno() { return idAluno; }
    public void setIdAluno(Integer idAluno) { this.idAluno = idAluno; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getTurma() { return turma; }
    public void setTurma(String turma) { this.turma = turma; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }
}