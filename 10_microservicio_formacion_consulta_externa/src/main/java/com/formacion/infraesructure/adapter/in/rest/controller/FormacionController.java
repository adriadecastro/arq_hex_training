package com.formacion.infraesructure.adapter.in.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.formacion.infraesructure.adapter.out.communication.dtos.FormacionDto;
import com.formacion.infraesructure.adapter.out.communication.service.FormacionService;

@RestController
public class FormacionController {
	FormacionService formacionService;

	public FormacionController(FormacionService formacionService) {
		super();
		this.formacionService = formacionService;
	}
	
	public List<FormacionDto> catalogoExterno(){
		return formacionService.listaFormaciones();
	}
}
