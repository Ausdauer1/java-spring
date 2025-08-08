//
//package com.hana7.hanaro.jpa.repository;
//
//import com.hana7.hanaro.jpa.entity.Cart;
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
//class CartRepositoryTest {
//
//    @Autowired
//    private CartRepository cartRepository;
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
//    @DisplayName("장바구니 생성 및 조회 테스트")
//    void testSaveAndFindCart() {
//        // given
//        Cart cart = new Cart(testUser);
//        cartRepository.save(cart);
//
//        // when
//        Optional<Cart> foundCart = cartRepository.findById(cart.getId());
//
//        // then
//        assertThat(foundCart).isPresent();
//        assertThat(foundCart.get().getUser().getNickname()).isEqualTo("testuser");
//    }
//
//    @Test
//    @DisplayName("장바구니 삭제 테스트")
//    void testDeleteCart() {
//        // given
//        Cart cart = new Cart(testUser);
//        cartRepository.save(cart);
//
//        // when
//        cartRepository.delete(cart);
//        Optional<Cart> deletedCart = cartRepository.findById(cart.getId());
//
//        // then
//        assertThat(deletedCart).isNotPresent();
//    }
//}
