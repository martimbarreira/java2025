public class Main {
    public static void main(String[] args) {
        // Cria objeto da classe Data
        Data nova_data = new Data();

        // Define uma data válida
        nova_data.setMes(2);  // define mês primeiro
        nova_data.setAno(2024); // define ano
        nova_data.setDia(29); // 28 é válido em 2025 (não bissexto)

        // Mostra a data
        nova_data.mostrarData();

    }
}