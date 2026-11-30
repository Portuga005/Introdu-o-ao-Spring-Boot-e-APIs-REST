package br.edu.unespar.hotel.strategy;

import br.edu.unespar.hotel.model.Quarto;

public class PrecoNormal implements EstrategiaPreco {

    @Override
    public double calcular(Quarto quarto, int dias) {
        return quarto.getValorDiaria() * dias;
    }
}
