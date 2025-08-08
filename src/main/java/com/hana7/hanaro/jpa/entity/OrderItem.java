package com.hana7.hanaro.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private int priceSum;

    @ManyToOne()
    @JoinColumn(
            name = "item",
            foreignKey = @ForeignKey(
                    name = "fk_OrderItem_item_Item",
                    foreignKeyDefinition = """
					foreign key (item)
					   references Item(id)
					    on DELETE cascade on UPDATE cascade
				"""
            )
    )
    private Item item;

    @ManyToOne()
    @JoinColumn(
            name = "orders",
            foreignKey = @ForeignKey(
                    name = "fk_OrderItem_orders_Order",
                    foreignKeyDefinition = """
					foreign key (orders)
					   references orders(id)
					    on DELETE cascade on UPDATE cascade
				"""
            )
    )
    private Orders orders;

}
