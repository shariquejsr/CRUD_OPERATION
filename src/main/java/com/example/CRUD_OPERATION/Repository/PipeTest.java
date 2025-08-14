package com.example.CRUD_OPERATION.Repository;

import com.example.CRUD_OPERATION.Entity.PipeTestReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PipeTest extends JpaRepository<PipeTestReport,Integer> {
    Optional<PipeTestReport> findByLocation(String location);
    // void deleteBySupervisorNameAndLocation(String name, String location);
    void deleteByNameAndLocation(String name, String location);

}
