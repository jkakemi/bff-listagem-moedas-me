package br.com.moedas.adapters.out;

import br.com.moedas.domain.model.Moedas;
import br.com.moedas.domain.port.out.ObterMoedasPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MoedasSrvClientAdapter implements ObterMoedasPort {

    private final MoedasSrvFeignClient moedasSrvFeignClient;

    public MoedasSrvClientAdapter(MoedasSrvFeignClient moedasSrvFeignClient) {
        this.moedasSrvFeignClient = moedasSrvFeignClient;
    }

    @Override
    public List<Moedas> getMoedas() {

        var srvResponse = moedasSrvFeignClient.listarMoedas();

        if (srvResponse == null) return List.of();

        return srvResponse.stream()
                .map(dto -> new Moedas(dto.codigoBacen(), dto.sigla(), dto.descricao()))
                .collect(Collectors.toList());
    }
}
