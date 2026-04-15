package com.academicportal.results.repository;


import com.academicportal.results.models.AcademicResultItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcademicResultItemRepository extends JpaRepository<AcademicResultItem, Long> {
}
