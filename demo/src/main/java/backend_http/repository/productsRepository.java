package backend_http.repository;

import backend_http.model.products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface productsRepository extends JpaRepository<products, Long> {
/*
    @Query(value = "SELECT * FROM products", nativeQuery = true;)
    products findAllProducts();
*/

    public List<products> findAll();
}
