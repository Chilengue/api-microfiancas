package api.api.models;



import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "historico_clientes")
@Data
public class HistoricoCliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    
    @Column(length = 50)
    private String acao; // CADASTRO, EMPRESTIMO, PAGAMENTO, ATUALIZACAO, BLOQUEIO
    
    @Column(columnDefinition = "TEXT")
    private String descricao;
    
    @Column(name = "valor_envolvido", precision = 15, scale = 2)
    private BigDecimal valorEnvolvido;
    
    @Column(name = "status_anterior", length = 20)
    private String statusAnterior;
    
    @Column(name = "status_novo", length = 20)
    private String statusNovo;
    
    @Column(name = "realizado_por", length = 100)
    private String realizadoPor;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}