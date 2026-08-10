package cinema.model;

public class IngressoInteira extends Ingresso {

    public IngressoInteira(float valor, String nomeDoFilme, boolean dublado, boolean legenda) {
        super(valor, nomeDoFilme, dublado, legenda);
    }

    @Override
    public float calcularValorReal() {

        return getValorBase();
    }

}
