package com.banco.clientepersona.domain.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * F5: Prueba unitaria para la entidad de dominio Cliente.
 */
class ClienteTest {

    @Test
    void shouldCreateClienteWithAllFields() {
        Cliente cliente = Cliente.builder()
                .id(1L)
                .nombre("Jose Lema")
                .genero("M")
                .edad(35)
                .identificacion("12345678")
                .direccion("Otavalo sn y principal")
                .telefono("098254785")
                .clienteId("CLI001")
                .contrasena("1234")
                .estado(true)
                .build();

        assertNotNull(cliente);
        assertEquals(1L, cliente.getId());
        assertEquals("Jose Lema", cliente.getNombre());
        assertEquals("CLI001", cliente.getClienteId());
        assertEquals("1234", cliente.getContrasena());
        assertTrue(cliente.getEstado());
    }

    @Test
    void shouldCreateClienteWithConstructor() {
        Cliente cliente = new Cliente(
                "Marianela Montalvo", "F", 30, "87654321",
                "Amazonas y NNUU", "097548965",
                "CLI002", "5678", true
        );

        assertEquals("Marianela Montalvo", cliente.getNombre());
        assertEquals("CLI002", cliente.getClienteId());
        assertTrue(cliente.getEstado());
    }
}
