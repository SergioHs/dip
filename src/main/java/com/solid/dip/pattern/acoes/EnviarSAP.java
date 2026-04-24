package com.solid.dip.pattern.acoes;

import com.solid.dip.pattern.domain.NotaFiscal;
import com.solid.dip.pattern.interfaces.AcaoAposGerarNotaFiscal;
import org.springframework.stereotype.Component;


@Component
public class EnviarSAP implements AcaoAposGerarNotaFiscal {
    public void executaAcoes(NotaFiscal nf) {
            System.out.println("Enviando para o SAP");
    }
}
