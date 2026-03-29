// package api.api.repository;


// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;



// import java.util.List;
// import java.util.Optional;

// import api.api.models.Cliente;

// @Repository
// public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
//     Optional<Cliente> findByNuit(String nuit);
    
//     List<Cliente> findByStatus(String status);
    
//     List<Cliente> findByStatusIn(List<String> status);
    
//     @Query("SELECT c FROM Cliente c WHERE c.status = 'inadimplente' ORDER BY c.saldoDevedor DESC")
//     List<Cliente> findInadimplentesOrderByDivida();
    
//     @Query("SELECT c FROM Cliente c WHERE c.ativo = true AND c.status = 'ativo'")
//     List<Cliente> findClientesAtivos();
    
//     @Query("SELECT COUNT(c) FROM Cliente c WHERE c.status = :status")
//     Long countByStatus(@Param("status") String status);
    
//     @Query("SELECT AVG(c.scoreCredito) FROM Cliente c WHERE c.ativo = true")
//     Double getMediaScoreCredito();
// }