public abstract class Evento {
    private String nome;
    private int quantidadeConvidados;
    private Double custoBase;

    public Evento(String nome, int quantidadeConvidados, Double custoBase) {
        this.nome = nome;
        this.quantidadeConvidados = quantidadeConvidados;
        this.custoBase = custoBase;
    }

    public String getNome() { return nome; }
    public int getQuantidadeConvidados() { return quantidadeConvidados; }
    public Double getCustoBase() { return custoBase; }

    public abstract Double calcularCusto();

    public String exibirDetalhes() {
        return "Evento: " + nome
             + " | Convidados: " + quantidadeConvidados
             + " | Custo-base: R$ " + String.format("%.2f", custoBase);
    }
}
