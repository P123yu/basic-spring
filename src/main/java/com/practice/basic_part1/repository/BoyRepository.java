package com.practice.basic_part1.repository;

import com.practice.basic_part1.entity.Boy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoyRepository extends JpaRepository<Boy,Long> {
}
