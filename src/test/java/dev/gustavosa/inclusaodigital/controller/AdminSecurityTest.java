package dev.gustavosa.inclusaodigital.controller;

import dev.gustavosa.inclusaodigital.config.SecurityConfig;
import dev.gustavosa.inclusaodigital.dto.DashboardStats;
import dev.gustavosa.inclusaodigital.service.DashboardService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(SecurityConfig.class)
@WebMvcTest({DashboardController.class, LoginController.class, HomeController.class})
class AdminSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DashboardService dashboardService;

    @ParameterizedTest
    @ValueSource(strings = {"/admin/dashboard", "/admin/participantes/1", "/admin/participantes/exportar"})
    void devePedirLoginEmTodoOPainel(String url) throws Exception {
        mockMvc.perform(get(url))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/admin/entrar"));
        verifyNoInteractions(dashboardService);
    }

    @Test
    void deveMostrarOPainelParaOFacilitador() throws Exception {
        when(dashboardService.getStats()).thenReturn(new DashboardStats(0, 0, 0));
        when(dashboardService.listParticipantSummaries()).thenReturn(List.of());
        mockMvc.perform(get("/admin/dashboard").with(user("facilitador"))).andExpect(status().isOk());
    }

    @Test
    void deveEntrarSoComASenhaCerta() throws Exception {
        mockMvc.perform(formLogin("/admin/entrar").user("facilitador").password("oficina-local"))
                .andExpect(authenticated())
                .andExpect(redirectedUrl("/admin/dashboard"));
        mockMvc.perform(formLogin("/admin/entrar").user("facilitador").password("errada"))
                .andExpect(unauthenticated())
                .andExpect(redirectedUrl("/admin/entrar?erro"));
    }

    @Test
    void deveRecusarEnvioSemTokenCsrf() throws Exception {
        mockMvc.perform(post("/oficina/cadastro")).andExpect(status().isForbidden());
    }

    @Test
    void deveManterOInicioAbertoComLinksSobOPrefixo() throws Exception {
        mockMvc.perform(get("/uninter/atvext2-inclusao-digital/").contextPath("/uninter/atvext2-inclusao-digital"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("href=\"/uninter/atvext2-inclusao-digital/oficina/cadastro\"")));
    }
}
