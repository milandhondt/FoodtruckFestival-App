package service;

import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import domain.Gebruiker;
import lombok.NoArgsConstructor;
import repository.GebruikerRepository;
import util.Role;

@Service
@NoArgsConstructor
public class GebruikerDetailsService implements UserDetailsService {

	@Autowired
	private GebruikerRepository gebruikerRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Gebruiker gebruiker = gebruikerRepository.findByUsername(username);

		if (gebruiker == null) {
			throw new UsernameNotFoundException(username);
		}

		else {
			return new User(gebruiker.getUsername(), gebruiker.getPassword(), convertAuthorities(gebruiker.getRole()));
		}
	}

	private Collection<? extends GrantedAuthority> convertAuthorities(Role role) {
		return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.toString()));
	}

}
