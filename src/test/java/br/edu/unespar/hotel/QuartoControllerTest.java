package br.edu.unespar.hotel;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class QuartoControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void endpointTesteFunciona() throws Exception {
        mvc.perform(get("/teste"))
                .andExpect(status().isOk())
                .andExpect(content().string("SistemaHotel funcionando"));
    }

    @Test
    void listaQuartosIniciais() throws Exception {
        mvc.perform(get("/quartos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].numero").value(101));
    }

    @Test
    void buscaPorIdExistenteEInexistente() throws Exception {
        mvc.perform(get("/quartos/1")).andExpect(status().isOk());
        mvc.perform(get("/quartos/9999")).andExpect(status().isNotFound());
    }

    @Test
    void criaAtualizaERemove() throws Exception {
        String corpo = "{\"numero\": 401, \"valorDiaria\": 300, \"tipo\": \"SUITE\"}";

        String resposta = mvc.perform(post("/quartos")
                        .contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.disponibilidade").value("DISPONIVEL"))
                .andExpect(jsonPath("$.tipo").value("SUITE"))
                .andReturn().getResponse().getContentAsString();

        String id = resposta.replaceAll(".*\"id\":(\\d+).*", "$1");

        String novo = "{\"numero\": 401, \"valorDiaria\": 320, \"tipo\": \"SUPER_PREMIUM\", "
                + "\"disponibilidade\": \"OCUPADO\"}";
        mvc.perform(put("/quartos/" + id)
                        .contentType(MediaType.APPLICATION_JSON).content(novo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valorDiaria").value(320.0))
                .andExpect(jsonPath("$.tipo").value("SUPER_PREMIUM"));

        mvc.perform(delete("/quartos/" + id)).andExpect(status().isNoContent());
        mvc.perform(delete("/quartos/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void rejeitaQuartoInvalido() throws Exception {
        String invalido = "{\"numero\": 0, \"valorDiaria\": -5, \"tipo\": \"SIMPLES\"}";
        mvc.perform(post("/quartos")
                        .contentType(MediaType.APPLICATION_JSON).content(invalido))
                .andExpect(status().isBadRequest());
    }

    @Test
    void filtraPorTipoEDisponiveis() throws Exception {
        mvc.perform(get("/quartos/tipo").param("tipo", "DUPLO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tipo").value("DUPLO"));
        mvc.perform(get("/quartos/tipo").param("tipo", "INEXISTENTE"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/quartos/disponiveis"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].disponibilidade").value("DISPONIVEL"));
    }

    @Test
    void consultaCombinada() throws Exception {
        mvc.perform(get("/quartos/consulta")
                        .param("tipo", "DUPLO")
                        .param("valorMaximo", "300")
                        .param("disponibilidade", "DISPONIVEL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].numero").value(102));
    }

    @Test
    void calculaPrecoPromocional() throws Exception {
        mvc.perform(get("/quartos/1/preco")
                        .param("dias", "5")
                        .param("tipoTarifa", "PROMOCIONAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valorTotal").value(765.0));
    }
}
