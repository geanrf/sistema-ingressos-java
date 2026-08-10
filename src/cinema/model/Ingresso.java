package cinema.model;

// REGRAS DO SISTEMA
public abstract class Ingresso {

    private float valorBase;

    private String nomeDoFilme;

    private boolean dublado;

    private boolean legendado;

    public Ingresso() {
    }

    public Ingresso(float valor, String nomeDoFilme, boolean dublado, boolean legenda) {
        this.valorBase = valor;
        this.nomeDoFilme = nomeDoFilme;
        this.dublado = dublado;
        this.legendado = legenda;

    }

    public float getValorBase() {
        return valorBase;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }

    public String getNomeDoFilme() {
        return nomeDoFilme;
    }

    public void setNomeDoFilme(String nomeDoFilme) {
        this.nomeDoFilme = nomeDoFilme;
    }

    public boolean getDublado() {
        return dublado;
    }

    public void setDublado(boolean dublado) {
        this.dublado = dublado;
    }

    public boolean getLegendado() {
        return legendado;
    }

    public void setLegendado(boolean legendado) {
        this.legendado = legendado;
    }

    public abstract float calcularValorReal();

}
