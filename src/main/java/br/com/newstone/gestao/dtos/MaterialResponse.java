package br.com.newstone.gestao.dtos;

import br.com.newstone.gestao.enums.TipoMaterial;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MaterialResponse(
        UUID id,
        String nome,
        BigDecimal precoM2,
        TipoMaterial tipo,
        boolean ativo,
        LocalDateTime criadoEm
) {
}
