package com.practice.basic_part1.mapper;

import com.practice.basic_part1.co.BoyCO;
import com.practice.basic_part1.dto.BoyDTO;
import com.practice.basic_part1.entity.Boy;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BoyMapper {

    Boy coToEntity(BoyCO boyCO);

    BoyDTO entityToDTO(Boy boy);

    List<BoyDTO> entityListToDTOLIst(List<Boy> boyList);
}
