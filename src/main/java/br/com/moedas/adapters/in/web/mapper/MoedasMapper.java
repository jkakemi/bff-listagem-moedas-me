package br.com.moedas.adapters.in.web.mapper;

import br.com.moedas.adapters.in.web.dto.MoedasBffResponseDTO;
import br.com.moedas.domain.model.Moedas;
import org.springframework.stereotype.Component;

@Component
public class MoedasMapper {
    public MoedasBffResponseDTO toDto(Moedas moedasDomain) {
        if (moedasDomain == null) return null;

        return new MoedasBffResponseDTO(
                moedasDomain.getCodigoBacen(),
                moedasDomain.getSigla(),
                moedasDomain.getDescricao()
        );
    }
}
