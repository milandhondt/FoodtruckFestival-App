package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import domain.Standhouder;
import repository.StandhouderRepository;

public class StandhouderServiceImpl implements StandhouderService {

	@Autowired
	private StandhouderRepository standhouderRepository;

	@Override
	public List<Standhouder> getAllStandhouders() {
		return standhouderRepository.findAll();
	}

}
