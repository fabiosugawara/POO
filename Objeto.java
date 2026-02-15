import java.io.Serializable;

interface  Objeto extends Serializable{
    abstract public String printCliente();
    abstract public String printFatura();
    abstract public void addProduto(Produto produto);
    abstract public String getNumeroContribuinte();
    abstract public String getNumeroFatura();
    abstract public int getQuantidadeProdutos();
    abstract public double totalPrecoSemIva();
    abstract public double totalPrecoComIva();
    abstract public double totalTaxa();
}
