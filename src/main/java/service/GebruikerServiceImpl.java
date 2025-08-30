package service;

import org.springframework.beans.factory.annotation.Autowired;

import domain.Gebruiker;
import repository.GebruikerRepository;

public class GebruikerServiceImpl implements GebruikerService {

	@Autowired
	private GebruikerRepository userRepository;

	@Override
	public Gebruiker findByUsername(String username) {
		return userRepository.findByUsername(username);
	}
}
