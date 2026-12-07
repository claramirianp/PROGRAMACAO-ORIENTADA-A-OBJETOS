public class EventoCorporativo extends Evento implements Orcavel {
    private boolean possuiCoffeeBreak;

    public EventoCorporativo(String nome, int quantidadeConvidados, Double custoBase, boolean possuiCoffeeBreak) {
        super(nome, quantidadeConvidados, custoBase);
        this.possuiCoffeeBreak = possuiCoffeeBreak;
    }

    @Override
    public Double calcularCusto() {
        double porConvidado = 25.00 + (possuiCoffeeBreak ? 15.00 : 0.0);
        return getCustoBase() + porConvidado * getQuantidadeConvidados();
    }
}
