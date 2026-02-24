package com.example.tripeasy1.repository;

import com.example.tripeasy1.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Integer> {   // JpaRepository<{Entity}, {PrimaryKey_DataType}>

    Driver findByEmailId(String emailId);

    @Query(value = "select * from driver where cab_id = :cabId", nativeQuery = true)
    Driver getDriverByCabId (@Param("cabId") int cabId);

}
