package br.edu.unespar.hotel.model;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Hotel {
    private List<Quarto> quartos;
    private List<Reserva> reservas;

    public Hotel() {
        this.quartos = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public List<Quarto> getQuartos() {
        return quartos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void adicionarQuarto(int numero,
                                double valorDiaria,
                                Tipo tipo,
                                Disponibilidade disponibilidade) {
        Quarto quarto = new Quarto(numero, valorDiaria, tipo, disponibilidade);
        this.quartos.add(quarto);
    }

    public void adicionarQuarto(Quarto quarto) {
        this.quartos.add(quarto);
    }

    public void adicionarReserva(Reserva reserva) {
        this.reservas.add(reserva);
    }

    public void listarQuartos() {
        for (Quarto q : this.quartos) {
            System.out.println(q.toString());
        }
    }

    public List<Quarto> filtrar(Predicate<Quarto> criterio) {
        return quartos.stream().filter(criterio).toList();
    }
}
