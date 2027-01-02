package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.IDCard;

public interface IDCardRepository extends JpaRepository<IDCard, Long> {

}