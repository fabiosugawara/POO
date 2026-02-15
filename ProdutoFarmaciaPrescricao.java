public class ProdutoFarmaciaPrescricao extends ProdutoAlimentar {
    private String nomeMedico;

    public ProdutoFarmaciaPrescricao(String codigo, String nome, String descricao, int quantidade, double valorUnitario,String localizacao, boolean isBiologico, String nomeMedico) {
        super(codigo, nome, descricao, quantidade, valorUnitario,localizacao,isBiologico);
        this.nomeMedico = nomeMedico;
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
        return taxa;
    }
    public String toString(){
        String retorno="";
        retorno+=super.toString() + "\tPrescrição do Médico: Dr." + nomeMedico+"\n";
        retorno += "\tTaxa: " + taxa() + "%\n";
        retorno += "Valor s/Iva: " + precoSemIva()+"$" + "\tValor c/Iva: " + precoComIva() + "$\n";
        return retorno;
    }
}
