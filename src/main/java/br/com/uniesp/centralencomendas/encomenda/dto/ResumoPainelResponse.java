package br.com.uniesp.centralencomendas.encomenda.dto;

import java.math.BigDecimal;

public record ResumoPainelResponse(
        long aguardandoSinalMaterial,
        long emProducao,
        long pronto,
        long entregue,
        long cancelado,
        long pedidosComCustoExtra,
        BigDecimal totalAReceber
) {
}
