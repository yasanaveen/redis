package com.scaitsproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.scaitsproject.entity.Application;

@Repository
public interface ApplicationRepo extends JpaRepository<Application, Integer> {

}
