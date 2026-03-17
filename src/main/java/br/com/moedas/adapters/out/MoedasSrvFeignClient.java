package br.com.moedas.adapters.out;

import br.com.moedas.adapters.out.dto.MoedasSrvResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "srv-listagem-moedas-me", url = "http://localhost:8080")
public interface MoedasSrvFeignClient {

    @GetMapping("/api/v1/moedas")
    List<MoedasSrvResponseDTO> listarMoedas();
}
