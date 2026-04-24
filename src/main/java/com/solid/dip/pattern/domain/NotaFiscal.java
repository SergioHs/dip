package com.solid.dip.pattern.domain;

public class NotaFiscal {

    private double amount;
    private double taxes;

    public NotaFiscal(double amount, double taxes) {
        this.taxes = taxes;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public double getTaxes() {
        return taxes;
    }

    public double getValorMensal() {
        return amount*30;
    }
}