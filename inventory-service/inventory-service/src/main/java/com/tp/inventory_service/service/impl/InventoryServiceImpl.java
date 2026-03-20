package com.tp.inventory_service.service.impl;

import com.tp.inventory_service.constants.AppConstants;
import com.tp.inventory_service.dto.CancelReservationRequest;
import com.tp.inventory_service.dto.CreateInventoryRequest;
import com.tp.inventory_service.dto.InventoryResponse;
import com.tp.inventory_service.dto.ReserveRequest;
import com.tp.inventory_service.entity.Inventory;
import com.tp.inventory_service.exception.StockNotAvailableException;
import com.tp.inventory_service.mapper.InventoryMapper;
import com.tp.inventory_service.repository.InventoryRepository;
import com.tp.inventory_service.service.InventoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    @Override
    @Transactional
    public InventoryResponse getStock(Long productId) {
        Inventory inventory = inventoryRepository.findByProductId(productId);

        if (inventory == null) {
            throw new StockNotAvailableException(AppConstants.STOCK_NOT_AVAILABLE + productId);
        }
        return inventoryMapper.toDto(inventory);
    }

    @Override
    @Transactional
    public void reserveStock(ReserveRequest reserveRequest) {
        Inventory inventory = inventoryRepository.findByProductId(reserveRequest.getProductId());

        if (inventory == null) {
            throw new StockNotAvailableException(AppConstants.STOCK_NOT_AVAILABLE + (reserveRequest.getProductId()));

        }
        if (inventory.getStock() < reserveRequest.getQuantity()) {
            throw new StockNotAvailableException(AppConstants.STOCK_NOT_AVAILABLE + (reserveRequest.getProductId()));
        }

        inventory.setStock(inventory.getStock() - reserveRequest.getQuantity());
        inventory.setReserved(inventory.getReserved() + reserveRequest.getQuantity());

        inventoryRepository.save(inventory);

    }

    @Override
    @Transactional
    public void cancelReservation(CancelReservationRequest request) {

        Inventory inventory = inventoryRepository.findByProductId(request.getProductId());

        if (inventory == null) {
            throw new StockNotAvailableException("Invalid product ID: " + request.getProductId());
        }

        // Cancel reservation logic
        inventory.setStock(inventory.getStock() + request.getQuantity());
        inventory.setReserved(inventory.getReserved() - request.getQuantity());

        inventoryRepository.save(inventory);
    }

    @Override
    public void addInventory(CreateInventoryRequest request) {

        Inventory inventory = new Inventory();
        inventory.setProductId(request.getProductId());
        inventory.setStock(request.getQuantity());
        inventory.setReserved(0);

        inventoryRepository.save(inventory);
    }

}
