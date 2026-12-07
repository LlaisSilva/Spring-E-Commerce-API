
package com.amigoscode.spring_project1.support;

import com.amigoscode.spring_project1.cart.CartRepository;
import com.amigoscode.spring_project1.cartItem.CartItemRepository;
import com.amigoscode.spring_project1.order.OrderRepository;
import com.amigoscode.spring_project1.orderItem.OrderItemRepository;
import com.amigoscode.spring_project1.product.ProductRepository;
import com.amigoscode.spring_project1.category.CategoryRepository;
import com.amigoscode.spring_project1.user.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DatabaseCleanup {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    @Transactional
    public void clean() {


        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        cartItemRepository.deleteAll();
        cartRepository.deleteAll();
        productRepository.deleteAll();
        categoryRepository.deleteAll();
        userRepository.deleteAll();
    }
}
