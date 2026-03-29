package api.api.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ativacao_sistema")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtivacaoSistema {
    
    @Id
    private Long id = 1L;
    
    @Column(name = "chave_utilizada", length = 50)
    private String chaveUtilizada;
    
    @Column(name = "data_ativacao")
    private LocalDate dataAtivacao;
    
    @Column(name = "data_expiracao")
    private LocalDate dataExpiracao;
    
    @Column(name = "dias_restantes")
    private Integer diasRestantes;
    
    private Boolean ativo = false;
    
    @Column(name = "ativacao_permanente")
    private Boolean ativacaoPermanente = false;
    
    @Column(name = "data_primeira_execucao")
    private LocalDate dataPrimeiraExecucao;
    
    @Column(name = "ultima_verificacao")
    @UpdateTimestamp
    private LocalDateTime ultimaVerificacao;
    
    // Métodos de negócio
    public void ativar(String chave, boolean permanente) {
        this.chaveUtilizada = chave;
        this.dataAtivacao = LocalDate.now();
        this.ativo = true;
        this.ativacaoPermanente = permanente;
        
        if (!permanente) {
            this.dataExpiracao = LocalDate.now().plusDays(365);
        }
    }
    
    public void ativarTemporariamente(int dias) {
        this.ativo = true;
        this.ativacaoPermanente = false;
        this.dataExpiracao = LocalDate.now().plusDays(dias);
    }
    
    public boolean isAtivo() {
        if (this.ativacaoPermanente) {
            return true;
        }
        
        if (this.dataExpiracao == null) {
            return this.ativo;
        }
        
        return this.ativo && this.dataExpiracao.isAfter(LocalDate.now());
    }
    
    public int getDiasRestantes() {
        if (this.ativacaoPermanente) {
            return 9999;
        }
        
        if (this.dataExpiracao == null) {
            return 0;
        }
        
        long dias = LocalDate.now().until(this.dataExpiracao).getDays();
        return (int) Math.max(0, dias);
    }
    
    public void iniciarPeriodoTeste() {
        this.dataPrimeiraExecucao = LocalDate.now();
        this.ativo = true;
        this.ativacaoPermanente = false;
    }
    
    public boolean isPeriodoTesteAtivo() {
        if (this.dataPrimeiraExecucao == null) {
            return true;
        }
        
        long diasUsados = LocalDate.now().toEpochDay() - this.dataPrimeiraExecucao.toEpochDay();
        return diasUsados < 60;
    }
    
    public int getDiasTesteRestantes() {
        if (this.dataPrimeiraExecucao == null) {
            return 60;
        }
        
        long diasUsados = LocalDate.now().toEpochDay() - this.dataPrimeiraExecucao.toEpochDay();
        return (int) Math.max(0, 60 - diasUsados);
    }
}