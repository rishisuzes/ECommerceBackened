package com.example.order_service.Service;


import com.example.order_service.Entity.Order;
import com.example.order_service.Repository.OrderRepository;
import com.example.order_service.client.ProductClient;
import com.example.order_service.client.UserClient;
import com.example.order_service.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {


    private final OrderRepository orderRepository;

    private final UserClient userClient;
    private final ProductClient productClient;



    public OrderService(OrderRepository orderRepository, UserClient userClient, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    public Order placeOrder(Order order){

        userClient.getUserById(order.getUserId());

        ProductDto productDto = productClient.getProductById(order.getProductId());

        if(productDto.getStock() < order.getQuantity()){
            throw new RuntimeException("Insufficent stock");
        }

        double total = productDto.getPrice() * order.getQuantity();
        order.setTotalAmount(total);

        order.setStatus("PLACED");
        return orderRepository.save(order);
    }


}
