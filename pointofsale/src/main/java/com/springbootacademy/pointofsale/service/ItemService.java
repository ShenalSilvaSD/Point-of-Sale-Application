package com.springbootacademy.pointofsale.service;

import com.springbootacademy.pointofsale.dto.paginated.PaginatedResponseItemDTO;
import com.springbootacademy.pointofsale.dto.request.ItemSaveRequestDTO;
import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;

import java.util.List;

public interface ItemService {
    String SaveItem(ItemSaveRequestDTO itemSaveRequestDTO);

    List<ItemGetResponceDTO> getItemByNameAndStatus(String itemName);

    List<ItemGetResponceDTO> getItemByNameAndStatusByMapstruct(String itemName);

    List<ItemGetResponceDTO> getItemByActiveStatus(boolean activeStatus);

    PaginatedResponseItemDTO getItemByActiveStatusWithPaginated(boolean activeStatus, int page, int size);
}
