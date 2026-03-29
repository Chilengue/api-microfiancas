// package api.api.service;


// import com.microfinancas.dto.ClienteDTO;
// import com.microfinancas.exception.BusinessException;
// import com.microfinancas.model.Cliente;
// import com.microfinancas.model.HistoricoCliente;
// import com.microfinancas.repository.ClienteRepository;
// import com.microfinancas.repository.HistoricoClienteRepository;
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.math.BigDecimal;
// import java.time.LocalDate;
// import java.util.List;
// import java.util.regex.Pattern;

// @Service
// @RequiredArgsConstructor
// public class ClienteService {
    
//     private final ClienteRepository clienteRepository;
//     private final HistoricoClienteRepository historicoRepository;
    
//     private static final Pattern TELEFONE_PATTERN = Pattern.compile("^[0-9]{9,15}$");
//     private static final Pattern NUIT_PATTERN = Pattern.compile("^[0-9]{6,12}$");
    
//     @Transactional
//     public Cliente cadastrarCliente(ClienteDTO dto, String usuario) {
//         // Validações
//         if (dto.getNome() == null || dto.getNome().length() < 10) {
//             throw new BusinessException("Nome deve ter no mínimo 10 caracteres");
//         }
        
//         if (dto.getTelefone() != null && !TELEFONE_PATTERN.matcher(dto.getTelefone()).matches()) {
//             throw new BusinessException("Telefone inválido");
//         }
        
//         if (dto.getNuit() != null && !NUIT_PATTERN.matcher(dto.getNuit()).matches()) {
//             throw new BusinessException("NUIT inválido");
//         }
        
//         // Verificar duplicidade
//         if (dto.getNuit() != null && clienteRepository.findByNuit(dto.getNuit()).isPresent()) {
//             throw new BusinessException("Já existe um cliente com este NUIT");
//         }
        
//         // Criar cliente
//         Cliente cliente = new Cliente();
//         cliente.setNome(dto.getNome());
//         cliente.setNuit(dto.getNuit());
//         cliente.setTelefone(dto.getTelefone());
//         cliente.setEmail(dto.getEmail());
//         cliente.setEndereco(dto.getEndereco());
//         cliente.setDataNascimento(dto.getDataNascimento());
//         cliente.setGenero(dto.getGenero());
//         cliente.setStatus("inativo");
//         cliente.setAtivo(true);
//         cliente.setScoreCredito(calcularScoreInicial());
        
//         Cliente saved = clienteRepository.save(cliente);
        
//         // Registrar histórico
//         registrarHistorico(saved, "CADASTRO", "Cliente cadastrado no sistema", null, "inativo", usuario);
        
//         return saved;
//     }
    
//     @Transactional
//     public Cliente atualizarStatusCliente(Long clienteId, String novoStatus, String usuario) {
//         Cliente cliente = clienteRepository.findById(clienteId)
//             .orElseThrow(() -> new BusinessException("Cliente não encontrado"));
        
//         String statusAntigo = cliente.getStatus();
//         cliente.setStatus(novoStatus);
        
//         Cliente updated = clienteRepository.save(cliente);
        
//         registrarHistorico(updated, "ATUALIZACAO", 
//             String.format("Status alterado de %s para %s", statusAntigo, novoStatus),
//             statusAntigo, novoStatus, usuario);
        
//         return updated;
//     }
    
//     @Transactional
//     public void atualizarScoreCredito(Long clienteId) {
//         Cliente cliente = clienteRepository.findById(clienteId)
//             .orElseThrow(() -> new BusinessException("Cliente não encontrado"));
        
//         // Calcular score baseado no histórico
//         int score = calcularScore(cliente);
//         cliente.setScoreCredito(score);
//         clienteRepository.save(cliente);
//     }
    
//     private int calcularScoreInicial() {
//         return 500; // Score inicial
//     }
    
//     private int calcularScore(Cliente cliente) {
//         int score = 500;
        
//         // Histórico de pagamentos
//         long totalEmprestimos = cliente.getEmprestimos().size();
//         if (totalEmprestimos > 0) {
//             long pagamentosEmDia = cliente.getEmprestimos().stream()
//                 .filter(e -> e.getEstado().equals("liquidado"))
//                 .count();
            
//             if (pagamentosEmDia > 0) {
//                 score += (pagamentosEmDia * 50);
//             }
//         }
        
//         // Limitar score máximo
//         return Math.min(score, 1000);
//     }
    
//     private void registrarHistorico(Cliente cliente, String acao, String descricao, 
//                                     String statusAnterior, String statusNovo, String usuario) {
//         HistoricoCliente historico = new HistoricoCliente();
//         historico.setCliente(cliente);
//         historico.setAcao(acao);
//         historico.setDescricao(descricao);
//         historico.setStatusAnterior(statusAnterior);
//         historico.setStatusNovo(statusNovo);
//         historico.setRealizadoPor(usuario);
        
//         historicoRepository.save(historico);
//     }
    
//     public List<Cliente> listarClientesRisco() {
//         return clienteRepository.findInadimplentesOrderByDivida();
//     }
    
//     public List<Cliente> listarClientesAtivos() {
//         return clienteRepository.findClientesAtivos();
//     }
// }