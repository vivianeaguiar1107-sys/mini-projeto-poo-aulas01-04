// Classe principal App
public class App {
    public static void main(String[] args) {
        System.out.println("=== CATÁLOGO DE FILMES E SÉRIES ===\n");
        
        // Criando filmes usando sobrecarga de construtores
        Filme filme1 = new Filme("O Poderoso Chefão", 1972, "Drama", 175);
        Filme filme2 = new Filme();
        filme2.setTitulo("Interestelar");
        filme2.setAnoLancamento(2014);
        filme2.setGenero("Ficção Científica");
        filme2.setDuracaoMinutos(169);
        
        // Criando séries usando sobrecarga de construtores
        Serie serie1 = new Serie("Breaking Bad", 2008, "Drama", 5, 13);
        Serie serie2 = new Serie();
        serie2.setTitulo("Stranger Things");
        serie2.setAnoLancamento(2016);
        serie2.setGenero("Ficção Científica");
        serie2.setTemporadas(4);
        serie2.setEpisodiosPorTemporada(8);
        
        // Criando um array de mídias para demonstrar polimorfismo
        Midia[] catalogo = {filme1, filme2, serie1, serie2};
        
        // Exibindo o catálogo usando polimorfismo
        for (Midia midia : catalogo) {
            midia.exibirResumo(); // Chamada polimórfica
        }
        
        // Demonstração adicional de funcionalidades
        System.out.println("\n=== DETALHES ADICIONAIS ===");
        
        // Testando validações
        try {
            Filme filmeInvalido = new Filme("", 2020, "Ação", 120);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de validação: " + e.getMessage());
        }
        
        // Testando getters
        System.out.println("\nInformações específicas:");
        System.out.println("Duração de '" + filme1.getTitulo() + "': " + filme1.getDuracaoMinutos() + " minutos");
        System.out.println("Total de episódios de '" + serie1.getTitulo() + "': " + serie1.getTotalEpisodios());
    }
}