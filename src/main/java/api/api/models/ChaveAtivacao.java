package api.api.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "chaves_ativacao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChaveAtivacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, length = 50)
    private String chave;
    
    @Column(name = "dias_validade")
    private Integer diasValidade = 30;
    
    private Boolean usado = false;
    
    @Column(name = "cliente_uso", length = 200)
    private String clienteUso;
    
    @Column(name = "data_ativacao")
    private LocalDate dataAtivacao;
    
    @Column(name = "data_expiracao")
    private LocalDate dataExpiracao;
    
    @Column(name = "data_criacao", updatable = false)
    @CreationTimestamp
    private LocalDateTime dataCriacao;
    
    @Column(name = "criado_por", length = 100)
    private String criadoPor;
    
    // Métodos de negócio
    public void ativar(String cliente) {
        this.usado = true;
        this.clienteUso = cliente;
        this.dataAtivacao = LocalDate.now();
        this.dataExpiracao = LocalDate.now().plusDays(this.diasValidade);
    }
    
    public boolean isValida() {
        return !this.usado && 
               (this.dataExpiracao == null || this.dataExpiracao.isAfter(LocalDate.now()));
    }
    
    public boolean isExpirada() {
        return this.dataExpiracao != null && this.dataExpiracao.isBefore(LocalDate.now());
    }
}