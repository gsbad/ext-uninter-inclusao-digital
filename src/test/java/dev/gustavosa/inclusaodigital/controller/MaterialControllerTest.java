package dev.gustavosa.inclusaodigital.controller;

import dev.gustavosa.inclusaodigital.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@Import(SecurityConfig.class)
@WebMvcTest(MaterialController.class)
class MaterialControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveExibirListaDeTemas() throws Exception {
        mockMvc.perform(get("/oficina/materiais").sessionAttr("participantId", 1L))
                .andExpect(status().isOk())
                .andExpect(view().name("oficina/materiais/index"));
    }

    @Test
    void deveExibirArtigoParaTemaValido() throws Exception {
        mockMvc.perform(get("/oficina/materiais/pix").sessionAttr("participantId", 1L))
                .andExpect(status().isOk())
                .andExpect(view().name("oficina/materiais/artigo"));
    }

    @Test
    void deveRedirecionarParaListaQuandoTemaNaoExiste() throws Exception {
        mockMvc.perform(get("/oficina/materiais/tema-inexistente").sessionAttr("participantId", 1L))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/oficina/materiais"));
    }

    @Test
    void cadaTemaDeveTerImagem() {
        for (MaterialTopic topic : MaterialTopic.values()) {
            String path = "/static/img/bene/" + topic.getSlug() + ".webp";
            assertThat(getClass().getResource(path)).as(path).isNotNull();
        }
    }
}
