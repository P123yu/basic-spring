package com.practice.basic_part1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@MappedSuperclass
public class BaseClass {

    @Column(updatable = false)
    private LocalDateTime createdDate;
    @Column(updatable = false)
    private String createdBy;
    private LocalDateTime modifiedDate;
    private String modifiedBy;

    @PrePersist
    public void onPrePersist(){
        this.createdDate=LocalDateTime.now();
        this.createdBy="user";
    }

    @PreUpdate
    public void onPreUpdate(){
        this.modifiedDate=LocalDateTime.now();
        this.modifiedBy="user";
    }

}
