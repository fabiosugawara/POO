abstract class Produto implements Objeto{
    private String codigo;
    private String nome;
    private String descricao;
    private int quantidade;
    private double valorUnitario;
    protected String localizacao;


    public Produto(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.localizacao = localizacao;

    }
    abstract double taxa();
    abstract public String printFatura();
    abstract public void addProduto(Produto produto);
    abstract public String getNumeroContribuinte();
    abstract public String getNumeroFatura();
    public String printCliente(){return null;}
    abstract public int getQuantidadeProdutos();
    abstract public double totalPrecoSemIva();
    abstract public double totalPrecoComIva();
    abstract public double totalTaxa();

    public double getTaxa() {
        return taxa();
    }
    public String getCodigo() {
        return codigo;
    }
    public String getLocalizacao() {
        return localizacao;
    }

    public double precoSemIva(){
        return quantidade*valorUnitario;
    }
    public double precoComIva(){
        return quantidade*valorUnitario*(1+(taxa()/100));
    }

    public String toString() {
        String retorno = "";
        retorno += "Produto #" + codigo + "\n";
        retorno += "\t" + nome + " - "+descricao+"\n";
        retorno += "\tQuantidade: " + quantidade + " | Preço: "+valorUnitario+"\n";
        return retorno;
    }
}
