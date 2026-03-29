// package api.api.repository;

// public class PagamentoRepository {
    
// }
// package com.microfinancas.repository;

// import com.microfinancas.model.Pagamento;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

// import java.math.BigDecimal;
// import java.time.LocalDate;
// import java.util.List;
// import java.util.Map;

// @Repository
// public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    
//     List<Pagamento> findByEmprestimoId(Long emprestimoId);
    
//     List<Pagamento> findByDataBetween(LocalDate inicio, LocalDate fim);
    
//     @Query("SELECT SUM(p.getTotal()) FROM Pagamento p WHERE p.data BETWEEN :inicio AND :fim")
//     BigDecimal getTotalPagamentosPeriodo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);
    
//     @Query("SELECT p.forma, SUM(p.getTotal()) FROM Pagamento p GROUP BY p.forma")
//     List<Object[]> getPagamentosPorForma();
    
//     @Query("SELECT FUNCTION('DATE_TRUNC', 'month', p.data) as mes, SUM(p.getTotal()) FROM Pagamento p GROUP BY mes ORDER BY mes")
//     List<Object[]> getPagamentosMensais();
// }