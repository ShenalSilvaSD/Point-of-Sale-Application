package com.springbootacademy.pointofsale.controller;

import com.springbootacademy.pointofsale.dto.paginated.PaginatedResponseItemDTO;
import com.springbootacademy.pointofsale.dto.request.ItemSaveRequestDTO;
import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import com.springbootacademy.pointofsale.service.ItemService;
import com.springbootacademy.pointofsale.util.StandardResponse;
import jakarta.validation.constraints.Max;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/api/vi/item")


public class ItemController {

@Autowired
    private ItemService itemService;




@PostMapping ( path = {"/save"} )

    public ResponseEntity<StandardResponse> SaveItem (@RequestBody ItemSaveRequestDTO itemSaveRequestDTO){


    String message = itemService.SaveItem(itemSaveRequestDTO);

    ResponseEntity<StandardResponse> response;

    response = new ResponseEntity<StandardResponse>(
            new StandardResponse(201, "success" , message),
            HttpStatus.CREATED) ;

    return response ;

}





@GetMapping(
        path = "/get-by-name",
        params = "name"
)

public ResponseEntity<StandardResponse> getItemByNameAndStatus(@RequestParam(value = "name") String itemName){


List<ItemGetResponceDTO> itemDTOS =  itemService.getItemByNameAndStatus(itemName);

    ResponseEntity<StandardResponse> response;
    response = new ResponseEntity<StandardResponse>(
            new StandardResponse(200, "success" , itemDTOS),
            HttpStatus.OK) ;


        return response;
    }




    @GetMapping(
            path = "/get-by-name-with-mapstruct",
            params = "name"
    )

    public List<ItemGetResponceDTO> getItemByNameAndStatusByMapstruct(@RequestParam(value = "name") String itemName){


        List<ItemGetResponceDTO> itemDTOS =  itemService.getItemByNameAndStatusByMapstruct(itemName);
        return itemService.getItemByNameAndStatusByMapstruct(itemName);
    }




    @GetMapping(
            path = "/get-all-item-by-status",
            params = {"activeStatus","page", "size"}
    )
    public ResponseEntity<StandardResponse> getItemByActiveStatus(
            @RequestParam(value = "activeStatus") boolean activeStatus,
            @RequestParam(value = "page") int page,
            @RequestParam(value = "size") @Max(50)int size

    ){
       // List<ItemGetResponceDTO> itemDTOS =  itemService.getItemByActiveStatus(activeStatus , page , size);
        PaginatedResponseItemDTO  PaginatedResponseItemDTO   = itemService.getItemByActiveStatusWithPaginated(activeStatus , page , size);

        ResponseEntity<StandardResponse> response;
        response = new ResponseEntity<StandardResponse>(
                new StandardResponse(20, "success" , PaginatedResponseItemDTO),
                HttpStatus.CREATED) ;

        return response ;
    }

}











