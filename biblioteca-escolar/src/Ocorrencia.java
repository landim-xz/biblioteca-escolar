import java.time.LocalDate;

public class Ocorrencia {
    private Integer idOcorrencia;
    private Emprestimo emprestimo;
    private TipoOcorrencia tipo;
    private String descricao;
    private Double valorMulta;
    private StatusPagamento statusPagamento;
    private LocalDate dataRegistro;

    public Ocorrencia() {}

    public Ocorrencia(Integer idOcorrencia, Emprestimo emprestimo, TipoOcorrencia tipo, 
                      String descricao, Double valorMulta, StatusPagamento statusPagamento, LocalDate dataRegistro) {
        this.idOcorrencia = idOcorrencia;
        this.emprestimo = emprestimo;
        this.tipo = tipo;
        this.descricao = descricao;
        this.valorMulta = valorMulta;
        this.statusPagamento = statusPagamento;
        this.dataRegistro = dataRegistro;
    }

    public Integer getIdOcorrencia() { return idOcorrencia; }
    public void setIdOcorrencia(Integer idOcorrencia) { this.idOcorrencia = idOcorrencia; }
    public Emprestimo getEmprestimo() { return emprestimo; }
    public void setEmprestimo(Emprestimo emprestimo) { this.emprestimo = emprestimo; }
    public TipoOcorrencia getTipo() { return tipo; }
    public void setTipo(TipoOcorrencia tipo) { this.tipo = tipo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Double getValorMulta() { return valorMulta; }
    public void setValorMulta(Double valorMulta) { this.valorMulta = valorMulta; }
    public StatusPagamento getStatusPagamento() { return statusPagamento; }
    public void setStatusPagamento(StatusPagamento statusPagamento) { this.statusPagamento = statusPagamento; }
    public LocalDate getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDate dataRegistro) { this.dataRegistro = dataRegistro; }
}