public class Cliente implements Objeto  {
    private String nome;
    private String numeroContribuinte;
    private String localizacao;

    public Cliente(String nome, String numeroContribuinte, String localizacao) {
        this.nome = nome;
        this.numeroContribuinte = numeroContribuinte;
        this.localizacao = localizacao;
    }

    public String printFatura(){return null;}
    public void addProduto(Produto produto){}
    public String getNumeroFatura(){return null;}
    public int getQuantidadeProdutos(){return 0;}
    public double totalPrecoSemIva(){return 0;}
    public double totalPrecoComIva(){return 0;}
    public double totalTaxa(){return 0;}

    public String getNome() {
        return nome;
    }
    public String getNumeroContribuinte() {
        return numeroContribuinte;
    }
    public String getLocalizacao() {
        return localizacao;
    }
    public String toString() {
        String retorno = "";
        retorno+="Cliente #"+numeroContribuinte+"\n";
        retorno+="\t"+nome+"\n";
        retorno+="\t"+localizacao;
        return retorno;
    }
    public String printCliente(){
        return toString();
    }
}
