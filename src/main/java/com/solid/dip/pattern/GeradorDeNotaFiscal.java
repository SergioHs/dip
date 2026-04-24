package com.solid.dip.pattern;

import com.solid.dip.pattern.domain.NotaFiscal;
import com.solid.dip.pattern.interfaces.AcaoAposGerarNotaFiscal;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeradorDeNotaFiscal {

    private final List<AcaoAposGerarNotaFiscal> acoes;

    public GeradorDeNotaFiscal(List<AcaoAposGerarNotaFiscal> acoes) {
        this.acoes = acoes;
    }

    public NotaFiscal gera(NotaFiscal notaFiscal) {

        double valor = notaFiscal.getValorMensal();

        NotaFiscal nf = new NotaFiscal(
                valor,
                impostoSimplesSobreO(valor)
        );

        for (AcaoAposGerarNotaFiscal acao : acoes) {
            acao.executaAcoes(nf);
        }

        return nf;
    }

    private double impostoSimplesSobreO(double valor) {
        return valor * 0.06;
    }
}