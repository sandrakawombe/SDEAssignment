package com.ads.gateway.eregister.repository;

import com.ads.gateway.eregister.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("select s from Student s where "
            + "lower(s.firstName) like lower(concat('%', :keyword, '%')) or "
            + "lower(s.lastName) like lower(concat('%', :keyword, '%')) or "
            + "lower(s.studentNumber) like lower(concat('%', :keyword, '%'))")
    List<Student> search(@Param("keyword") String keyword);
}