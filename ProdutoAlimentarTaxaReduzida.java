public class ProdutoAlimentarTaxaReduzida extends ProdutoAlimentar{
    private int certificacoes;

    public ProdutoAlimentarTaxaReduzida(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao, boolean isBiologico, int certificacoes){
        super(codigo, nome, descricao, quantidade, valorUnitario,localizacao,isBiologico);
        this.certificacoes = certificacoes;
    }
    public String printCliente(){return null;}
    public String printFatura(){return null;}
    public void addProduto(Produto produto){}
    public String getNumeroContribuinte(){return null;}
    public String getNumeroFatura(){return null;}
    public int getQuantidadeProdutos(){return 0;}
    public double totalPrecoSemIva(){return 0;}
    public double totalPrecoComIva(){return 0;}
    public double totalTaxa(){return 0;}

    public double taxa(){
        double taxa = 0;
        if (getLocalizacao().equals("Portugal Continental")){
            taxa=6;
        }else if(getLocalizacao().equals("Madeira")){
            taxa=5;
        }else if(getLocalizacao().equals("Açores")){
            taxa=4;
        }
        if(certificacoes == 4){
            taxa-=1;
        }
        if(getIsBiologico()){
            taxa-=taxa*0.10;
        }

        return taxa;
        }

    public String toString(){
        String retorno="";
        retorno+=super.toString() + "\nNúmero de Certificações: " + certificacoes+"\n";
        if(getIsBiologico()){retorno+="\tProduto Biológico!\n";}
        retorno += "\tTaxa: " + getTaxa() + "%\n";
        retorno += "Valor s/Iva: " + precoSemIva()+"$" + "\tValor c/Iva: " + precoComIva() + "$\n";
        return retorno;
    }
}