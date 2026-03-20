package com.tp.inventory_service.service;

import com.tp.inventory_service.dto.CancelReservationRequest;
import com.tp.inventory_service.dto.CreateInventoryRequest;
import com.tp.inventory_service.dto.InventoryResponse;
import com.tp.inventory_service.dto.ReserveRequest;

public interface InventoryService {
    InventoryResponse getStock(Long productId);

    void reserveStock(ReserveRequest reserveRequest);

    void cancelReservation(CancelReservationRequest request);

    void addInventory(CreateInventoryRequest request);
}
