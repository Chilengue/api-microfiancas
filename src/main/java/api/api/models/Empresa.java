package api.api.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "empresa")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {
    
    @Id
    private Long id = 1L;
    
    @Column(nullable = false, length = 200)
    private String nome;
    
    @Column(length = 200)
    private String local;
    
    @Column(length = 50)
    private String telefone;
    
    @Column(length = 100)
    private String email;
    
    @Column(length = 50)
    private String nuit;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Métodos de negócio
    public boolean isConfigurada() {
        return this.nome != null && 
               !this.nome.equals("MicroFinanças Moçambique") &&
               this.telefone != null && 
               !this.telefone.equals("+258 84 000 0000");
    }
}