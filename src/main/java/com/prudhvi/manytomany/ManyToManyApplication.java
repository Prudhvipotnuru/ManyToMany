package com.prudhvi.manytomany;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.prudhvi.manytomany.model.Role;
import com.prudhvi.manytomany.model.User;
import com.prudhvi.manytomany.repos.RoleRepo;
import com.prudhvi.manytomany.repos.UserRepo;

@SpringBootApplication
public class ManyToManyApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ManyToManyApplication.class, args);
		UserRepo urepo = context.getBean(UserRepo.class);
		RoleRepo repo = context.getBean(RoleRepo.class);
		
		Role r=new Role();
		r.setRoleName("ASE");
		
		User user=new User();
		user.setUserName("prudhvi");
		user.setGender("male");
		user.setRoles(Arrays.asList(r));
		
		r.setUsers(Arrays.asList(user));
		
		repo.save(r);
	}

}
