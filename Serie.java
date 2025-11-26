// Subclasse Serie
public class Serie extends Midia {
    private int temporadas;
    private int episodiosPorTemporada;
    
    // Construtor padrão
    public Serie() {
        super();
        this.temporadas = 0;
        this.episodiosPorTemporada = 0;
    }
    
    // Construtor com parâmetros
    public Serie(String titulo, int anoLancamento, String genero, int temporadas, int episodiosPorTemporada) {
        super(titulo, anoLancamento, genero);
        setTemporadas(temporadas);
        setEpisodiosPorTemporada(episodiosPorTemporada);
    }
    
    // Getters e Setters com validação
    public int getTemporadas() {
        return temporadas;
    }
    
    public void setTemporadas(int temporadas) {
        if (temporadas <= 0) {
            throw new IllegalArgumentException("Número de temporadas deve ser maior que zero");
        }
        this.temporadas = temporadas;
    }
    
    public int getEpisodiosPorTemporada() {
        return episodiosPorTemporada;
    }
    
    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        if (episodiosPorTemporada <= 0) {
            throw new IllegalArgumentException("Número de episódios por temporada deve ser maior que zero");
        }
        this.episodiosPorTemporada = episodiosPorTemporada;
    }
    
    // Método para calcular o total de episódios
    public int getTotalEpisodios() {
        return temporadas * episodiosPorTemporada;
    }
    
    // Sobrescrevendo o método exibirResumo
    @Override
    public void exibirResumo() {
        super.exibirResumo();
        System.out.println("Tipo: Série");
        System.out.println("Temporadas: " + temporadas);
        System.out.println("Episódios por Temporada: " + episodiosPorTemporada);
        System.out.println("Total de Episódios: " + getTotalEpisodios());
        System.out.println("----------------------------------------");
    }
}