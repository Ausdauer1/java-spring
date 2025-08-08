//
//package com.hana7.hanaro.jpa.repository;
//
//import com.hana7.hanaro.jpa.entity.Cart;
//import com.hana7.hanaro.jpa.entity.CartItem;
//import com.hana7.hanaro.jpa.entity.Item;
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
//class CartItemRepositoryTest {
//
//    @Autowired
//    private CartItemRepository cartItemRepository;
//
//    @Autowired
//    private CartRepository cartRepository;
//
//    @Autowired
//    private ItemRepository itemRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private User testUser;
//    private Item testItem;
//    private Cart testCart;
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
//        testCart = new Cart(testUser);
//        cartRepository.save(testCart);
//    }
//
//    @Test
//    @DisplayName("장바구니 아이템 생성 및 조회 테스트")
//    void testSaveAndFindCartItem() {
//        // given
//        List<CartItem> cartItems = IntStream.rangeClosed(1, 10)
//                .mapToObj(i -> CartItem.builder()
//                        .cart(testCart)
//                        .item(testItem)
//                        .quantity(i)
//                        .build())
//                .toList();
//        cartItemRepository.saveAll(cartItems);
//
//        // when
//        List<CartItem> foundCartItems = cartItemRepository.findAll();
//
//        // then
//        assertThat(foundCartItems).hasSize(10);
//        assertThat(foundCartItems.get(0).getCart().getId()).isEqualTo(testCart.getId());
//        assertThat(foundCartItems.get(0).getItem().getId()).isEqualTo(testItem.getId());
//    }
//
//    @Test
//    @DisplayName("장바구니 아이템 수정 테스트")
//    void testUpdateCartItem() {
//        // given
//        CartItem cartItem = CartItem.builder()
//                .cart(testCart)
//                .item(testItem)
//                .quantity(1)
//                .build();
//        cartItemRepository.save(cartItem);
//
//        // when
//        cartItem.setQuantity(2);
//        cartItemRepository.save(cartItem);
//        Optional<CartItem> updatedCartItem = cartItemRepository.findById(cartItem.getId());
//
//        // then
//        assertThat(updatedCartItem).isPresent();
//        assertThat(updatedCartItem.get().getQuantity()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("장바구니 아이템 삭제 테스트")
//    void testDeleteCartItem() {
//        // given
//        CartItem cartItem = CartItem.builder()
//                .cart(testCart)
//                .item(testItem)
//                .quantity(1)
//                .build();
//        cartItemRepository.save(cartItem);
//
//        // when
//        cartItemRepository.delete(cartItem);
//        Optional<CartItem> deletedCartItem = cartItemRepository.findById(cartItem.getId());
//
//        // then
//        assertThat(deletedCartItem).isNotPresent();
//    }
//
//    @Test
//    @DisplayName("Stream.iterate를 이용한 장바구니 아이템 생성 테스트")
//    void testCreateCartItemsWithStreamIterate() {
//        // given
//        Stream<CartItem> cartItemStream = Stream.iterate(1, i -> i + 1)
//                .limit(10)
//                .map(i -> CartItem.builder()
//                        .cart(testCart)
//                        .item(testItem)
//                        .quantity(i)
//                        .build());
//
//        // when
//        cartItemRepository.saveAll(cartItemStream::iterator);
//        List<CartItem> foundCartItems = cartItemRepository.findAll();
//
//        // then
//        assertThat(foundCartItems.stream().filter(ci -> ci.getCart().equals(testCart)).count()).isEqualTo(10);
//    }
//}
