package com.project.orders.controller;

import com.project.orders.model.dto.OrderRequestDTO;
import com.project.orders.model.dto.OrderResponseDTO;
import com.project.orders.model.dto.PagedResponseDTO;
import com.project.orders.model.dto.ResponseEntityDTO;
import com.project.orders.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderController {


    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<ResponseEntityDTO<PagedResponseDTO<OrderResponseDTO>>> getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest request) {

        Page<OrderResponseDTO> orders = orderService.getOrders(page, size);
        PagedResponseDTO<OrderResponseDTO> pagedDTO = new PagedResponseDTO<>(orders);

        ResponseEntityDTO<PagedResponseDTO<OrderResponseDTO>> response =
                new ResponseEntityDTO<>(200, "Orders retrieved successfully", pagedDTO);

        log.info("[{}] Get all [{}] orders", request.getServletPath(), pagedDTO.getContent().size());
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ResponseEntityDTO<OrderResponseDTO>> getOrder(@PathVariable Long id, HttpServletRequest request) {
        OrderResponseDTO order = orderService.getOrderById(id);
        if (order == null) {
            return ResponseEntity.status(404)
                    .body(new ResponseEntityDTO<>(404, "Order not found", null));
        }
        log.info("[{}] Get order with Id [{}]", request.getServletPath(), id);
        return ResponseEntity.ok(new ResponseEntityDTO<>(200, "Order retrieved successfully", order));
    }

    @PostMapping
    public ResponseEntity<ResponseEntityDTO<OrderResponseDTO>> createOrder(
            @Valid @RequestBody OrderRequestDTO orderDTO,
            HttpServletRequest request) {

        OrderResponseDTO createdOrder = orderService.createOrder(orderDTO);

        log.info("[{}] Create order with data [{}]", request.getServletPath(), orderDTO);
        return ResponseEntity.status(201)
                .body(new ResponseEntityDTO<>(201, "Order created successfully", createdOrder));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseEntityDTO<OrderResponseDTO>> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequestDTO orderDTO,
            HttpServletRequest request) {

        OrderResponseDTO updated = orderService.updateOrder(id, orderDTO);
        if (updated == null) {
            return ResponseEntity.status(404)
                    .body(new ResponseEntityDTO<>(404, "Order not found", null));
        }

        log.info("[{}] Update order with Id [{}]", request.getServletPath(), id);
        return ResponseEntity.ok(new ResponseEntityDTO<>(200, "Order updated successfully", updated));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseEntityDTO<Void>> deleteOrder(@PathVariable Long id, HttpServletRequest request) {
        boolean deleted = orderService.deleteOrder(id);
        if (!deleted) {
            return ResponseEntity.status(404)
                    .body(new ResponseEntityDTO<>(404, "Order not found", null));
        }
        log.info("[{}] Delete order with Id [{}]", request.getServletPath(), id);
        return ResponseEntity.ok(new ResponseEntityDTO<>(200, "Order deleted successfully", null));
    }
}
