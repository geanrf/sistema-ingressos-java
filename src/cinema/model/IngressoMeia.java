package cinema.model;

public class IngressoMeia extends Ingresso {

    public IngressoMeia(float valor, String nomeDoFilme, boolean dublado, boolean legenda) {
        super(valor, nomeDoFilme, dublado, legenda);
    }

    @Override
    public float calcularValorReal() {

        return getValorBase() / 2;
    }

}
