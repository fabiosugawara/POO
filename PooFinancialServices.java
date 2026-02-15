import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
import static java.util.function.Predicate.isEqual;

public class PooFinancialServices {
    private ArrayList<Objeto> objetos;

    public PooFinancialServices() {
        this.objetos = new ArrayList<>();
    }

    public void insereCliente(Cliente c) {
        objetos.add(c);
        System.out.println("Cliente " + c.getNome() + " inserido com sucesso!");
    }

    public void listarClientes() {
        for (Objeto o : objetos) {
            if(o.printCliente() != null) {
                System.out.println(o.printCliente() + "\n");
            }
        }
    }

    public void insereFatura(Fatura f) {
        objetos.add(f);
    }

    public void listarFaturas() {
        for (Objeto o : objetos) {
            if(o.printFatura() != null) {
                System.out.println(o.printFatura() + "\n");
            }
        }
    }

    public void insereProdutoemFatura(Fatura fatura, Produto produto) {
        fatura.addProduto(produto);
    }

    public Cliente encontraCliente(String numeroContribuinte) {
        for (Objeto o : objetos) {
            if (o.getNumeroContribuinte()!=null ) {
            if (o.getNumeroContribuinte().equals(numeroContribuinte)) {
                return (Cliente) o;
            }
            }
        }
        return null;
    }

    public Fatura encontraFatura(String numeroFatura) {
        for (Objeto o : objetos) {
            if ( o.getNumeroFatura()!=null && o.getNumeroFatura().equals(numeroFatura)) {
                return (Fatura)o;
            }
        }
        System.out.println("A Fatura que pretende encontrat não existe!");
        return null;
    }

