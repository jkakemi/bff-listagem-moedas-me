package br.com.moedas.adapters.in.web;

import br.com.moedas.adapters.in.web.dto.MoedasBffResponseDTO;
import br.com.moedas.adapters.in.web.mapper.MoedasMapper;
import br.com.moedas.domain.port.in.ListarMoedasUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/moedas")
public class MoedasController {

    private final ListarMoedasUseCase listarMoedasUseCase;
    private final MoedasMapper moedasMapper;

    public MoedasController(ListarMoedasUseCase listarMoedasUseCase, MoedasMapper moedasMapper) {
        this.listarMoedasUseCase = listarMoedasUseCase;
        this.moedasMapper = moedasMapper;
    }

    @GetMapping
    public ResponseEntity<List<MoedasBffResponseDTO>> listarMoedas() {

        var moedasDomain = listarMoedasUseCase.executar();

        if (moedasDomain.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        List<MoedasBffResponseDTO> response = moedasDomain.stream()
                .map(moedasMapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}