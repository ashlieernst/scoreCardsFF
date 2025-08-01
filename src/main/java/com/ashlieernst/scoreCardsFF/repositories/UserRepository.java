package com.ashlieernst.scoreCardsFF.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.ashlieernst.scoreCardsFF.models.User;

public interface UserRepository extends CrudRepository<User,Long> {
	
	Optional<User> findByEmail(String email);


}
