// package api.api.controllers;

// package com.microfinancas.controller;

// import com.microfinancas.dto.ClienteDTO;
// import com.microfinancas.model.Cliente;
// import com.microfinancas.service.ClienteService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/clientes")
// @RequiredArgsConstructor
// public class ClienteController {
    
//     private final ClienteService clienteService;
    
//     @PostMapping
//     public ResponseEntity<Cliente> criarCliente(@RequestBody ClienteDTO dto, 
//                                                 @RequestHeader("X-Usuario") String usuario) {
//         Cliente cliente = clienteService.cadastrarCliente(dto, usuario);
//         return ResponseEntity.ok(cliente);
//     }
    
//     @GetMapping
//     public ResponseEntity<List<Cliente>> listarTodos() {
//         return ResponseEntity.ok(clienteService.listarTodos());
//     }
    
//     @GetMapping("/ativos")
//     public ResponseEntity<List<Cliente>> listarAtivos() {
//         return ResponseEntity.ok(clienteService.listarClientesAtivos());
//     }
    
//     @GetMapping("/risco")
//     public ResponseEntity<List<Cliente>> listarRisco() {
//         return ResponseEntity.ok(clienteService.listarClientesRisco());
//     }
    
//     @GetMapping("/{id}")
//     public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
//         return ResponseEntity.ok(clienteService.buscarPorId(id));
//     }
    
//     @PutMapping("/{id}/status")
//     public ResponseEntity<Cliente> atualizarStatus(@PathVariable Long id, 
//                                                    @RequestParam String status,
//                                                    @RequestHeader("X-Usuario") String usuario) {
//         Cliente cliente = clienteService.atualizarStatusCliente(id, status, usuario);
//         return ResponseEntity.ok(cliente);
//     }
    
//     @GetMapping("/estatisticas")
//     public ResponseEntity<Object> getEstatisticas() {
//         return ResponseEntity.ok(clienteService.getEstatisticas());
//     }
// }