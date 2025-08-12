package com.phoenix.taxi_booking.repository;

import com.phoenix.taxi_booking.enums.Gender;
import com.phoenix.taxi_booking.models.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {

    List<Customer> findByName(String name);

    @Query("SELECT c From Customer c where c.gender=:gender AND c.age>:age")//HQL
    List<Customer>findByGenderAndAge(@Param("gender")Gender gender, @Param("age") int age);
    Optional<Customer> findByUsername(String username);

//    @Query(value = "SELECT * From Customer c where c.gender=gender AND c.age>age",nativeQuery = true)//SQL
//    List<Customer>findByGenderAndAge(@Param("gender")String gender, @Param("age") int age);
}
