package com.solid.dip.antipattern;

class GeradorDeNotaFiscal {

    private final EnviadorDeEmail email;
    private final NotaFiscalDao dao;

    protected GeradorDeNotaFiscal(EnviadorDeEmail email, NotaFiscalDao dao) {
        this.email = email;
        this.dao = dao;
    }

    NotaFiscal gera(NotaFiscal notaFiscal) {

        double valor = notaFiscal.getValorMensal();

        NotaFiscal nf = new NotaFiscal(
                valor,
                impostoSimplesSobreO(valor)
        );

        email.enviaEmail(nf);
        dao.persiste(nf);

        return nf;
    }

    private double impostoSimplesSobreO(double valor) {
        return valor * 0.06;
    }
}