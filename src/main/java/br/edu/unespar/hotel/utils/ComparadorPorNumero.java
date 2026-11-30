package br.edu.unespar.hotel.utils;

import java.util.Comparator;
import br.edu.unespar.hotel.model.Quarto;

public class ComparadorPorNumero implements Comparator<Quarto> {

    @Override
    public int compare(Quarto q1, Quarto q2) {
        return Integer.compare(q1.getNumero(), q2.getNumero());
    }
}
