package br.edu.unespar.hotel.strategy;

import br.edu.unespar.hotel.model.Quarto;

public class PrecoPromocional implements EstrategiaPreco {

    private static final double DESCONTO = 0.15;

    @Override
    public double calcular(Quarto quarto, int dias) {
        double subtotal = quarto.getValorDiaria() * dias;
        return subtotal * (1.0 - DESCONTO);
    }
}
