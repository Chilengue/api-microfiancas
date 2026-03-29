// package api.api.service;



// import com.microfinancas.dto.EmprestimoDTO;
// import com.microfinancas.exception.BusinessException;
// import com.microfinancas.model.*;
// import com.microfinancas.repository.ClienteRepository;
// import com.microfinancas.repository.EmprestimoRepository;
// import com.microfinancas.repository.HistoricoClienteRepository;
// import com.microfinancas.util.CalculadoraFinanceira;
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.math.BigDecimal;
// import java.math.RoundingMode;
// import java.time.LocalDate;
// import java.util.ArrayList;
// import java.util.List;

// @Service
// @RequiredArgsConstructor
// public class EmprestimoService {
    
//     private final EmprestimoRepository emprestimoRepository;
//     private final ClienteRepository clienteRepository;
//     private final HistoricoClienteRepository historicoRepository;
//     private final CalculadoraFinanceira calculadora;
    
//     private static final int MAX_EMPRESTIMOS_ATIVOS = 2;
    
//     @Transactional
//     public Emprestimo concederEmprestimo(EmprestimoDTO dto, String usuario) {
//         Cliente cliente = clienteRepository.findById(dto.getClienteId())
//             .orElseThrow(() -> new BusinessException("Cliente não encontrado"));
        
//         // Verificar limite de empréstimos ativos
//         long emprestimosAtivos = cliente.getEmprestimos().stream()
//             .filter(e -> e.getRestantes() > 0)
//             .count();
        
//         if (emprestimosAtivos >= MAX_EMPRESTIMOS_ATIVOS) {
//             throw new BusinessException("Cliente já possui " + emprestimosAtivos + 
//                                         " empréstimos ativos. Limite máximo é 2.");
//         }
        
//         // Verificar score de crédito
//         if (cliente.getScoreCredito() < 400) {
//             throw new BusinessException("Cliente com score de crédito baixo (" + 
//                                         cliente.getScoreCredito() + "). Empréstimo não aprovado.");
//         }
        
//         // Criar empréstimo
//         Emprestimo emprestimo = new Emprestimo();
//         emprestimo.setCliente(cliente);
//         emprestimo.setValor(dto.getValor());
//         emprestimo.setParcelas(dto.getParcelas());
//         emprestimo.setRestantes(dto.getParcelas());
//         emprestimo.setTaxaJuro(dto.getTaxaJuro());
//         emprestimo.setTipoJuros(dto.getTipoJuros());
//         emprestimo.setTipoEmprestimo(dto.getTipoEmprestimo());
//         emprestimo.setIvaPercentual(dto.getIvaPercentual());
//         emprestimo.setMultaDiaria(dto.getMultaDiaria());
//         emprestimo.setDataInicio(LocalDate.now());
        
//         // Definir data do primeiro vencimento
//         if ("diario".equals(dto.getTipoEmprestimo())) {
//             emprestimo.setProxVenc(LocalDate.now().plusDays(1));
//             emprestimo.setPeriodicidade("diario");
//         } else {
//             emprestimo.setProxVenc(LocalDate.now().plusMonths(1));
//             emprestimo.setPeriodicidade("mensal");
//         }
        
//         // Calcular valor da parcela
//         BigDecimal valorParcela = calculadora.calcularValorParcela(
//             dto.getValor(), dto.getTaxaJuro(), dto.getParcelas(), 
//             dto.getTipoJuros(), dto.getTipoEmprestimo()
//         );
//         emprestimo.setValorParcela(valorParcela);
        
//         // Para empréstimos diários, gerar calendário de pagamentos
//         if ("diario".equals(dto.getTipoEmprestimo())) {
//             gerarPagamentosDiarios(emprestimo);
//         }
        
//         Emprestimo saved = emprestimoRepository.save(emprestimo);
        
//         // Atualizar crédito do cliente
//         cliente.setCreditoTotal(cliente.getCreditoTotal().add(dto.getValor()));
//         cliente.recalcularSaldoDevedor();
//         cliente.atualizarStatus();
//         clienteRepository.save(cliente);
        
//         // Registrar histórico
//         registrarHistorico(cliente, "EMPRESTIMO", 
//             String.format("Empréstimo concedido no valor de %s", dto.getValor()),
//             null, null, usuario, dto.getValor());
        
//         return saved;
//     }
    
//     private void gerarPagamentosDiarios(Emprestimo emprestimo) {
//         List<PagamentoDiario> pagamentos = new ArrayList<>();
//         BigDecimal valorDiario = emprestimo.getValorParcela();
        
//         for (int i = 1; i <= emprestimo.getParcelas(); i++) {
//             PagamentoDiario pagamento = new PagamentoDiario();
//             pagamento.setEmprestimo(emprestimo);
//             pagamento.setDia(i);
//             pagamento.setDataVencimento(emprestimo.getDataInicio().plusDays(i));
//             pagamento.setValorEsperado(valorDiario);
//             pagamentos.add(pagamento);
//         }
        
//         emprestimo.setPagamentosDiarios(pagamentos);
//     }
    
//     @Transactional
//     public void atualizarEmprestimosAtrasados() {
//         emprestimoRepository.atualizarEmprestimosAtrasados();
        
//         // Atualizar status dos clientes inadimplentes
//         List<Emprestimo> atrasados = emprestimoRepository.findEmprestimosVencidos(LocalDate.now());
//         for (Emprestimo emp : atrasados) {
//             Cliente cliente = emp.getCliente();
//             if (!"inadimplente".equals(cliente.getStatus())) {
//                 cliente.setStatus("inadimplente");
//                 clienteRepository.save(cliente);
                
//                 registrarHistorico(cliente, "ATUALIZACAO", 
//                     "Cliente marcado como inadimplente devido a empréstimo atrasado",
//                     "ativo", "inadimplente", "SISTEMA", emp.getValor());
//             }
//         }
//     }
    
//     private void registrarHistorico(Cliente cliente, String acao, String descricao,
//                                     String statusAnterior, String statusNovo, 
//                                     String usuario, BigDecimal valor) {
//         HistoricoCliente historico = new HistoricoCliente();
//         historico.setCliente(cliente);
//         historico.setAcao(acao);
//         historico.setDescricao(descricao);
//         historico.setStatusAnterior(statusAnterior);
//         historico.setStatusNovo(statusNovo);
//         historico.setRealizadoPor(usuario);
//         historico.setValorEnvolvido(valor);
        
//         historicoRepository.save(historico);
//     }
// }