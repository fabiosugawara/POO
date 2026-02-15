public class Validar {
    protected static boolean validarNome(String string) {
        for (int i = 0; i < string.length(); i++) {
            if (!Character.isUpperCase(string.charAt(i)) && !Character.isLowerCase(string.charAt(i)) && string.charAt(i) != ' ') {
                System.out.println("Nome inválido.");
                return false;
            }
        }
        return true;
    }
    public static boolean validarMenu(String number) {
        if(number.length() > 2) {
            System.out.println("Opção Inválida.");
            return false;
        }
        if(number.length() == 2) {
            if(Character.isDigit(number.charAt(0)) && Character.isDigit(number.charAt(1))) {
                if(number.charAt(0) == '1' && number.charAt(1) == '0') {
                    return true;
                }else{
                    System.out.println("Opção Inválida.");
                    return false;
                }
            }else {
                System.out.println("Opção Inválida.");
                return false;
            }
        }if(number.length() == 1) {
            if(Character.isDigit(number.charAt(0))){
                return true;
            }
        }
        System.out.println("Opção Inválida.");
        return false;
    }
    public static boolean validarNif(String number, int max) {
        for(int i = 0; i < number.length(); i++) {
            if(!Character.isDigit(number.charAt(i))){
                System.out.println("Valor inválido.");
                return false;
            }
        }if(number.length() != max) {
            System.out.println("valor inválido.");
            return false;
        }
        return true;
    }
    public static boolean validarRegiao(String local) {
        if(local.length() == 1) {
            if(Character.isDigit(local.charAt(0)) && (local.charAt(0) == '1' || local.charAt(0) == '2' || local.charAt(0) == '3'))
                return true;
            else{
                System.out.println("Localização Inválida.");
                return false;
            }
        }
        System.out.println("Localização Inválida.");
        return false;
    }
    public static boolean validarFatura(String fatura) {
        if(fatura.length() != 10) {
            System.out.println("Fatura inválida. (Deve conter 10 dígitos)");
            return false;
        }
        else {
            for(int i = 0; i < fatura.length(); i++) {
                if(!Character.isDigit(fatura.charAt(i))){
                    System.out.println("Fatura inválida.");
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean validarOpcao(String opcao, int max) {
        if(opcao.length() > 1) {
            System.out.println("Opção inválida");
            return false;
        }
        for(int i = 0; i < opcao.length(); i++) {
            if(!Character.isDigit(opcao.charAt(i))){
                System.out.println("Opção inválida");
                return false;
            }
            int op = Integer.parseInt(opcao);
            if(op > max || op <= 0) {
                System.out.println("Opção inválida");
                return false;
            }
        }

        return true;
    }
    public static boolean validarQuantidade(String opcao, boolean op) {
        for(int i = 0; i < opcao.length(); i++) {
            if(!Character.isDigit(opcao.charAt(i)) && opcao.charAt(i) != '.') {
                System.out.println("Valor Inválida");
                return false;
            }
        }
        if(op){
            int opc = Integer.parseInt(opcao);
            if(opc < 1) {
                System.out.println("Valor inválido.");
                return false;
            }
        }

        return true;
    }
    public static boolean validarBool(String bool){
        if(!"true".equalsIgnoreCase(bool) && !"false".equalsIgnoreCase(bool)) {
            System.out.println("Opção inválida.");
            return false;
        }
        return true;
    }
    public static boolean validarData(String data) {
        if (data == null || data.length() != 10 || data.charAt(2) != '-' || data.charAt(5) != '-') {
            System.out.println("Insira uma data válida.");
            return false;
        }

        String[] partes = data.split("-");
        if (partes.length != 3) {
            System.out.println("Insira uma data válida.");
            return false;
        }

        int dia, mes, ano;

        try {
            dia = Integer.parseInt(partes[0]);
            mes = Integer.parseInt(partes[1]);
            ano = Integer.parseInt(partes[2]);
        } catch (NumberFormatException e) {
            System.out.println("Insira uma data válida.");
            return false;
        }

        if (dia < 1 || dia > 31 || mes < 1 || mes > 12 || ano < 1900 || ano >= 2025) {
            System.out.println("Insira uma data válida.");
            return false;
        }

        if (mes == 2) {
            if (isAnoBissexto(ano)) {
                if (dia > 29) {
                    System.out.println("Insira uma data válida.");
                    return false;
                }
            } else {
                if (dia > 28) {
                    System.out.println("Insira uma data válida.");
                    return false;
                }
            }
        }
        else if ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30) {
            System.out.println("Insira uma data válida.");
            return false;
        }

        return true;
    }
    private static boolean isAnoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

}
