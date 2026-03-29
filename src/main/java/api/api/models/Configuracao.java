package api.api.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "configuracoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Configuracao {
    
    @Id
    private Long id = 1L;
    
    @Column(name = "tipo_juro_padrao", length = 20)
    private String tipoJuroPadrao = "price";
    
    @Column(name = "taxa_juro_padrao", precision = 5, scale = 2)
    private BigDecimal taxaJuroPadrao = new BigDecimal("4.0");
    
    @Column(name = "iva_percentual", precision = 5, scale = 2)
    private BigDecimal ivaPercentual = new BigDecimal("16.0");
    
    @Column(name = "multa_diaria", precision = 10, scale = 2)
    private BigDecimal multaDiaria = new BigDecimal("50.0");
    
    @Column(name = "limite_maximo_emprestimos")
    private Integer limiteMaximoEmprestimos = 2;
    
    @Column(name = "score_minimo_aprovacao")
    private Integer scoreMinimoAprovacao = 400;
    
    @Column(name = "dias_teste")
    private Integer diasTeste = 60;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}