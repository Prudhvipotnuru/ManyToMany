package com.prudhvi.manytomany.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prudhvi.manytomany.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
