package com.example.tripeasy1.repository;

import com.example.tripeasy1.Enum.Gender;
import com.example.tripeasy1.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    List<Customer> findByGender(Gender gender);

    List<Customer> findByGenderAndAge(Gender gender, int age);

    //@Query("select c from Customer c where c.gender = :gender and c.age > :age")  // HQL -> hibernate
    //List<Customer> findByGenderAndAgeGreaterThan(Gender gender, int age);
    // sql dont have enum so There is no Gender data type so we need to take it as string
    @Query(value = "select * from customer  where gender = :gender and age > :age", nativeQuery = true)
    List<Customer> findByGenderAndAgeGreaterThan(String gender, int age);
}
