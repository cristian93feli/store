package com.softlond.store.repository.contracts;

import com.softlond.store.entities.DetailSale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDetailSaleRepository extends JpaRepository<DetailSale , Long> {
}
