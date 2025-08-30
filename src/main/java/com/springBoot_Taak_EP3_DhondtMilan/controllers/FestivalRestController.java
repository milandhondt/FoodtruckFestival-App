package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import domain.Festival;
import lombok.RequiredArgsConstructor;
import service.FestivalService;

@RestController
@RequestMapping("/api/festivals")
@RequiredArgsConstructor
public class FestivalRestController {

	@Autowired
	private FestivalService festivalService;

	@GetMapping(value = "/{categorie}", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Festival> getEventsByCategorie(@PathVariable("categorie") String categorie) {
		return festivalService.getFestivalsByCategorie(categorie);
	}

	@GetMapping("/{id}/tickets")
	public ResponseEntity<Integer> getAantalTickets(@PathVariable Long id) {
		Integer aantalTickets = festivalService.getAantalTickets(id);
		return ResponseEntity.ok(aantalTickets);
	}

}
