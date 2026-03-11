package com.banco.clientepersona;

import com.banco.clientepersona.dto.ClienteDTO;
import com.banco.clientepersona.messaging.ClienteEventPublisher;
import com.banco.clientepersona.repository.ClienteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * F6: Prueba de integración - Cliente CRUD.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ClientePersonaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ClienteRepository clienteRepository;

    @MockBean
    private ClienteEventPublisher clienteEventPublisher;

    @Test
    void integration_createAndGetCliente() throws Exception {
        clienteRepository.deleteAll();

        ClienteDTO dto = ClienteDTO.builder()
                .nombre("Jose Lema")
                .identificacion("12345678")
                .direccion("Otavalo sn y principal")
                .telefono("098254785")
                .clienteId("CLI001")
                .contrasena("1234")
                .estado(true)
                .build();

        mockMvc.perform(post("/api/clientes")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Jose Lema"))
                .andExpect(jsonPath("$.clienteId").value("CLI001"));

        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Jose Lema"));
    }
}
