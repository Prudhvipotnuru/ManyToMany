package com.prudhvi.manytomany.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prudhvi.manytomany.model.Role;

public interface RoleRepo extends JpaRepository<Role, Integer>{

}
