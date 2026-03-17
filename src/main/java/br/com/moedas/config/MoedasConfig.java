package br.com.moedas.config;

import br.com.moedas.application.usecase.ListarMoedasUseCaseImpl;
import br.com.moedas.domain.port.in.ListarMoedasUseCase;
import br.com.moedas.domain.port.out.ObterMoedasPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MoedasConfig {
    @Bean
    public ListarMoedasUseCase listarMoedasUseCase(ObterMoedasPort obterMoedasPort) {
        return new ListarMoedasUseCaseImpl(obterMoedasPort);
    }
}
