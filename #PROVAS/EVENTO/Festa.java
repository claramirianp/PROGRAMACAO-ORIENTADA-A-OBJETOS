public class Festa extends Evento implements Orcavel {
    private boolean possuiDecoracao;

    public Festa(String nome, int quantidadeConvidados, Double custoBase, boolean possuiDecoracao) {
        super(nome, quantidadeConvidados, custoBase);
        this.possuiDecoracao = possuiDecoracao;
    }

    @Override
    public Double calcularCusto() {
        double total = getCustoBase() + 40.00 * getQuantidadeConvidados();
        if (possuiDecoracao) total += 500.00;
        return total;
    }
}
