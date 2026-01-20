package com.springbootacademy.pointofsale.dto.request;


import com.springbootacademy.pointofsale.entity.enums.MeasuringUnitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemSaveRequestDTO {



//these are the variables that update   by frontend user
    private String itemName;
    private MeasuringUnitType measureUnitType;
    private double balanceQTY;
    private double supplierPrice;
    private double sellingPrice;

}
