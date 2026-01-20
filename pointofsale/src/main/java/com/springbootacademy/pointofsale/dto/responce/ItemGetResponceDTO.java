package com.springbootacademy.pointofsale.dto.responce;


import com.springbootacademy.pointofsale.entity.enums.MeasuringUnitType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class ItemGetResponceDTO {



    //When anyone search from the frontend item by name we not need to show measuring unit
    // for them beacuse it is use for ou stock managening process in the backeng,
    // This detail is not need for frontend user. we only get the these private variables for responce
    private int itemId;
    private String itemName;
    private double balanceQTY;
    private double supplierPrice;
    private double sellingPrice;
    private boolean activeState;


}
