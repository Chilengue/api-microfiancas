// package api.api.controllers;

// package com.microfinancas.controller;

// import com.microfinancas.dto.EmprestimoDTO;
// import com.microfinancas.model.Emprestimo;
// import com.microfinancas.service.EmprestimoService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/emprestimos")
// @RequiredArgsConstructor
// public class EmprestimoController {
    
//     private final EmprestimoService emprestimoService;
    
//     @PostMapping
//     public ResponseEntity<Emprestimo> concederEmprestimo(@RequestBody EmprestimoDTO dto,
//                                                          @RequestHeader("X-Usuario") String usuario) {
//         Emprestimo emprestimo = emprestimoService.concederEmprestimo(dto, usuario);
//         return ResponseEntity.ok(emprestimo);
//     }
    
//     @GetMapping("/cliente/{clienteId}")
//     public ResponseEntity<List<Emprestimo>> listarPorCliente(@PathVariable Long clienteId) {
//         return ResponseEntity.ok(emprestimoService.listarPorCliente(clienteId));
//     }
    
//     @GetMapping("/ativos")
//     public ResponseEntity<List<Emprestimo>> listarAtivos() {
//         return ResponseEntity.ok(emprestimoService.listarAtivos());
//     }
    
//     @GetMapping("/vencidos")
//     public ResponseEntity<List<Emprestimo>> listarVencidos() {
//         return ResponseEntity.ok(emprestimoService.listarVencidos());
//     }
    
//     @PostMapping("/atualizar-atrasados")
//     public ResponseEntity<Void> atualizarAtrasados() {
//         emprestimoService.atualizarEmprestimosAtrasados();
//         return ResponseEntity.ok().build();
//     }
    
//     @GetMapping("/resumo")
//     public ResponseEntity<Object> getResumo() {
//         return ResponseEntity.ok(emprestimoService.getResumoFinanceiro());
//     }
// }
// import com.microfinancas.dto.EmprestimoDTO;
// import com.microfinancas.model.Emprestimo;
// import com.microfinancas.service.EmprestimoService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/emprestimos")
// @RequiredArgsConstructor
// public class EmprestimoController {
    
//     private final Emprestimo