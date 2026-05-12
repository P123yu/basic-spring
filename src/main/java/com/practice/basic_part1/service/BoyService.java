package com.practice.basic_part1.service;

import com.practice.basic_part1.co.BoyCO;
import com.practice.basic_part1.dto.BoyDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BoyService {

    // 1. create
    BoyDTO createBoy(BoyCO boyCO);

    // 2. read
    BoyDTO readBoy(Long id);

    // 3. read-all
    List<BoyDTO> readAllBoy();

    // 4. update
    BoyDTO updateBoy(Long id,BoyCO boyCO);

    // 5. delete boy using id
    void deleteBoy(Long id);


}
