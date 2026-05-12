package com.practice.basic_part1.controller;

import com.practice.basic_part1.co.BoyCO;
import com.practice.basic_part1.dto.BoyDTO;
import com.practice.basic_part1.service.BoyService;
import com.practice.basic_part1.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/boy")
@RequiredArgsConstructor
public class BoyController {

    private final BoyService boyService;

    @PostMapping("/create")
    public ResponseEntity<ResponseUtil<BoyDTO>> createBoy(@RequestBody BoyCO boyCO){
        BoyDTO boyDTO = boyService.createBoy(boyCO);
        ResponseUtil<BoyDTO> boyDTOResponseUtil = ResponseUtil.<BoyDTO>builder()
                .status(HttpStatus.CREATED.value())
                .message("created").data(boyDTO)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(boyDTOResponseUtil);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<ResponseUtil<BoyDTO>> readBoy(@PathVariable ("id") Long id){
        BoyDTO boyDTO = boyService.readBoy(id);
        ResponseUtil<BoyDTO> boyDTOResponseUtil = ResponseUtil.<BoyDTO>builder()
                .status(HttpStatus.OK.value())
                .message("fetched successfully")
                .data(boyDTO)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(boyDTOResponseUtil);
    }


    @GetMapping("/read-all")
    public ResponseEntity<ResponseUtil<List<BoyDTO>>> readAllBoy(){
        List<BoyDTO> boyDTOList = boyService.readAllBoy();
        ResponseUtil<List<BoyDTO>> boyDTOResponseUtil = ResponseUtil.<List<BoyDTO>>builder()
                .status(HttpStatus.OK.value())
                .message("fetched list successfully")
                .data(boyDTOList)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(boyDTOResponseUtil);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseUtil<BoyDTO>> updateBoy(@PathVariable ("id") Long id,
                                                          @RequestBody BoyCO boyCO){
        BoyDTO boyDTO = boyService.updateBoy(id,boyCO);
        ResponseUtil<BoyDTO> boyDTOResponseUtil = ResponseUtil.<BoyDTO>builder()
                .status(HttpStatus.OK.value())
                .message("updated successfully")
                .data(boyDTO)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(boyDTOResponseUtil);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseUtil<Void>> deleteBoy(@PathVariable ("id") Long id){
        boyService.deleteBoy(id);
        ResponseUtil<Void> boyDTOResponseUtil = ResponseUtil.<Void>builder()
                .status(HttpStatus.NO_CONTENT.value())
                .message("deleted successfully")
                .build();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(boyDTOResponseUtil);
    }




}
