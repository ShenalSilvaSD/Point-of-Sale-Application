package com.springbootacademy.pointofsale.entity;

import com.springbootacademy.pointofsale.entity.enums.MeasuringUnitType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "item" )
@NoArgsConstructor
@AllArgsConstructor
//@Getter
//@Setter
//@ToString
@Data


public class Item {
    @Id
    @Column(name = "Item_id", length = 45)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int itemId;


    @Column(name = "item_name" , length = 100 , nullable = false)
    private String itemName;


    @Enumerated(EnumType.STRING)
    @Column (name = "measure_type" , length = 100 , nullable = false )
    private MeasuringUnitType measureUnitType;

    @Column(name = "balance_qty",length = 100 , nullable = false)
    private double balanceQTY;

    @Column(name = "supplier_price",length = 100 , nullable = false)
    private double supplierPrice;

    @Column(name = "selling_price",length = 100 , nullable = false)
    private double sellingPrice;

    @Column(name = "active_state",columnDefinition = "TINYINT default 0")
    private boolean activeState;


}
