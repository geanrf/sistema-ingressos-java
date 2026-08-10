package cinema.model;

public class IngressoFamilia extends Ingresso {

    private int qtdPessoas;

    public IngressoFamilia(float valor, String nomeDoFilme, boolean dublado, boolean legenda, int qtdPessoas) {
        super(valor, nomeDoFilme, dublado, legenda);
        this.qtdPessoas = qtdPessoas;
    }

    public int getQtdPessoas() {
        return qtdPessoas;
    }

    public void setQtdPessoas(int qtdPessoas) {
        this.qtdPessoas = qtdPessoas;
    }

    @Override
    public float calcularValorReal() {

        float valorBruto = getValorBase() * qtdPessoas;

        if (qtdPessoas <= 3) {
            return valorBruto;
        } else {
            float desconto = valorBruto * 0.05F;
            return valorBruto - desconto;
        }

    }

}
