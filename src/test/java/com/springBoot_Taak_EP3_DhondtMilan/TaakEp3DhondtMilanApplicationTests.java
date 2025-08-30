package com.springBoot_Taak_EP3_DhondtMilan;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.springBoot_Taak_EP3_DhondtMilan.config.SecurityConfig;

@SpringBootTest
@AutoConfigureMockMvc
@Import(SecurityConfig.class)
class TaakEp3DhondtMilanApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@WithAnonymousUser
	@ParameterizedTest
	@CsvSource({ "/login, login" })
	void testPublicViews(String url, String expectedView) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().isOk()).andExpect(view().name(expectedView));
	}

	@WithAnonymousUser
	@ParameterizedTest
	@CsvSource({ "/festivals", "/festivals/1", "/festivals/create", "/festivals/edit/1", "/festivals/reviews/1",
			"/festivals/reviews/create/1", "/festivals/enlist/1" })
	void testNoAccessAnonymous(String url) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().is3xxRedirection()).andExpect(redirectedUrlPattern("**/login"));
	}

	@WithMockUser(username = "testuser", roles = "USER")
	@ParameterizedTest
	@CsvSource({ "/festivals", "/festivals/enlist/1" })
	void testUserAccess(String url) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().isOk());
	}

	@WithMockUser(username = "testuser", roles = "USER")
	@ParameterizedTest
	@CsvSource({ "/festivals/create", "/festivals/edit/1" })
	void testUserNoAccessToAdminPages(String url) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().isForbidden());
	}

	@WithMockUser(username = "admin", roles = "ADMIN")
	@ParameterizedTest
	@CsvSource({ "/festivals/create", "/festivals/edit/1" })
	void testAdminAccess(String url) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().isOk());
	}

	@WithMockUser(username = "admin", roles = "ADMIN")
	@ParameterizedTest
	@CsvSource({ "/festivals/reviews/1", "/festivals/reviews/create/1", "/festivals/enlist/1" })
	void testAdminNoAccessToUserPages(String url) throws Exception {
		mockMvc.perform(get(url)).andExpect(status().isForbidden());
	}

}
