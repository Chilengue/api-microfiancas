package api.api.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "emprestimos")
public class Emprestimo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    
    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;
    
    @Column(name = "parcelas", nullable = false)
    private Integer parcelas;
    
    @Column(name = "restantes", nullable = false)
    private Integer restantes;
    
    @Column(name = "valor_parcela", precision = 15, scale = 2)
    private BigDecimal valorParcela;
    
    @Column(name = "prox_venc", nullable = false)
    private LocalDate proxVenc;
    
    @Column(name = "estado", length = 20)
    private String estado;
    
    @Column(name = "tipo_emprestimo", length = 20)
    private String tipoEmprestimo;
    
    @Column(name = "taxa_juro", precision = 5, scale = 2)
    private BigDecimal taxaJuro;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "tipo_juros", length = 20)
    private String tipoJuros;
    
    @Column(name = "inv_percentual", precision = 5, scale = 2)
    private BigDecimal invPercentual;
    
    @Column(name = "multa_diaria", precision = 10, scale = 2)
    private BigDecimal multaDiaria;
    
    @Column(name = "multa", precision = 15, scale = 2)
    private BigDecimal multa;
    
    @Column(name = "forma", length = 20)
    private String forma;
    
    @Column(name = "periodo_digite", length = 20)
    private String periodoDigite;
    
    @Column(name = "tipo_empresario", length = 50)
    private String tipoEmpresario;
    
    @Column(name = "data")
    private LocalDate data;
    
    @Column(name = "referencia", length = 100)
    private String referencia;
    
    @OneToMany(mappedBy = "emprestimo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Pagamento> pagamentos;
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    
    public Integer getParcelas() { return parcelas; }
    public void setParcelas(Integer parcelas) { this.parcelas = parcelas; }
    
    public Integer getRestantes() { return restantes; }
    public void setRestantes(Integer restantes) { this.restantes = restantes; }
    
    public BigDecimal getValorParcela() { return valorParcela; }
    public void setValorParcela(BigDecimal valorParcela) { this.valorParcela = valorParcela; }
    
    public LocalDate getProxVenc() { return proxVenc; }
    public void setProxVenc(LocalDate proxVenc) { this.proxVenc = proxVenc; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getTipoEmprestimo() { return tipoEmprestimo; }
    public void setTipoEmprestimo(String tipoEmprestimo) { this.tipoEmprestimo = tipoEmprestimo; }
    
    public BigDecimal getTaxaJuro() { return taxaJuro; }
    public void setTaxaJuro(BigDecimal taxaJuro) { this.taxaJuro = taxaJuro; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public String getTipoJuros() { return tipoJuros; }
    public void setTipoJuros(String tipoJuros) { this.tipoJuros = tipoJuros; }
    
    public BigDecimal getInvPercentual() { return invPercentual; }
    public void setInvPercentual(BigDecimal invPercentual) { this.invPercentual = invPercentual; }
    
    public BigDecimal getMultaDiaria() { return multaDiaria; }
    public void setMultaDiaria(BigDecimal multaDiaria) { this.multaDiaria = multaDiaria; }
    
    public BigDecimal getMulta() { return multa; }
    public void setMulta(BigDecimal multa) { this.multa = multa; }
    
    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }
    
    public String getPeriodoDigite() { return periodoDigite; }
    public void setPeriodoDigite(String periodoDigite) { this.periodoDigite = periodoDigite; }
    
    public String getTipoEmpresario() { return tipoEmpresario; }
    public void setTipoEmpresario(String tipoEmpresario) { this.tipoEmpresario = tipoEmpresario; }
    
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    
    public String getReferencia() { return referencia; }
    public void setReferencia(String referencia) { this.referencia = referencia; }
    
    public List<Pagamento> getPagamentos() { return pagamentos; }
    public void setPagamentos(List<Pagamento> pagamentos) { this.pagamentos = pagamentos; }
}