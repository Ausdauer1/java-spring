//
//package com.hana7.hanaro.jpa.repository;
//
//import com.hana7.hanaro.jpa.entity.Item;
//import com.hana7.hanaro.jpa.entity.OrderItem;
//import com.hana7.hanaro.jpa.entity.Orders;
//import com.hana7.hanaro.jpa.entity.User;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.IntStream;
//import java.util.stream.Stream;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest
//@Transactional
//class OrderItemRepositoryTest {
//
//    @Autowired
//    private OrderItemRepository orderItemRepository;
//
//    @Autowired
//    private OrdersRepository ordersRepository;
//
//    @Autowired
//    private ItemRepository itemRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private User testUser;
//    private Item testItem;
//    private Orders testOrder;
//
//    @BeforeEach
//    void setUp() {
//        testUser = User.builder()
//                .email("testuser@example.com")
//                .password("password")
//                .nickname("testuser")
//                .build();
//        userRepository.save(testUser);
//
//        testItem = Item.builder()
//                .name("test_item")
//                .price(10000)
//                .stock(100)
//                .build();
//        itemRepository.save(testItem);
//
//        testOrder = Orders.builder()
//                .user(testUser)
//                .build();
//        ordersRepository.save(testOrder);
//    }
//
//    @Test
//    @DisplayName("주문 아이템 생성 및 조회 테스트")
//    void testSaveAndFindOrderItem() {
//        // given
//        List<OrderItem> orderItems = IntStream.rangeClosed(1, 10)
//                .mapToObj(i -> OrderItem.builder()
//                        .orders(testOrder)
//                        .item(testItem)
//                        .quantity(i)
//                        .priceSum(testItem.getPrice() * i)
//                        .build())
//                .toList();
//        orderItemRepository.saveAll(orderItems);
//
//        // when
//        List<OrderItem> foundOrderItems = orderItemRepository.findAll();
//
//        // then
//        assertThat(foundOrderItems).hasSize(10);
//        assertThat(foundOrderItems.get(0).getOrders().getId()).isEqualTo(testOrder.getId());
//        assertThat(foundOrderItems.get(0).getItem().getId()).isEqualTo(testItem.getId());
//    }
//
//    @Test
//    @DisplayName("주문 아이템 수정 테스트")
//    void testUpdateOrderItem() {
//        // given
//        OrderItem orderItem = OrderItem.builder()
//                .orders(testOrder)
//                .item(testItem)
//                .quantity(1)
//                .priceSum(testItem.getPrice())
//                .build();
//        orderItemRepository.save(orderItem);
//
//        // when
//        orderItem.setQuantity(2);
//        orderItemRepository.save(orderItem);
//        Optional<OrderItem> updatedOrderItem = orderItemRepository.findById(orderItem.getId());
//
//        // then
//        assertThat(updatedOrderItem).isPresent();
//        assertThat(updatedOrderItem.get().getQuantity()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("주문 아이템 삭제 테스트")
//    void testDeleteOrderItem() {
//        // given
//        OrderItem orderItem = OrderItem.builder()
//                .orders(testOrder)
//                .item(testItem)
//                .quantity(1)
//                .priceSum(testItem.getPrice())
//                .build();
//        orderItemRepository.save(orderItem);
//
//        // when
//        orderItemRepository.delete(orderItem);
//        Optional<OrderItem> deletedOrderItem = orderItemRepository.findById(orderItem.getId());
//
//        // then
//        assertThat(deletedOrderItem).isNotPresent();
//    }
//
//    @Test
//    @DisplayName("Stream.iterate를 이용한 주문 아이템 생성 테스트")
//    void testCreateOrderItemsWithStreamIterate() {
//        // given
//        Stream<OrderItem> orderItemStream = Stream.iterate(1, i -> i + 1)
//                .limit(10)
//                .map(i -> OrderItem.builder()
//                        .orders(testOrder)
//                        .item(testItem)
//                        .quantity(i)
//                        .priceSum(testItem.getPrice() * i)
//                        .build());
//
//        // when
//        orderItemRepository.saveAll(orderItemStream::iterator);
//        List<OrderItem> foundOrderItems = orderItemRepository.findAll();
//
//        // then
//        assertThat(foundOrderItems.stream().filter(oi -> oi.getOrders().equals(testOrder)).count()).isEqualTo(10);
//    }
//}
