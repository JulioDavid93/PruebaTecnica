package com.banco.clientepersona.controller;

import com.banco.clientepersona.dto.ClienteDTO;
import com.banco.clientepersona.service.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas unitarias del endpoint Clientes.
 */
@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClienteService clienteService;

    @Test
    void getAll_shouldReturnList() throws Exception {
        ClienteDTO dto = ClienteDTO.builder()
                .id(1L)
                .nombre("Jose Lema")
                .clienteId("CLI001")
                .estado(true)
                .build();
        when(clienteService.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Jose Lema"))
                .andExpect(jsonPath("$[0].clienteId").value("CLI001"));
    }

    @Test
    void create_shouldReturn201() throws Exception {
        ClienteDTO request = ClienteDTO.builder()
                .nombre("Jose Lema")
                .identificacion("12345678")
                .clienteId("CLI001")
                .contrasena("1234")
                .estado(true)
                .build();
        ClienteDTO response = ClienteDTO.builder()
                .id(1L)
                .nombre("Jose Lema")
                .clienteId("CLI001")
                .estado(true)
                .build();
        when(clienteService.create(any(ClienteDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Jose Lema"));
    }
}
