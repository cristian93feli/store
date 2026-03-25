package com.softlond.store.repository.contracts;

import com.softlond.store.entities.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface ISaleRepository extends JpaRepository<Sale, Long> {

   @Query(value = "SELECT s.id id_venta,  c.nombre nombre_cliente, c.documento, s.fecha_venta,\n" +
           "s.total_venta " +
            "FROM  sale AS s " +
            "INNER JOIN client AS c ON s.client_id = c.id " +
            " WHERE s.fecha_venta between :fecha_inicial and :fecha_final", nativeQuery = true)
    public List<Map<String, Object>> SaleForDate(@Param("fecha_inicial") Date fecha_inicial,
                                            @Param("fecha_final") Date fecha_final);



    @Query(value = "SELECT s.id id_venta,  c.nombre nombre_cliente, c.documento, s.fecha_venta,\n" +
            "s.total_venta " +
            "FROM  sale AS s " +
            "INNER JOIN client AS c ON s.client_id = c.id " +
            " WHERE c.nombre = :nombre ", nativeQuery = true)
    public List<Map<String, Object>> saleForName(@Param("nombre") String nombre);


    @Query(value = "SELECT s.id id_venta,  c.nombre nombre_cliente, c.documento, s.fecha_venta,\n" +
            "s.total_venta " +
            "FROM  sale AS s " +
            "INNER JOIN client AS c ON s.client_id = c.id " +
            " WHERE c.nombre = :nombre  AND " +
            "s.fecha_venta between :fecha_inicial and :fecha_final", nativeQuery = true)
    public List<Map<String, Object>>  saleForDateAndName(@Param("nombre") String nombre,
                                                   @Param("fecha_inicial") Date fecha_inicial,
                                                   @Param("fecha_final") Date fecha_final);

    @Query(value = "SELECT *\n" +
            "\tFROM sale\n" +
            "\tWHERE fecha_venta >= current_date - interval '30 days' AND fecha_venta <= current_date\n" +
            "\tAND total_venta > 1000000", nativeQuery = true)
    public List<Sale> saleLoyalClient();
}
