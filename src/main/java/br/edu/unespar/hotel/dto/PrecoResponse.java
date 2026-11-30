package br.edu.unespar.hotel.dto;

import br.edu.unespar.hotel.model.TipoTarifa;

public record PrecoResponse(
        Long quartoId,
        int dias,
        TipoTarifa tipoTarifa,
        double valorTotal) {
}
