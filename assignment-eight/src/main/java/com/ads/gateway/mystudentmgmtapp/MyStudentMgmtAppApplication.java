package com.ads.gateway.mystudentmgmtapp;

import com.ads.gateway.mystudentmgmtapp.Model.Classroom;
import com.ads.gateway.mystudentmgmtapp.Model.Student;
import com.ads.gateway.mystudentmgmtapp.Model.Transcript;
import com.ads.gateway.mystudentmgmtapp.Repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;


@SpringBootApplication
public class MyStudentMgmtAppApplication implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public MyStudentMgmtAppApplication(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyStudentMgmtAppApplication.class, args);
    }

    public Student saveStudent(Student student) {
        Student saved = studentRepository.save(student);
        System.out.println("Saved successfully: " + saved);
        return saved;
    }

    @Override
    public void run(String... args) {

        Student s1 = new Student(
                "000-61-0001",
                "Anna",
                "Lynn",
                "Smith",
                3.45,
                LocalDate.of(2019, 5, 24));

        Transcript t1 = new Transcript("BS Computer Science");
        s1.setTranscript(t1);

        Classroom c1 = new Classroom("McLaughlin building", "M105");
        s1.setClassroom(c1);

        saveStudent(s1);

        System.out.println("Total students in database: " + studentRepository.count());
    }
}
