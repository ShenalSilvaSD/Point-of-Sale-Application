package com.springbootacademy.pointofsale.util.mappers;


import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.entity.Item;
import org.mapstruct.Mapper;
import java.util.List;


@Mapper(componentModel = "spring")
public interface ItemMapper {

    List<ItemGetResponceDTO>  entityListToDtoList(List<Item> items);

}
