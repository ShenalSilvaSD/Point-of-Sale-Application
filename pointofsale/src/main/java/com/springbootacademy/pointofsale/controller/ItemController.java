package com.springbootacademy.pointofsale.controller;

import com.springbootacademy.pointofsale.dto.request.ItemSaveRequestDTO;
import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/api/vi/item")


public class ItemController {

@Autowired
    private ItemService itemService;


@PostMapping ( path = {"/save"} )

    public String SaveItem (@RequestBody ItemSaveRequestDTO itemSaveRequestDTO){

    itemService.SaveItem(itemSaveRequestDTO);
    return "Item saved successfully";

}





@GetMapping(
        path = "/get-by-name",
        params = "name"
)

public List<ItemGetResponceDTO> getItemByNameAndStatus(@RequestParam(value = "name") String itemName){


List<ItemGetResponceDTO> itemDTOS =  itemService.getItemByNameAndStatus(itemName);
        return itemService.getItemByNameAndStatus(itemName);
    }




    @GetMapping(
            path = "/get-by-name-with-mapstruct",
            params = "name"
    )

    public List<ItemGetResponceDTO> getItemByNameAndStatusByMapstruct(@RequestParam(value = "name") String itemName){


        List<ItemGetResponceDTO> itemDTOS =  itemService.getItemByNameAndStatusByMapstruct(itemName);
        return itemService.getItemByNameAndStatusByMapstruct(itemName);
    }


}






