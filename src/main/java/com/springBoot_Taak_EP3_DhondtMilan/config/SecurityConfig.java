package com.springBoot_Taak_EP3_DhondtMilan.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;

import service.GebruikerDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private GebruikerDetailsService gebruikerDetailsService;

	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(gebruikerDetailsService).passwordEncoder(new BCryptPasswordEncoder());
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.csrfTokenRepository(new HttpSessionCsrfTokenRepository()));

		http.authorizeHttpRequests(requests -> requests.requestMatchers("/login**").permitAll().requestMatchers("/")
				.permitAll().requestMatchers("/404Pagina").permitAll().requestMatchers("/403Pagina").permitAll()
				.requestMatchers("/error").permitAll().requestMatchers("/css/**").permitAll()
				.requestMatchers("/notallowed**").permitAll().requestMatchers("/festivals/create").hasRole("ADMIN")
				.requestMatchers("/festivals/edit/**").hasRole("ADMIN").requestMatchers("/festivals")
				.hasAnyRole("USER", "ADMIN").requestMatchers("/festivals/*").hasAnyRole("USER", "ADMIN")
				.requestMatchers("/festivals/reviews/**").hasRole("USER")
				.requestMatchers("/festivals/reviews/create/**").hasRole("USER").requestMatchers("/festivals/enlist/**")
				.hasRole("USER").requestMatchers("/api/festivals/**").permitAll())

				.formLogin(form -> form.defaultSuccessUrl("/festivals", true).loginPage("/login"))
				.exceptionHandling(configurer -> configurer.accessDeniedPage("/notallowed"));

		return http.build();
	}

}
