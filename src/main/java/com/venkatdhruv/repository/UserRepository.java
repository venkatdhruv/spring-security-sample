package com.venkatdhruv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.venkatdhruv.entity.User;

@EnableJpaRepositories
public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUserName(String userName);

}
