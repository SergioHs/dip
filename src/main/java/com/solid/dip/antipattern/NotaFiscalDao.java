package com.solid.dip.antipattern;

class NotaFiscalDao {
    void persiste(NotaFiscal notaFiscal) {
        System.out.println("Saving invoice with amount: " + notaFiscal.getAmount() + " and taxes: " + notaFiscal.getTaxes());
    }
}
