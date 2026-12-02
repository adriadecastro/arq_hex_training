package com.formacion.infraesructure.adapter.out.communication.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.client.RestClient;

import com.formacion.infraesructure.adapter.out.communication.dtos.FormacionDto;

public class FormacionService {
	RestClient restClient;
	final String URL_EXTERNA = "http://localhost:8090/formacion";
	
	public FormacionService(RestClient restClient) {
		this.restClient = restClient;
	}
	
	public List<FormacionDto> listaFormaciones(){
		return Arrays.asList(
				restClient.get()
				.uri(URL_EXTERNA)
				.retrieve()
				.body(FormacionDto[].class)
				);
	}
}
