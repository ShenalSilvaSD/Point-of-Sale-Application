package com.springbootacademy.pointofsale.service.impl;

import com.springbootacademy.pointofsale.dto.paginated.PaginatedResponseItemDTO;
import com.springbootacademy.pointofsale.dto.request.ItemSaveRequestDTO;
import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.entity.Item;
import com.springbootacademy.pointofsale.exception.DuplicateKeyException;
import com.springbootacademy.pointofsale.exception.NotFoundException;
import com.springbootacademy.pointofsale.repo.ItemRepo;
import com.springbootacademy.pointofsale.service.ItemService;
import com.springbootacademy.pointofsale.util.mappers.ItemMapper;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
    public String SaveItem(ItemSaveRequestDTO itemSaveRequestDTO) {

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
        return null;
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

    @Override
    public List<ItemGetResponceDTO> getItemByActiveStatus(boolean activeStatus) {
        boolean b = true;
        List<Item> items = itemRepo.findAllByActiveStateEquals(activeStatus);

        if (!items.isEmpty()) {

            List<ItemGetResponceDTO> itemGetResponceDTOS = itemMapper.entityListToDtoList(items);
            return itemMapper.entityListToDtoList(items);

        } else {
            throw new NotFoundException("Item not active");
        }
    }




    @Override
    public PaginatedResponseItemDTO getItemByActiveStatusWithPaginated(boolean activeStatus, int page, int size) {

        Page<Item>  items = itemRepo.findAllByActiveStateEquals(activeStatus , PageRequest.of(page , size));

        int count = itemRepo.countAllByActiveStateEquals(activeStatus);

        if(items.getSize()>size){
            throw new NotFoundException("No Data");

        }
        PaginatedResponseItemDTO paginatedResponseItemDTO;
        paginatedResponseItemDTO = new PaginatedResponseItemDTO(

        itemMapper.ListDTOToPage(items) , count

);


        return  paginatedResponseItemDTO;
    }
}