package com.audifarma.microservicio_cliente.infrastructure.adapter.in.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.audifarma.microservicio_cliente.application.service.ClienteService;
import com.audifarma.microservicio_cliente.domain.model.Cliente;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ClienteService clienteService;

    @Test
    void crearCliente_DebeRetornarOk() throws Exception {
        Cliente cliente = new Cliente(null, "1010", "CC", "Juan", "Perez", 30, true, new ArrayList<>());

        when(clienteService.crearCliente(cliente)).thenReturn(cliente);

        mockMvc.perform(post("/api/v1/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numeroDocumento").value("1010"));
    }

    @Test
    void listarClientes_DebeRetornarLista() throws Exception {
        List<Cliente> clientes = List.of(new Cliente(null, "1010", "CC", "Juan", "Perez", 30, true, new ArrayList<>()));
        when(clienteService.listarTodos()).thenReturn(clientes);

        mockMvc.perform(get("/api/v1/clientes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void obtenerCliente_DebeRetornarOk() throws Exception {
        Cliente cliente = new Cliente(1L, "1010", "CC", "Juan", "Perez", 30, true, new ArrayList<>());

        when(clienteService.obtenerPorId(1L)).thenReturn(Optional.of(cliente));

        mockMvc.perform(get("/api/v1/clientes/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    void obtenerCliente_CuandoNoExiste_DebeRetornarNotFound() throws Exception {
        when(clienteService.obtenerPorId(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/clientes/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarCliente_DebeRetornarOk() throws Exception {
        Cliente cliente = new Cliente(1L, "1010", "CC", "Pedro", "Gomez", 25, false, new ArrayList<>());

        when(clienteService.actualizarCliente(1L, cliente)).thenReturn(cliente);

        mockMvc.perform(put("/api/v1/clientes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isOk());
    }

    @Test
    void eliminarCliente_DebeRetornarNoContent() throws Exception {
        mockMvc.perform(delete("/api/v1/clientes/1"))
                .andExpect(status().isNoContent());
    }
}