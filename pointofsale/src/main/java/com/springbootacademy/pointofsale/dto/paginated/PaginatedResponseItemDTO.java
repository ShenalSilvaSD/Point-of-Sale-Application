package com.springbootacademy.pointofsale.dto.paginated;

import com.springbootacademy.pointofsale.dto.responce.ItemGetResponceDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data


public class PaginatedResponseItemDTO {

    List<ItemGetResponceDTO> list;
    private long dataCount;
}
