package com.examly.springapp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Requirement;

@Repository
public interface RequirementRepo extends JpaRepository<Requirement, Long> {
    @Query("select r from Requirement r where r.trainer.trainerId=?1")
    public List<Requirement> requirements(long trainerId);

    public Requirement findByTitle(String title);
}