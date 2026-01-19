package com.project.orders.service;

import com.project.orders.model.dto.OrderRequestDTO;
import com.project.orders.model.dto.OrderResponseDTO;
import com.project.orders.model.entity.Order;
import com.project.orders.repository.OrderRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    public OrderService(OrderRepository orderRepository, ModelMapper modelMapper) {
        this.orderRepository = orderRepository;
        this.modelMapper = modelMapper;
    }

    public Page<OrderResponseDTO> getOrders(int page, int size) {
        return orderRepository.findAll(PageRequest.of(page, size))
                .map(order -> modelMapper.map(order, OrderResponseDTO.class));
    }

    public OrderResponseDTO getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(order -> modelMapper.map(order, OrderResponseDTO.class))
                .orElse(null);
    }

    public OrderResponseDTO createOrder(OrderRequestDTO orderDTO) {
        Order order = modelMapper.map(orderDTO, Order.class);
        order.setCreatedAt(LocalDateTime.now());
        Order saved = orderRepository.save(order);
        return modelMapper.map(saved, OrderResponseDTO.class);
    }


    public OrderResponseDTO updateOrder(Long id, OrderRequestDTO orderDTO) {
        return orderRepository.findById(id)
                .map(order -> {
                    modelMapper.map(orderDTO, order);
                    Order updated = orderRepository.save(order);
                    return modelMapper.map(updated, OrderResponseDTO.class);
                })
                .orElse(null);
    }

    public boolean deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) return false;
        orderRepository.deleteById(id);
        return true;
    }
}
