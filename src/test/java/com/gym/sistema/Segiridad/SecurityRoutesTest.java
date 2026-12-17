package com.gym.sistema.Segiridad;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "jwt.secret=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=")
@AutoConfigureMockMvc
class SecurityRoutesTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void protectedRouteWithoutTokenReturnsAuthenticationMessage() throws Exception {
        mockMvc.perform(get("/api/cliente"))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.message").value("Falta de autenticación"));
    }

    @Test
    void regularUserCanReadCatalogButCannotAccessOrMutateAdminRoutes() throws Exception {
        mockMvc.perform(get("/api/plan")
                .with(user("member").authorities(() -> "ROL_USER")))
            .andExpect(status().isOk());

        mockMvc.perform(get("/api/servicio")
                .with(user("member").authorities(() -> "ROL_USER")))
            .andExpect(status().isOk());

        mockMvc.perform(get("/api/cliente")
                .with(user("member").authorities(() -> "ROL_USER")))
            .andExpect(status().isForbidden());

        mockMvc.perform(post("/api/cliente")
                .with(user("member").authorities(() -> "ROL_USER"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
            .andExpect(status().isForbidden());

        mockMvc.perform(post("/api/plan")
                .with(user("member").authorities(() -> "ROL_USER"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
            .andExpect(status().isForbidden());

        mockMvc.perform(post("/api/servicio")
                .with(user("member").authorities(() -> "ROL_USER"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
            .andExpect(status().isForbidden());

        mockMvc.perform(delete("/api/servicio/1")
                .with(user("member").authorities(() -> "ROL_USER")))
            .andExpect(status().isForbidden());
    }
}
