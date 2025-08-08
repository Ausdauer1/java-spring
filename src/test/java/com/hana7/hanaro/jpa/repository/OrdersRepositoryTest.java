//
//package com.hana7.hanaro.jpa.repository;
//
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
//class OrdersRepositoryTest {
//
//    @Autowired
//    private OrdersRepository ordersRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private User testUser;
//
//    @BeforeEach
//    void setUp() {
//        testUser = User.builder()
//                .email("testuser@example.com")
//                .password("password")
//                .nickname("testuser")
//                .build();
//        userRepository.save(testUser);
//    }
//
//    @Test
//    @DisplayName("주문 생성 및 조회 테스트")
//    void testSaveAndFindOrder() {
//        // given
//        List<Orders> orders = IntStream.rangeClosed(1, 10)
//                .mapToObj(i -> Orders.builder()
//                        .user(testUser)
//                        .build())
//                .toList();
//        ordersRepository.saveAll(orders);
//
//        // when
//        List<Orders> foundOrders = ordersRepository.findAll();
//
//        // then
//        assertThat(foundOrders).hasSize(10);
//        assertThat(foundOrders.get(0).getUser().getNickname()).isEqualTo("testuser");
//    }
//
//    @Test
//    @DisplayName("주문 수정 테스트")
//    void testUpdateOrder() {
//        // given
//        Orders order = Orders.builder()
//                .user(testUser)
//                .status(1)
//                .build();
//        ordersRepository.save(order);
//
//        // when
//        order.setStatus(2);
//        ordersRepository.save(order);
//        Optional<Orders> updatedOrder = ordersRepository.findById(order.getId());
//
//        // then
//        assertThat(updatedOrder).isPresent();
//        assertThat(updatedOrder.get().getStatus()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("주문 삭제 테스트")
//    void testDeleteOrder() {
//        // given
//        Orders order = Orders.builder()
//                .user(testUser)
//                .build();
//        ordersRepository.save(order);
//
//        // when
//        ordersRepository.delete(order);
//        Optional<Orders> deletedOrder = ordersRepository.findById(order.getId());
//
//        // then
//        assertThat(deletedOrder).isNotPresent();
//    }
//
//    @Test
//    @DisplayName("Stream.iterate를 이용한 주문 생성 테스트")
//    void testCreateOrdersWithStreamIterate() {
//        // given
//        Stream<Orders> orderStream = Stream.iterate(1, i -> i + 1)
//                .limit(10)
//                .map(i -> Orders.builder()
//                        .user(testUser)
//                        .build());
//
//        // when
//        ordersRepository.saveAll(orderStream::iterator);
//        List<Orders> foundOrders = ordersRepository.findAll();
//
//        // then
//        assertThat(foundOrders.stream().filter(o -> o.getUser().equals(testUser)).count()).isEqualTo(10);
//    }
//}
