package com.tp.order_service.mapper;

import com.tp.order_service.dto.OrderResponse;
import com.tp.order_service.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toDto(Order order);
}
