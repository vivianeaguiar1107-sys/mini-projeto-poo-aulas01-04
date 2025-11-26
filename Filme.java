// Subclasse Filme
public class Filme extends Midia {
    private int duracaoMinutos;
    
    // Construtor padrão
    public Filme() {
        super();
        this.duracaoMinutos = 0;
    }
    
    // Construtor com parâmetros
    public Filme(String titulo, int anoLancamento, String genero, int duracaoMinutos) {
        super(titulo, anoLancamento, genero);
        setDuracaoMinutos(duracaoMinutos);
    }
    
    // Getter e Setter com validação
    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }
    
    public void setDuracaoMinutos(int duracaoMinutos) {
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero");
        }
        this.duracaoMinutos = duracaoMinutos;
    }
    
    // Sobrescrevendo o método exibirResumo
    @Override
    public void exibirResumo() {
        super.exibirResumo();
        System.out.println("Tipo: Filme");
        System.out.println("Duração: " + duracaoMinutos + " minutos");
        System.out.println("----------------------------------------");
    }
}