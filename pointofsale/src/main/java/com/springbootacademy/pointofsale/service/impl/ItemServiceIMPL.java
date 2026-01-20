package com.springbootacademy.pointofsale.service.impl;

import com.springbootacademy.pointofsale.dto.request.ItemSaveRequestDTO;
import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.entity.Item;
import com.springbootacademy.pointofsale.repo.ItemRepo;
import com.springbootacademy.pointofsale.service.ItemService;
import com.springbootacademy.pointofsale.util.mappers.ItemMapper;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceIMPL implements ItemService {


    @Autowired
    private ItemRepo itemRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Override
    public void SaveItem(ItemSaveRequestDTO itemSaveRequestDTO) {

        //       Item item = new Item(
        //                   1,
        //                        itemSaveRequestDTO.getItemName(),
        //                   itemSaveRequestDTO.getMeasureUnitType(),
        //                   itemSaveRequestDTO.getBalanceQTY(),
        //                   itemSaveRequestDTO.getSupplierPrice(),
        //                   itemSaveRequestDTO.getSellingPrice(),
        //                  true
        //
        //       );
//
        //        itemRepo.save(item);
        //       return item.getItemName();


        //mehidi kiyanne itemSaveRequestDTO eke thiyena data tika item class eke athi entity data
        // walata map wena gaman , DTO washayen athi data tika entity type ekata convert wenna kiyaya.

        Item item = modelMapper.map(itemSaveRequestDTO, Item.class);

        if (!itemRepo.existsById(item.getItemId())) {

            itemRepo.save(item);

        } else {

            throw new DuplicateKeyException("Already Added");

        }


    }


    @Override
    public List<ItemGetResponceDTO> getItemByNameAndStatus(String itemName) {

        // this b is not required ,you can implement true directly also.
        boolean b = true;
        List<Item> items = itemRepo.findAllByItemNameEqualsAndActiveStateEquals(itemName, true);

        if (!items.isEmpty()) {

            List<ItemGetResponceDTO> itemGetResponceDTOS = modelMapper.map(items, new TypeToken<List<ItemGetResponceDTO>>() {
            }.getType());
            return modelMapper.map(items, new TypeToken<List<ItemGetResponceDTO>>() {
            }.getType());

        } else {
            throw new RuntimeException("Item not active");
        }


    }

    @Override
    public List<ItemGetResponceDTO> getItemByNameAndStatusByMapstruct(String itemName) {
        boolean b = true;
        List<Item> items = itemRepo.findAllByItemNameEqualsAndActiveStateEquals(itemName, true);

        if (!items.isEmpty()) {

            List<ItemGetResponceDTO> itemGetResponceDTOS = itemMapper.entityListToDtoList(items) ;
            return itemMapper.entityListToDtoList(items) ;

        } else {
            throw new RuntimeException("Item not active");
        }
    }
}