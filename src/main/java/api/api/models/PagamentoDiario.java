package api.api.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagamentos_diarios")
@Data
public class PagamentoDiario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "emprestimo_id", nullable = false)
    private Emprestimo emprestimo;
    
    @Column(nullable = false)
    private Integer dia;
    
    @Column(nullable = false)
    private LocalDate dataVencimento;
    
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valorEsperado;
    
    @Column(precision = 15, scale = 2)
    private BigDecimal valorPago = BigDecimal.ZERO;
    
    private Boolean pago = false;
    
    private LocalDate dataPagamento;
    
    @Column(length = 50)
    private String formaPagamento;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}