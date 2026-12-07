public class Show extends Evento implements Orcavel, Manutencao {
    private int quantidadeArtistas;

    public Show(String nome, int quantidadeConvidados, Double custoBase, int quantidadeArtistas) {
        super(nome, quantidadeConvidados, custoBase);
        this.quantidadeArtistas = quantidadeArtistas;
    }

    @Override
    public Double calcularCusto() {
        return getCustoBase() + 60.00 * getQuantidadeConvidados() + 1000.00 * quantidadeArtistas;
    }

    @Override
    public Double custoManutencao() {
        return 800.00 + 100.00 * quantidadeArtistas;
    }

    @Override
    public boolean precisaManutencao(int eventosRealizados) {
        return eventosRealizados > 20;
    }
}
