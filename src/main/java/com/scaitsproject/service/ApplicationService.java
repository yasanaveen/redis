package com.scaitsproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


import com.scaitsproject.entity.Application;
import com.scaitsproject.repository.ApplicationRepo;



@Service
public class ApplicationService {

	@Autowired
	public ApplicationRepo appRepo;

	@Cacheable(value="appdata",key="#id")
	public Application gatData( int id) {
		return appRepo.findById(id).orElse(null);
	}

}
