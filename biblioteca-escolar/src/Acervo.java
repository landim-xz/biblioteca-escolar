public class Acervo {
    private Integer idItem;
    private TipoItem tipoItem;
    private String titulo;
    private String autorEditora;
    private String genero;
    private Integer anoPublicacao;
    private Integer quantidadePaginas;
    private Integer quantidadeTotal;
    private Integer quantidadeDisponivel;
    private String codigoIdentificador;

    public Acervo() {}

    public Acervo(Integer idItem, TipoItem tipoItem, String titulo, String autorEditora, String genero, 
                  Integer anoPublicacao, Integer quantidadePaginas, Integer quantidadeTotal, 
                  Integer quantidadeDisponivel, String codigoIdentificador) {
        this.idItem = idItem;
        this.tipoItem = tipoItem;
        this.titulo = titulo;
        this.autorEditora = autorEditora;
        this.genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.quantidadePaginas = quantidadePaginas;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.codigoIdentificador = codigoIdentificador;
    }

    public Integer getIdItem() { return idItem; }
    public void setIdItem(Integer idItem) { this.idItem = idItem; }

    public TipoItem getTipoItem() { return tipoItem; }
    public void setTipoItem(TipoItem tipoItem) { this.tipoItem = tipoItem; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutorEditora() { return autorEditora; }
    public void setAutorEditora(String autorEditora) { this.autorEditora = autorEditora; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(Integer anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public Integer getQuantidadePaginas() { return quantidadePaginas; }
    public void setQuantidadePaginas(Integer quantidadePaginas) { this.quantidadePaginas = quantidadePaginas; }

    public Integer getQuantidadeTotal() { return quantidadeTotal; }
    public void setQuantidadeTotal(Integer quantidadeTotal) { this.quantidadeTotal = quantidadeTotal; }

    public Integer getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) { this.quantidadeDisponivel = quantidadeDisponivel; }

    public String getCodigoIdentificador() { return codigoIdentificador; }
    public void setCodigoIdentificador(String codigoIdentificador) { this.codigoIdentificador = codigoIdentificador; }
}