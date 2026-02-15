abstract class ProdutoAlimentar extends Produto{
    private boolean isBiologico;

    public ProdutoAlimentar(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao, boolean isBiologico) {
        super(codigo, nome, descricao, quantidade, valorUnitario,localizacao);
        this.isBiologico = isBiologico;
    }
    public boolean getIsBiologico() {
        return isBiologico;
    }
    abstract double taxa();
    public String printCliente(){return null;}
    abstract public String printFatura();
    abstract public void addProduto(Produto produto);
    abstract public String getNumeroContribuinte();
    abstract public String getNumeroFatura();
    abstract public int getQuantidadeProdutos();
    abstract public double totalPrecoSemIva();
    abstract public double totalPrecoComIva();
    abstract public double totalTaxa();
}
