package com.practice.basic_part1.service.impl;

import com.practice.basic_part1.co.BoyCO;
import com.practice.basic_part1.dto.BoyDTO;
import com.practice.basic_part1.entity.Boy;
import com.practice.basic_part1.mapper.BoyMapper;
import com.practice.basic_part1.repository.BoyRepository;
import com.practice.basic_part1.service.BoyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class BoyServiceImpl implements BoyService {

    private final BoyRepository boyRepository;
    private final BoyMapper boyMapper;


    @Override
    public BoyDTO createBoy(BoyCO boyCO) {
        if(boyCO == null) return null;
        Boy boy = boyMapper.coToEntity(boyCO);
        Boy boyObj=boyRepository.save(boy);
        return boyMapper.entityToDTO(boyObj);
    }

    @Override
    public BoyDTO readBoy(Long id) {
        if(id == null ) return null;
        Boy boy=boyRepository.findById(id).orElse(null);
        return boyMapper.entityToDTO(boy);
    }

    @Override
    public List<BoyDTO> readAllBoy() {
        List<Boy> boyList = boyRepository.findAll();
        return boyMapper.entityListToDTOLIst(boyList);
    }

    @Override
    public BoyDTO updateBoy(Long id, BoyCO boyCO) {
        boyCO.setId(id);
        Boy boy = boyMapper.coToEntity(boyCO);
        boy = boyRepository.save(boy);
        return boyMapper.entityToDTO(boy);
    }

    @Override
    public void deleteBoy(Long id) {
        try{
            boyRepository.deleteById(id);
        }
        catch(Exception e){
            throw new NoSuchElementException("no any id found");
        }
    }
}
