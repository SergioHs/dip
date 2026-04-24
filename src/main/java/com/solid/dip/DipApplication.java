package com.solid.dip;

import com.solid.dip.pattern.GeradorDeNotaFiscal;
import com.solid.dip.pattern.domain.NotaFiscal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DipApplication {

	public static void main(String[] args) {
		SpringApplication.run(DipApplication.class, args);
	}

	@Bean
	CommandLineRunner run(GeradorDeNotaFiscal gerador) {
		return args -> {
			NotaFiscal entrada = new NotaFiscal(1000.0, 0.0);
			NotaFiscal gerada = gerador.gera(entrada);

			System.out.println("Valor NF: " + gerada.getValorMensal());
			System.out.println("Imposto NF: " + gerada.getTaxes());
		};
	}
}
