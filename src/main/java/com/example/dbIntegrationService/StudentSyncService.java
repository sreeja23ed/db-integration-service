package com.example.dbIntegrationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentSyncService {

    @Autowired
    private MongoStudentRepository mongoRepo;

    @Autowired
    private MySQLStudentRepository mysqlRepo;

    // Copy all students from MongoDB to MySQL
    public void syncStudents() {
        List<MongoStudent> mongoStudents = mongoRepo.findAll();
        for (MongoStudent m : mongoStudents) {
            MySQLStudent s = new MySQLStudent(
                    m.getId(),
                    m.getName(),
                    m.getAge(),
                    m.getEmail()
            );
            mysqlRepo.save(s);
        }
    }
}
