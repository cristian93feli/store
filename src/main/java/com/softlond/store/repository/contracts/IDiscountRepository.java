package com.softlond.store.repository.contracts;

import com.softlond.store.entities.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

public interface IDiscountRepository extends JpaRepository<Discount , Long> {
    @Query(value = "SELECT valor\n" +
            "from discount\n" +
           "where nombre = :nombre ", nativeQuery = true)
    public  Object DiscountByName(@Param("nombre") String nombre);
}
