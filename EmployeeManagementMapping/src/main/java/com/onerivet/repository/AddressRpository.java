package com.onerivet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onerivet.model.entity.Address;

public interface AddressRpository extends JpaRepository<Address, Long>{

}
