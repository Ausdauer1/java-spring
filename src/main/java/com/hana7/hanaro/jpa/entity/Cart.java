package com.hana7.hanaro.jpa.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
public class Cart extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user",
            foreignKey = @ForeignKey(name = "fk_Cart_user_User"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

}
