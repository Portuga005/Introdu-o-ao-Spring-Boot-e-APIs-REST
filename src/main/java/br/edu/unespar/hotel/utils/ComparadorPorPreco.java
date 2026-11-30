package br.edu.unespar.hotel.utils;

import java.util.Comparator;
import br.edu.unespar.hotel.model.Quarto;

public class ComparadorPorPreco implements Comparator<Quarto> {

    @Override
    public int compare(Quarto q1, Quarto q2) {
        return Double.compare(q1.getValorDiaria(), q2.getValorDiaria());
    }
}
