// Classe base Midia
public class Midia {
    private String titulo;
    private int anoLancamento;
    private String genero;
    
    // Construtor padrão
    public Midia() {
        this.titulo = "Sem título";
        this.anoLancamento = 0;
        this.genero = "Não definido";
    }
    
    // Construtor com parâmetros
    public Midia(String titulo, int anoLancamento, String genero) {
        setTitulo(titulo);
        setAnoLancamento(anoLancamento);
        setGenero(genero);
    }
    
    // Getters e Setters com validação
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        this.titulo = titulo.trim();
    }
    
    public int getAnoLancamento() {
        return anoLancamento;
    }
    
    public void setAnoLancamento(int anoLancamento) {
        if (anoLancamento < 1888) { // Primeiro filme da história
            throw new IllegalArgumentException("Ano de lançamento inválido");
        }
        this.anoLancamento = anoLancamento;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("Gênero não pode ser vazio");
        }
        this.genero = genero.trim();
    }
    
    // Método para exibir resumo
    public void exibirResumo() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano de Lançamento: " + anoLancamento);
        System.out.println("Gênero: " + genero);
    }
}