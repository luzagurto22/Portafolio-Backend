package com.portafolio.backend.repositories;

import com.portafolio.backend.models.ExperienceModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IExperienceRepository extends JpaRepository<ExperienceModel, Long> {
}
