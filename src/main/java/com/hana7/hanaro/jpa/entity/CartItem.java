package com.hana7.hanaro.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString()
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private int quantity;

    @ManyToOne()
    @JoinColumn(
            name = "cart", // ✅ 명확하고 안전한 이름
            foreignKey = @ForeignKey(
                    name = "fk_CartItem_cart_Cart",
                    foreignKeyDefinition = """
                    foreign key (cart)
                       references Cart(id)
                        on DELETE cascade on UPDATE cascade
                    """
            )
    )
    private Cart cart;

    @ManyToOne()
    @JoinColumn(
            name = "item", // ✅ 명확하고 안전한 이름
            foreignKey = @ForeignKey(
                    name = "fk_CartItem_item_Item",
                    foreignKeyDefinition = """
                    foreign key (item)
                       references Item(id)
                        on DELETE cascade on UPDATE cascade
                    """
            )
    )
    private Item item;
}
