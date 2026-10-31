package com.eazybytes.eazybytes.service;

import com.eazybytes.eazybytes.dto.OrderRequestDto;
import com.eazybytes.eazybytes.dto.OrderResponseDto;
import com.eazybytes.eazybytes.entity.Order;

import java.util.List;

public interface IOrderService {
    void createOrder(OrderRequestDto orderRequest);

    List<OrderResponseDto> getCustomerOrders();
    List<OrderResponseDto> getAllPendingOrders();
    Order updateOrderStatus(Long orderId, String OrderStatus);


}
