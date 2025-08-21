package com.springbootcrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.springbootcrud.custom.exception.BusinessException;
import com.springbootcrud.entity.User;
import com.springbootcrud.repository.UserRepository;

@Service
public class UserService {

	private UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	// Create
	
	public User saveUser(User user) {
		
		try {
             if(user.getName().isEmpty() || user.getName().length()==0) {
            	 throw new BusinessException("ILM_2","Name is empty");
             }
             return userRepository.save(user);
		}catch(BusinessException e) {
			throw e;
		}
		catch ( IllegalArgumentException e) {
			// TODO: handle exception
			throw new BusinessException("ILM_3","given emply is null"+ e.getMessage());
		} catch(Exception e) {
		      throw new BusinessException("ILM_50","Something went wrong. Please try again later."+ e.getMessage());
		}
		
	}
	
	//Get ALL
	
	public List<User> getAll(){
		
		return userRepository.findAll();
	}
	
	//Get by id
	
	public Optional<User> getById(Integer userId){
		
		try {
			Optional<User> user = userRepository.findById(userId);
			if(user.isEmpty()) {
				throw new BusinessException("ILM_76","This is not in our registory.");
			}
			return user;
		}catch(BusinessException e) {
			throw e;
		}
		catch (Exception e) {
			// TODO: handle exception
			throw new BusinessException("ILM_50","Something went wrong "+e.getMessage());
		}
	}
	
	// Update
	public Optional<User> updateUser(Integer userId, User user) {
	    return userRepository.findById(userId)
	            .map(m -> {
	                m.setName(user.getName());
	                m.setEmail(user.getEmail());
	                m.setAge(user.getAge());
	                return userRepository.save(m);
	            });
	}

	// delete
	
	public void deleteUser(Integer userId) {
		
		userRepository.deleteById(userId);
	}
	
	
	
	
}
