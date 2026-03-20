package com.tp.inventory_service.mapper;

import com.tp.inventory_service.dto.InventoryResponse;
import com.tp.inventory_service.entity.Inventory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InventoryMapper {
    InventoryResponse toDto(Inventory inventory);

}
