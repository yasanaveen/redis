package com.scaitsproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scaitsproject.entity.Application;
import com.scaitsproject.service.ApplicationService;

@RestController
@RequestMapping("/basepath")
public class ApplicationController {

	@Autowired
	ApplicationService appService;

	@GetMapping("/getdata" + "/{id}")
	public Application getData(@PathVariable int id) {
		return appService.gatData(id);
	}

}
