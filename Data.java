public class Data {

    private int dia;
    private int mes;
    private int ano;

    // Construtor padrão
    public Data() {
        this(1, 1, 2025); // data padrão válida
    }

    // Construtor com parâmetros
    public Data(int dia, int mes, int ano) {
        // Atribui primeiro ano e mês para validar o dia corretamente
        setAno(ano);
        setMes(mes);
        setDia(dia);
    }

    // Getters
    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    // Setters com validação
    public void setAno(int ano) {
        if (ano > 0) {
            int diasNoMesAtual = diasNoMes(mes, ano);
            if (dia > diasNoMesAtual) {
                System.out.println("o dia atual não é válido para este ano. Altere o valor do dia.");
            }
            this.ano = ano;
        } else {
            System.out.println("Ano inválido");
        }
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            int diasNoMesAtual = diasNoMes(mes, ano);
            if (dia > diasNoMesAtual) {
                System.out.println("o dia atual não é válido para este mês. Altere o valor do dia.");
            }
            this.mes = mes;
        } else {
            System.out.println("Mês inválido");
        }
    }

    public void setDia(int dia) {
        if (mes == 0) {
            System.out.println("Defina um mês válido antes do dia");
            return;
        }

        int diasNoMesAtual = diasNoMes(mes, ano);

        if (dia >= 1 && dia <= diasNoMesAtual) {
            this.dia = dia;
        } else {
            System.out.println("Dia inválido para o mês dado");
        }
    }

    // Verifica se o ano é bissexto
    private boolean isBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    // Retorna a quantidade máxima de dias do mês para o ano informado
    //?=true :=false
    private int diasNoMes(int mes, int ano) {
        if (mes == 2) {
            return isBissexto(ano) ? 29 : 28;
        }
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }
        if (mes >= 1 && mes <= 12) {
            return 31;
        }
        return 0; // mês inválido
    }

    // Mostra a data formatada
    public void mostrarData() {
        System.out.printf("%02d/%02d/%04d\n", dia, mes, ano);
    }
}