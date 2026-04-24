package com.solid.dip.antipattern;

class NotaFiscal {

    private double amount;
    private double taxes;

    NotaFiscal(double amount, double taxes) {
        this.taxes = taxes;
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }

    double getTaxes() {
        return taxes;
    }

    double getValorMensal() {
        return amount*30;
    }
}