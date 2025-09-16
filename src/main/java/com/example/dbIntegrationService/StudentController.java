package com.example.dbIntegrationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private MongoStudentRepository mongoRepo;

    @Autowired
    private MySQLStudentRepository mysqlRepo;

    // Insert into MongoDB
    @PostMapping("/mongo")
    public MongoStudent addStudentToMongo(@RequestBody MongoStudent student) {
        return mongoRepo.save(student);
    }

    // Get all students from MongoDB
    @GetMapping("/mongo")
    public List<MongoStudent> getAllMongoStudents() {
        return mongoRepo.findAll();
    }

    // Sync Mongo → MySQL
    @PostMapping("/sync")
    public String syncMongoToMySQL() {
        List<MongoStudent> mongoStudents = mongoRepo.findAll();
        for (MongoStudent s : mongoStudents) {
            MySQLStudent mysqlStudent = new MySQLStudent();
            mysqlStudent.setId(s.getId());
            mysqlStudent.setName(s.getName());
            mysqlStudent.setAge(s.getAge());
            mysqlRepo.save(mysqlStudent);
        }
        return "Data synced from MongoDB to MySQL!";
    }
}
