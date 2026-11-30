package br.edu.unespar.hotel.model;

public class Reserva {
    private Quarto quarto;
    private Hospede hospede;
    private StatusReserva status;
    private FormaPagamento formaPagamento;

    public Reserva() {
    }

    public Reserva(Quarto quarto,
                   Hospede hospede,
                   StatusReserva status,
                   FormaPagamento formaPagamento) {
        this.quarto = quarto;
        this.hospede = hospede;
        this.status = status;
        this.formaPagamento = formaPagamento;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    @Override
    public String toString() {
        return "Quarto: " + quarto + ", hospede: " + hospede;
    }
}
