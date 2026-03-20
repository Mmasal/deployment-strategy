package com.tp.inventory_service.repository;

import com.tp.inventory_service.entity.Inventory;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory,Long> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Inventory findByProductId(Long productId);

}
