package cinema.controller;

import cinema.model.*;

// CONTROLE DE FLUXO
public class IngressoController {


    public Ingresso criarIngresso(int tipo, float valorBase, String nomeDoFilme, boolean dublado, boolean legendado, int qtdPessoas) {

        if (tipo == 1) {
            return new IngressoInteira(valorBase, nomeDoFilme, dublado, legendado);
        }

        if (tipo == 2) {
            return new IngressoMeia(valorBase, nomeDoFilme, dublado, legendado);
        }

        if (tipo == 3) {
            return new IngressoFamilia(valorBase, nomeDoFilme, dublado, legendado, qtdPessoas);
        }
        return null;

    }

    public float calcularValor(Ingresso ingresso) {

        return ingresso.calcularValorReal();
    }

}
