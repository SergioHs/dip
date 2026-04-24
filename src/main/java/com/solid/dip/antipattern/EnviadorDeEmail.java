package com.solid.dip.antipattern;

class EnviadorDeEmail {
    void enviaEmail(NotaFiscal notaFiscal) {
        System.out.println("Sending email with invoice amount: " + notaFiscal.getAmount() + " and taxes: " + notaFiscal.getTaxes());
    }
}
