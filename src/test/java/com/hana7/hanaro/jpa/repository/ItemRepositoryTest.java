//
//package com.hana7.hanaro.jpa.repository;
//
//import com.hana7.hanaro.jpa.entity.Item;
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
//class ItemRepositoryTest {
//
//    @Autowired
//    private ItemRepository itemRepository;
//
//    @Test
//    @DisplayName("아이템 생성 및 조회 테스트")
//    void testSaveAndFindItem() {
//        // given
//        List<Item> items = IntStream.rangeClosed(1, 10)
//                .mapToObj(i -> Item.builder()
//                        .name("item" + i)
//                        .price(1000 * i)
//                        .stock(10 * i)
//                        .build())
//                .toList();
//        itemRepository.saveAll(items);
//
//        // when
//        List<Item> foundItems = itemRepository.findAll();
//
//        // then
//        assertThat(foundItems).hasSize(10);
//        assertThat(foundItems.get(0).getName()).isEqualTo("item1");
//    }
//
//    @Test
//    @DisplayName("아이템 수정 테스트")
//    void testUpdateItem() {
//        // given
//        Item item = Item.builder()
//                .name("update_item")
//                .price(10000)
//                .stock(100)
//                .build();
//        itemRepository.save(item);
//
//        // when
//        item.setPrice(12000);
//        itemRepository.save(item);
//        Optional<Item> updatedItem = itemRepository.findById(item.getId());
//
//        // then
//        assertThat(updatedItem).isPresent();
//        assertThat(updatedItem.get().getPrice()).isEqualTo(12000);
//    }
//
//    @Test
//    @DisplayName("아이템 삭제 테스트")
//    void testDeleteItem() {
//        // given
//        Item item = Item.builder()
//                .name("delete_item")
//                .price(20000)
//                .stock(200)
//                .build();
//        itemRepository.save(item);
//
//        // when
//        itemRepository.delete(item);
//        Optional<Item> deletedItem = itemRepository.findById(item.getId());
//
//        // then
//        assertThat(deletedItem).isNotPresent();
//    }
//
//    @Test
//    @DisplayName("Stream.iterate를 이용한 아이템 생성 테스트")
//    void testCreateItemsWithStreamIterate() {
//        // given
//        Stream<Item> itemStream = Stream.iterate(1, i -> i + 1)
//                .limit(10)
//                .map(i -> Item.builder()
//                        .name("stream_item" + i)
//                        .price(1000 * i)
//                        .stock(10 * i)
//                        .build());
//
//        // when
//        itemRepository.saveAll(itemStream::iterator);
//        List<Item> foundItems = itemRepository.findAll();
//
//        // then
//        assertThat(foundItems.stream().filter(i -> i.getName().startsWith("stream_item")).count()).isEqualTo(10);
//    }
//}
