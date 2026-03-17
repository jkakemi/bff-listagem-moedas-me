package br.com.moedas.application.usecase;

import br.com.moedas.domain.model.Moedas;
import br.com.moedas.domain.port.in.ListarMoedasUseCase;
import br.com.moedas.domain.port.out.ObterMoedasPort;

import java.util.List;

public class ListarMoedasUseCaseImpl implements ListarMoedasUseCase {
    private final ObterMoedasPort obterMoedasPort;

    public ListarMoedasUseCaseImpl(ObterMoedasPort obterMoedasPort) {
        this.obterMoedasPort = obterMoedasPort;
    }

    @Override
    public List<Moedas> executar() {
        return obterMoedasPort.getMoedas();
    }

}
