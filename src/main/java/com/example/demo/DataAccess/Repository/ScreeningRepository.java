package com.example.demo.DataAccess.Repository;

import com.example.demo.DataAccess.Entity.Screening;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
}