    public void exportaFicheiroObjetos() {
        File fich = new File("ficheiro.obj");
        try {
            FileOutputStream fos = new FileOutputStream(fich);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(objetos);
            oos.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Erro a criar ficheiro.");
        } catch (IOException ex) {
            System.out.println("Erro a escrever para o ficheiro.");
        }

    }
    public void importarFicheiroObjetos(){
        File f = new File("ficheiro.obj");
        if (f.exists()) {
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<Objeto> obj = (ArrayList<Objeto>) ois.readObject();
            for (Objeto o : obj) {
                objetos.add(o);
            }
            ois.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Erro a abrir ficheiro.");
        } catch (IOException ex) {
            System.out.println("Erro a ler ficheiro.");
        } catch (ClassNotFoundException ex) {
            System.out.println("Erro a converter objeto.");
        }
    }
    }
    public void printEstatisticas() {
        int numeroFaturas=0,numeroProdutos =0;
        double valorTotalSemIva=0, valorTotalComIva=0, valorTotalIva =0;
        for (Objeto o : objetos) {
            if(o.getQuantidadeProdutos()!=0){numeroFaturas+=1;}
            numeroProdutos+=o.getQuantidadeProdutos();
            valorTotalSemIva+=o.totalPrecoSemIva();
            valorTotalIva+=o.totalTaxa();
            valorTotalComIva+=o.totalPrecoComIva();
        }
        System.out.println("Número de faturas: "+numeroFaturas);
        System.out.println("Número de produtos: "+numeroProdutos);
        System.out.println("Valor total sem iva: "+valorTotalSemIva+"$");
        System.out.println("Valor total iva: "+valorTotalIva+"%");
        System.out.println("Valor total com IVA: "+valorTotalComIva+"$");

    }

    public void exportarFatura(Fatura f) {
        try {
            File fich = new File("Fatura(" + f.getNumeroFatura() + ").txt");
            FileWriter fw = new FileWriter(fich);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(f.toString());
            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao imprimir");
        }
    }

    public Fatura importarFatura(String numeroFaturaImportar) {
        Fatura fatura = null;
        Cliente cliente = null;
        ArrayList<Produto> produtos = new ArrayList<>();


        try (BufferedReader br = new BufferedReader(new FileReader("Fatura("+numeroFaturaImportar + ").txt"))) {
            String linha;
            String numeroFatura = null;
            String data = null;

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();

                if (linha.startsWith("Fatura #")) {
                    numeroFatura = linha.split("#")[1].trim();
                } else if (linha.matches("\\d{2}-\\d{2}-\\d{4}")) {
                    data = linha;
                } else if (linha.startsWith("Cliente #")) {
                    String numeroCliente = linha.split("#")[1].trim();
                    String nomeCliente = br.readLine().trim();
                    String localizacaoCliente = br.readLine().trim();
                    cliente = new Cliente(nomeCliente, numeroCliente, localizacaoCliente);

                } else if (linha.startsWith("Produto #")) {
                    String codigoProduto = linha.split("#")[1].trim();
                    linha=br.readLine().trim();
                    String nomeProduto =linha.split("-")[0].trim();
                    String descricao =linha.split(" - ")[1].trim();


                    //String nomeDescricao = br.readLine().trim();
                    linha=br.readLine().trim();
                    String[] detalhes = linha.split("\\|");
                    int quantidade = Integer.parseInt(detalhes[0].split(":")[1].trim());
                    double valorUnitario = Double.parseDouble(detalhes[1].split(":")[1].trim().replace("$",""));
                    String categoriaAlimentar = null, nomeMedico = null, certificacoes = null ,categoriaFarmacia=null;
                    boolean isBiologico = false;

                    while ((linha = br.readLine()) != null && !linha.startsWith("Produto #") && !linha.isEmpty()) {
                        linha = linha.trim();
                        if (linha.startsWith("Categoria Alimentar:")) {
                            categoriaAlimentar = linha.split(":")[1].trim();
                        }else if(linha.startsWith("Categoria Farmaceutica:")){
                            categoriaFarmacia=linha.split(":")[1].trim();
                        }else if (linha.startsWith("Prescrição do Médico:")) {
                            nomeMedico = linha.split(":")[1].trim();
                        } else if (linha.startsWith("Número de Certificações:")) {
                            certificacoes = linha.split(":")[1].trim();
                        } else if (linha.startsWith("Produto Biológico!")) {
                            isBiologico = true;
                        }
                    }

                    // Determinar o tipo do produto e criar o objeto correspondente
                    Produto produto;
                    if (categoriaAlimentar != null) {
                        if(categoriaAlimentar.equals("Vinho")){
                            produto= new Vinho(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), isBiologico, categoriaAlimentar);
                        }else {
                            produto = new ProdutoAlimentarTaxaIntermedia(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), isBiologico, categoriaAlimentar);
                        }
                        } else if (certificacoes != null) {
                        produto = new ProdutoAlimentarTaxaReduzida(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), isBiologico, Integer.parseInt(certificacoes));
                    } else if (nomeMedico != null) {
                        produto = new ProdutoFarmaciaPrescricao(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), isBiologico, nomeMedico);
                    } else if (categoriaFarmacia != null) {
                        produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), categoriaFarmacia);
                    } else {
                        produto = new ProdutoAlimentarTaxaNormal(codigoProduto, nomeProduto, descricao, quantidade, valorUnitario, cliente.getLocalizacao(), isBiologico);
                    }

                    produtos.add(produto);
                    // Se a próxima linha já é outro produto, saímos do loop.
                    if (linha != null && linha.startsWith("Produto #")) {
                        continue;
                    }
                }
            }

            // Criar a fatura
            fatura = new Fatura(numeroFatura, cliente, data, produtos);
            insereFatura(fatura);
        } catch(FileNotFoundException e2){
            System.out.println("Erro ao abrir arquivo! Certifique-se que o arquivo existe!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        return fatura;


    }

    public static void main(String[] args) {
        PooFinancialServices financialServices = new PooFinancialServices();
        financialServices.importarFicheiroObjetos();
        Scanner stdin = new Scanner(System.in);

        while (true) {
            String escolhaa;
            do{
                System.out.println("         Menu:         ");
                System.out.println("• 1 - Criar e editar cliente");
                System.out.println("• 2 - Listar clientes");
                System.out.println("• 3 - Criar e editar fatura");
                System.out.println("• 4 - Listar faturas");
                System.out.println("• 5 - Visualizar fatura");
                System.out.println("• 6 - Exportar fatura");
                System.out.println("• 7 - Importar fatura");
                System.out.println("• 8 - Visualizar estatísticas");
                System.out.println("• 0 - Sair");
                System.out.println("_____________________________");
                escolhaa = stdin.nextLine();
            }while(!Validar.validarMenu(escolhaa));

            int escolha = Integer.parseInt(escolhaa);
            switch (escolha) {
                case 1: // Criar cliente
                    String nome;
                    do {
                        System.out.println("Digite o nome do cliente:");
                        nome = stdin.nextLine();
                    }
                    while(!Validar.validarNome(nome));

                    String numeroContribuinte;
                    do {
                        System.out.println("Digite o numero de contribuinte do cliente:");
                        numeroContribuinte = stdin.nextLine();
                    }while(!Validar.validarNif(numeroContribuinte, 9));

                    String local;
                    do {
                        System.out.println("Escolha a localização do cliente digitando o número correspondente:");
                        System.out.println("1 - Portugal Continental\n2 - Madeira\n3 - Açores");
                        local = stdin.nextLine();
                    }while(!Validar.validarRegiao(local));

                    int localizacao = Integer.parseInt(local);
                    if (localizacao == 1) {
                        financialServices.insereCliente(new Cliente(nome, numeroContribuinte, "Portugal Continental"));
                    }else if (localizacao == 2) {
                        financialServices.insereCliente(new Cliente(nome, numeroContribuinte, "Madeira"));
                    }else if(localizacao == 3) {
                        financialServices.insereCliente(new Cliente(nome, numeroContribuinte, "Açores"));
                    }
                    System.out.println("Cliente criado com sucesso!");
                    break;


                case 2: // Listar clientes
                    System.out.println("Lista de Clientes:");
                    financialServices.listarClientes();
                    break;

                case 3: // Criar fatura
                    String numero;
                    do {
                        System.out.println("Digite o número da fatura:");
                        numero = stdin.nextLine();
                    }while(!Validar.validarFatura(numero));

                    String numeroContribuinteFatura;
                    do {
                        System.out.println("Digite o numero de contribuinte do cliente:");
                        numeroContribuinteFatura = stdin.nextLine();
                    }while(!Validar.validarNif(numeroContribuinteFatura, 9));

                    Cliente cliente = financialServices.encontraCliente(numeroContribuinteFatura);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado. Não foi possível criar a fatura.");
                        break;
                    }

                    ArrayList<Produto> listaProdutos=new ArrayList<>();
                    System.out.println("Digite a lista de produtos, um por um:");
                    String condicao="";
                    do  {
                        String codigoProduto;
                        do {
                            System.out.println("Digite o codigo do produto:");
                            codigoProduto = stdin.nextLine();
                        }while(!Validar.validarNif(codigoProduto, 5));

                        System.out.println("Digite o nome do produto:");
                        String nomeProduto = stdin.nextLine();

                        System.out.println("Digite a descrição do produto:");
                        String descricaoProduto = stdin.nextLine();

                        String quantidadeProdut;
                        int quantidadeProduto;
                        do {
                            System.out.println("Digite a quantidade do produto:");
                            quantidadeProdut = stdin.nextLine();
                        }while(!Validar.validarQuantidade(quantidadeProdut, true));
                        quantidadeProduto = Integer.parseInt(quantidadeProdut);

                        String valorProdut;
                        do {
                            System.out.println("Digite o valor unitário do produto:");
                            valorProdut = stdin.nextLine();
                        }while(!Validar.validarQuantidade(valorProdut, false));
                        double valorProduto = Double.parseDouble(valorProdut);

                        String tipoProdut;
                        do {
                            System.out.println("Escolha o tipo do produto digitando o número correspondente:");
                            System.out.println("1 - Alimentar\n2 - Farmaceutico");
                            tipoProdut = stdin.nextLine();
                        }while(!Validar.validarOpcao(tipoProdut, 2));
                        int tipoProduto = Integer.parseInt(tipoProdut);


                        Produto produto = null;
                        int tipoProdu = tipoProduto;
                        if (tipoProdu==1) {

                            String isBiologic;
                            do {
                                System.out.print("O produto é biológico? (true/false): ");
                                isBiologic = stdin.nextLine();
                            }while(!Validar.validarBool(isBiologic));
                            boolean isBiologico = Boolean.parseBoolean(isBiologic);

                            String taxaProdut;
                            do {
                                System.out.println("Escolha a taxa correspondente ao produto digitando o número correspondente:");
                                System.out.println("1 - Taxa Reduzida\n2 - Taxa Intermédia \n3 - Taxa Normal");
                                taxaProdut = stdin.nextLine();
                            }while(!Validar.validarOpcao(taxaProdut, 3));
                            int taxaProduto = Integer.parseInt(taxaProdut);

                            if (taxaProduto==1) {
                                String certificacoes;
                                do {
                                    System.out.print("Digite quantas dessas certificações tem(ISO22000, FSSC22000, HACCP, GMP): ");
                                    certificacoes = stdin.nextLine();
                                }while(!Validar.validarOpcao(certificacoes, 4));

                                produto = new ProdutoAlimentarTaxaReduzida(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao() , isBiologico, Integer.parseInt(certificacoes));
                            } else if (taxaProduto==3) {
                                produto = new ProdutoAlimentarTaxaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(),isBiologico);
                            }else if (taxaProduto==2) {
                                String categoriaProdut;
                                do {
                                    System.out.println("Escolha a categoria correspondente ao produto digitando o número correspondente:");
                                    System.out.println("1 - Congelados\n2 - Enlatados\n3 - Vinho");
                                    categoriaProdut = stdin.nextLine();
                                }while(!Validar.validarOpcao(categoriaProdut, 3));
                                int categoriaProduto = Integer.parseInt(categoriaProdut);

                                if (categoriaProduto==1) {
                                    produto= new ProdutoAlimentarTaxaIntermedia(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto,cliente.getLocalizacao(), isBiologico,"Congelados");
                                }else if(categoriaProduto==2) {
                                    produto= new ProdutoAlimentarTaxaIntermedia(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), isBiologico,"Enlatados");
                                }else if(categoriaProduto==3) {
                                    produto= new Vinho(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto,cliente.getLocalizacao(), isBiologico,"Vinho");
                                }

                            }
                        } else if (tipoProduto==2) {
                            String tipoFarmaci;
                            do {
                                System.out.println("O produto necessita de presecrição médica:");
                                System.out.print("1 - Sim\n2 - Não\n");
                                tipoFarmaci = stdin.nextLine();
                            }while(!Validar.validarOpcao(tipoFarmaci, 2));
                            int tipoFarmacia = Integer.parseInt(tipoFarmaci);


                            if (tipoFarmacia==2) {
                                String categoriaProdut;
                                do {
                                    System.out.println("Escolha a a categoria correspondente ao produto farmaceutico digitando o número correspondente:");
                                    System.out.println("1 - Beleza\n2 - Bem-estar\n3 - Bebés\n4 - Animais\n5 - Outro");
                                    categoriaProdut = stdin.nextLine();
                                }while(!Validar.validarOpcao(categoriaProdut, 5));
                                int categoriaProduto = Integer.parseInt(categoriaProdut);
                                if (categoriaProduto==1) {
                                    produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), "Beleza");
                                }else if (categoriaProduto==2) {
                                    produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), "Bem-estar");
                                }else if (categoriaProduto==3) {
                                    produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), "Bebés");
                                }else if (categoriaProduto==4) {
                                    produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), "Animais");
                                }else if (categoriaProduto==5) {
                                    produto = new ProdutoFarmaciaNormal(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), "Outro");
                                }else{
                                    System.out.println("!Categoria do produto inválida!");
                                }

                            } else if (tipoFarmacia==1) {
                                System.out.println("Digite o nome do médico que prescreveu: ");
                                String nomeMedico = stdin.nextLine();
                                produto = new ProdutoFarmaciaPrescricao(codigoProduto, nomeProduto, descricaoProduto, quantidadeProduto, valorProduto, cliente.getLocalizacao(), false, nomeMedico);
                            }
                        }

                        listaProdutos.add(produto);
                        System.out.print("Continuar a adicionar mais produtos (y/n): ");
                        condicao = stdin.nextLine();

                    } while (condicao.equalsIgnoreCase("y"));
                    String data;
                    do {
                        System.out.print("Digite a data da compra (DD-MM-YYYY): ");
                        data = stdin.nextLine();
                    }while(!Validar.validarData(data));


                    if (cliente == null) {
                        System.out.println("Cliente não encontrado. Não foi possível criar a fatura.");
                    } else {
                        Fatura fatura = new Fatura(numero, cliente, data,listaProdutos);
                        financialServices.insereFatura(fatura);
                        System.out.println("Fatura criada com sucesso!");
                    }
                    break;


                case 4: // Listar faturas
                    System.out.println("Lista de Faturas:");
                    financialServices.listarFaturas();
                    break;


                case 5:
                    String numeroFaturaAImprimir;
                    do {
                        System.out.println("Digite o número da fatura:");
                        numeroFaturaAImprimir = stdin.nextLine();
                    }while(!Validar.validarFatura(numeroFaturaAImprimir));
                    if(financialServices.encontraFatura(numeroFaturaAImprimir)==null) break;
                    Fatura FaturaAImprimir=financialServices.encontraFatura(numeroFaturaAImprimir);
                    FaturaAImprimir.printFatura();
                    break;

                case 6:
                    String numeroFaturaAExportar;
                    do {
                        System.out.println("Digite o número da fatura:");
                        numeroFaturaAExportar = stdin.nextLine();
                    }while(!Validar.validarFatura(numeroFaturaAExportar));
                    if(financialServices.encontraFatura(numeroFaturaAExportar)==null) break;
                    Fatura faturaAExportar=financialServices.encontraFatura(numeroFaturaAExportar);
                    financialServices.exportarFatura(faturaAExportar);
                    break;


                case 7:
                    String numeroFaturaAImportar;
                    do {
                        System.out.println("Digite o número da fatura:");
                        numeroFaturaAImportar = stdin.nextLine();
                    }while(!Validar.validarFatura(numeroFaturaAImportar));

                    financialServices.importarFatura(numeroFaturaAImportar);
                    break;


                case 8:
                    financialServices.printEstatisticas();
                    break;



                case 0: // Sair
                    System.out.println("Saindo...");
                    stdin.close();
                    financialServices.exportaFicheiroObjetos();
                    return;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}


