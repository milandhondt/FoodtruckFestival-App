package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import domain.Standhouder;

public interface StandhouderRepository extends JpaRepository<Standhouder, Long> {

}
