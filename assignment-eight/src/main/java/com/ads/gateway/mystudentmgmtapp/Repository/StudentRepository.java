package com.ads.gateway.mystudentmgmtapp.Repository;


import com.ads.gateway.mystudentmgmtapp.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}