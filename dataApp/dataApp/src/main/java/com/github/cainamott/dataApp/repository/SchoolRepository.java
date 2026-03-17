package com.github.cainamott.dataApp.repository;

import com.github.cainamott.dataApp.models.SchoolData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<SchoolData, Integer> {
}
