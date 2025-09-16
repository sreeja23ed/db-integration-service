package com.example.dbIntegrationService;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MySQLStudentRepository extends JpaRepository<MySQLStudent, Long> {
}
