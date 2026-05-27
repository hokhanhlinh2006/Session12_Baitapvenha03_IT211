
package com.example.ordertesting.service;

import com.example.ordertesting.model.Order;
import com.example.ordertesting.repository.OrderRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private Order order;

    @BeforeEach
    void setUp() {

        order = new Order(
                1L,
                "John",
                "Laptop",
                2,
                2000.0
        );
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        when(orderRepository.findAll())
                .thenReturn(Arrays.asList(order));

        assertThat(orderService.getAllOrders())
                .isNotEmpty();
    }

    @Test
    void getOrderById_Found() {

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        Order result = orderService.getOrderById(1L);

        assertThat(result.getCustomerName())
                .isEqualTo("John");
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        when(orderRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                orderService.getOrderById(99L))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void addOrder_Success() {

        when(orderRepository.save(any(Order.class)))
                .thenReturn(order);

        Order result = orderService.addOrder(order);

        assertThat(result.getId()).isNotNull();
    }

    @Test
    void updateOrder_Success() {

        Order updated = new Order(
                null,
                "Mike",
                "Phone",
                1,
                500.0
        );

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        Order result =
                orderService.updateOrder(1L, updated);

        assertThat(result.getCustomerName())
                .isEqualTo("Mike");
    }

    @Test
    void deleteOrder_RemovesElement() {

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        orderService.deleteOrder(1L);

        verify(orderRepository).delete(order);
    }
}
