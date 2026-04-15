package com.academicportal.circular.repository;

import com.academicportal.circular.model.Circular;
import com.academicportal.circular.model.CircularTargetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CircularRepository extends JpaRepository<Circular, Long> {

    @Query("""
            select c from Circular c
            where c.published = true and (
                c.targetType = com.academicportal.circular.model.CircularTargetType.ALL
                or (c.targetType = com.academicportal.circular.model.CircularTargetType.YEAR and c.targetYear = :year)
                or (c.targetType = com.academicportal.circular.model.CircularTargetType.STUDENT and c.targetStudent.id = :studentId)
            )
            order by c.createdAt desc
            """)
    List<Circular> findForStudent(@Param("studentId") Long studentId, @Param("year") Integer academicYear);
}

