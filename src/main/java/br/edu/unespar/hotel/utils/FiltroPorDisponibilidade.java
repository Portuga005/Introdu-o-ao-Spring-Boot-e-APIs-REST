package br.edu.unespar.hotel.utils;

import java.util.function.Predicate;
import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;

public class FiltroPorDisponibilidade implements Predicate<Quarto> {

    private final Disponibilidade disponibilidade;

    public FiltroPorDisponibilidade(Disponibilidade disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    @Override
    public boolean test(Quarto quarto) {
        return quarto.getDisponibilidade() == disponibilidade;
    }
}
