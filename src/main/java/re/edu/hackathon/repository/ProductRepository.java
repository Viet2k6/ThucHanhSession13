package re.edu.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import re.edu.hackathon.entity.Product;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    @Query("select p from Product p where p.isDeleted = false")
    List<Product> findAllActive();

    Optional<Product> findByIdAndIsDeletedFalse(Long id);
}
