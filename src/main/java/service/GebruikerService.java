package service;

import domain.Gebruiker;

public interface GebruikerService {
	Gebruiker findByUsername(String username);

}
