package com.solid.dip.pattern.acoes;

import com.solid.dip.pattern.domain.NotaFiscal;
import com.solid.dip.pattern.interfaces.AcaoAposGerarNotaFiscal;
import org.springframework.stereotype.Component;


@Component
public class EnviarEmail implements AcaoAposGerarNotaFiscal {
    public void executaAcoes(NotaFiscal nf) {
            System.out.println("Enviando email para o cliente");
    }
}
