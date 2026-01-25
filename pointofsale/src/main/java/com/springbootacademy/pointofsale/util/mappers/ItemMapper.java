package com.springbootacademy.pointofsale.util.mappers;


import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.entity.Item;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ItemMapper {

    List<ItemGetResponceDTO>  entityListToDtoList(List<Item> items);



    //example : if our search always get one result below i show the querry
    //   ItemGetResponceDTO  entityToDto(Item item)




    //Page<Item> items ------->  List<ItemGetResponceDTO> list

    List<ItemGetResponceDTO>ListDTOToPage(Page<Item> items) ;

}
