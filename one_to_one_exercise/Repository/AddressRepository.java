package com.example.one_to_one_exercise.Repository;

import com.example.one_to_one_exercise.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {
    Address getAddressById(Integer id);
}
