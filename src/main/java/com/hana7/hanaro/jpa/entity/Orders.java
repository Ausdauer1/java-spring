package com.hana7.hanaro.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Orders extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 1")
    private Integer status = 1;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    @ManyToOne()
    @JoinColumn(
            name = "user",
            foreignKey = @ForeignKey(
                    name = "fk_Orders_user_User",
                    foreignKeyDefinition = """
                    foreign key (user)
                       references User(id)
                        on DELETE cascade on UPDATE cascade
                    """
            )
    )
    private User user;

}
