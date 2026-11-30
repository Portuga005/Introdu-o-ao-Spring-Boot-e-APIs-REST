package br.edu.unespar.hotel.service;

import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import br.edu.unespar.hotel.dto.PrecoResponse;
import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Hotel;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.strategy.EstrategiaPreco;
import br.edu.unespar.hotel.strategy.PrecoNormal;
import br.edu.unespar.hotel.strategy.PrecoPromocional;
import br.edu.unespar.hotel.utils.FiltroPorDisponibilidade;

@Service
public class QuartoService {

    private final Hotel hotel = new Hotel();
    private long proximoId = 1;

    public QuartoService() {
        hotel.adicionarQuarto(new Quarto(proximoId++, 101, 180.0, Tipo.SIMPLES, Disponibilidade.DISPONIVEL));
        hotel.adicionarQuarto(new Quarto(proximoId++, 102, 250.0, Tipo.DUPLO, Disponibilidade.DISPONIVEL));
        hotel.adicionarQuarto(new Quarto(proximoId++, 201, 450.0, Tipo.COBERTURA, Disponibilidade.OCUPADO));
        hotel.adicionarQuarto(new Quarto(proximoId++, 202, 380.0, Tipo.SUITE, Disponibilidade.DISPONIVEL));
        hotel.adicionarQuarto(new Quarto(proximoId++, 301, 620.0, Tipo.SUPER_PREMIUM, Disponibilidade.MANUTENCAO));
    }

    public List<Quarto> listar() {
        return hotel.getQuartos();
    }

    public Quarto buscarPorId(Long id) {
        return hotel.getQuartos().stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Quarto adicionar(Quarto quarto) {
        validarQuarto(quarto, null);

        quarto.setId(proximoId++);
        if (quarto.getDisponibilidade() == null) {
            quarto.setDisponibilidade(Disponibilidade.DISPONIVEL);
        }

        hotel.adicionarQuarto(quarto);
        return quarto;
    }

    public Quarto atualizar(Long id, Quarto novosDados) {
        Quarto quarto = buscarPorId(id);
        if (quarto == null) {
            return null;
        }

        validarQuarto(novosDados, id);

        quarto.setNumero(novosDados.getNumero());
        quarto.setValorDiaria(novosDados.getValorDiaria());
        quarto.setTipo(novosDados.getTipo());
        if (novosDados.getDisponibilidade() != null) {
            quarto.setDisponibilidade(novosDados.getDisponibilidade());
        }

        return quarto;
    }

    public boolean remover(Long id) {
        return hotel.getQuartos().removeIf(q -> q.getId().equals(id));
    }

    public List<Quarto> buscarPorTipo(Tipo tipo) {
        return hotel.filtrar(q -> q.getTipo() == tipo);
    }

    public List<Quarto> buscarDisponiveis() {
        return hotel.filtrar(new FiltroPorDisponibilidade(Disponibilidade.DISPONIVEL));
    }

    public List<Quarto> consultar(Tipo tipo, Double valorMaximo, Disponibilidade disponibilidade) {
        if (valorMaximo != null && valorMaximo <= 0) {
            throw new IllegalArgumentException("O valor maximo deve ser maior que zero.");
        }

        Predicate<Quarto> criterio = q -> true;

        if (tipo != null) {
            criterio = criterio.and(q -> q.getTipo() == tipo);
        }
        if (valorMaximo != null) {
            criterio = criterio.and(q -> q.getValorDiaria() <= valorMaximo);
        }
        if (disponibilidade != null) {
            criterio = criterio.and(new FiltroPorDisponibilidade(disponibilidade));
        }

        return hotel.filtrar(criterio);
    }

    public PrecoResponse calcularPreco(Long id, int dias, TipoTarifa tipoTarifa) {
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }

        Quarto quarto = buscarPorId(id);
        if (quarto == null) {
            return null;
        }

        TipoTarifa tarifa = (tipoTarifa != null) ? tipoTarifa : TipoTarifa.NORMAL;
        EstrategiaPreco estrategia = switch (tarifa) {
            case NORMAL -> new PrecoNormal();
            case PROMOCIONAL -> new PrecoPromocional();
        };

        double total = estrategia.calcular(quarto, dias);
        return new PrecoResponse(quarto.getId(), dias, tarifa, total);
    }

    private void validarQuarto(Quarto quarto, Long idIgnorado) {
        if (quarto == null) {
            throw new IllegalArgumentException("Os dados do quarto sao obrigatorios.");
        }
        if (quarto.getNumero() <= 0) {
            throw new IllegalArgumentException("O numero do quarto deve ser positivo.");
        }
        if (quarto.getValorDiaria() <= 0) {
            throw new IllegalArgumentException("O valor da diaria deve ser maior que zero.");
        }
        if (quarto.getTipo() == null) {
            throw new IllegalArgumentException("O tipo do quarto e obrigatorio.");
        }

        boolean numeroDuplicado = hotel.getQuartos().stream()
                .anyMatch(q -> q.getNumero() == quarto.getNumero()
                        && (idIgnorado == null || !q.getId().equals(idIgnorado)));

        if (numeroDuplicado) {
            throw new IllegalArgumentException("Ja existe um quarto cadastrado com o numero " + quarto.getNumero() + ".");
        }
    }
}
