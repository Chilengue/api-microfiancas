// package api.api.repository;

// import com.microfinancas.model.Emprestimo;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Modifying;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;
// import org.springframework.transaction.annotation.Transactional;

// import java.math.BigDecimal;
// import java.time.LocalDate;
// import java.util.List;

// @Repository
// public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    
//     List<Emprestimo> findByClienteId(Long clienteId);
    
//     List<Emprestimo> findByEstado(String estado);
    
//     @Query("SELECT e FROM Emprestimo e WHERE e.restantes > 0 AND e.proxVenc <= :data")
//     List<Emprestimo> findEmprestimosVencidos(@Param("data") LocalDate data);
    
//     @Query("SELECT e FROM Emprestimo e WHERE e.restantes > 0 AND e.proxVenc BETWEEN :inicio AND :fim")
//     List<Emprestimo> findEmprestimosAVencer(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);
    
//     @Query("SELECT SUM(e.valor) FROM Emprestimo e WHERE e.estado = 'regular'")
//     BigDecimal getTotalCarteiraAtiva();
    
//     @Query("SELECT SUM(e.valor - COALESCE(SUM(p.valor), 0)) FROM Emprestimo e LEFT JOIN e.pagamentos p WHERE e.restantes > 0 GROUP BY e.id")
//     BigDecimal getTotalEmRisco();
    
//     @Modifying
//     @Transactional
//     @Query("UPDATE Emprestimo e SET e.estado = 'atrasado' WHERE e.restantes > 0 AND e.proxVenc < CURRENT_DATE")
//     void atualizarEmprestimosAtrasados();
// }