package com.vc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vc.entity.CustomerAccountDetails;

@Repository
public interface BankRepository extends JpaRepository<CustomerAccountDetails,Long> {

}
