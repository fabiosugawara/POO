public class ProdutoFarmaciaNormal extends Produto{
    private String categoria;

    public ProdutoFarmaciaNormal(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao,String categoria) {
        super(codigo, nome, descricao, quantidade, valorUnitario,localizacao);
        this.categoria = categoria;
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
            taxa=23;
        }else if(getLocalizacao().equals("Madeira")){
            taxa=23;
        }else if(getLocalizacao().equals("Açores")){
            taxa=23;
        }
        if(categoria.equals("Animais")){
            taxa-=1;
        }

        return taxa;
    }
    public String toString(){
        String retorno="";
        retorno+=super.toString() + "Categoria Farmaceutica: " + categoria+"\n";
        retorno += "\tTaxa: " + taxa() + "%\n";
        retorno += "Valor s/Iva: " + precoSemIva()+"$" + "\tValor c/Iva: " + precoComIva() + "$\n";
        return retorno;
    }
}
