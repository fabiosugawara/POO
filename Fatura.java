import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.*;
import java.io.IOException;
import java.util.ArrayList;

public class Fatura implements Objeto {
    private String numero;
    private Cliente cliente;
    private String data;
    private ArrayList<Produto> produtos;


    public Fatura(String numero, Cliente cliente, String data, ArrayList<Produto> produtos) {
        this.numero = numero;
        this.cliente = cliente;
        this.produtos = produtos;
        this.data = data;
    }


    public String printCliente(){return null;}
    public String getNumeroContribuinte(){return null;}

    public String getNumero() {
        return numero;
    }
    public void addProduto(Produto produto) {
        produtos.add(produto);
    }
    public Cliente getCliente() {
        return cliente;
    }

    public String getNumeroFatura() {
        return numero;
    }
    public double totalPrecoSemIva(){
        double total=0;
        for (Produto produto : produtos) {
            total+=produto.precoSemIva();
        }
        return total;
    }
    public double totalPrecoComIva(){
        double total=0;
        for (Produto produto : produtos) {
            total+=produto.precoComIva();
        }
        return total;
    }
    public double totalTaxa(){
        double total=0;
        for (Produto produto : produtos) {
            total+=produto.taxa();
        }
        return total;
    }
    public int getQuantidadeProdutos(){
        return produtos.size();
    }
    public String toString(){
        String retorno = "";
        retorno += "Fatura #"+numero+"\n";
        retorno +=data+"\n";
        retorno+="_______________________________________________\n";
        retorno +=cliente.toString()+"\n\n";
        retorno+="_______________________________________________\n";
        for (Produto produto : produtos){
            retorno += produto.toString()+"\n";
        }
        retorno+="_______________________________________________\n";
        retorno+="Total s/Iva: "+totalPrecoSemIva()+"$\tTotal: "+totalPrecoComIva()+"$\n";

        return retorno;
    }
    public String printFatura(){
        return toString();
    }
}
