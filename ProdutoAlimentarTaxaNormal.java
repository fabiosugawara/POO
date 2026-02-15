public class ProdutoAlimentarTaxaNormal extends ProdutoAlimentar{

    public ProdutoAlimentarTaxaNormal(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao, boolean isBiologico){
        super(codigo, nome, descricao, quantidade, valorUnitario,localizacao,isBiologico);
    }
    public double taxa(){
        double taxa = 0;
        if (getLocalizacao().equals("Portugal Continental")){
            taxa=23;
        }else if(getLocalizacao().equals("Madeira")){
            taxa=22;
        }else if(getLocalizacao().equals("Açores")){
            taxa=16;
        }
        if(getIsBiologico()){
            taxa-=taxa*0.10;
        }
        return taxa;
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

    public String toString(){
        String retorno="";
        retorno+=super.toString() + "\n";
        if(getIsBiologico()){retorno+="\tProduto Biológico!\n";}
        retorno += "\tTaxa: " + taxa() + "%\n";
        retorno += "Valor s/Iva: " + precoSemIva()+"$" + "\tValor c/Iva: " + precoComIva() + "$\n";
        return retorno;
    }
}
