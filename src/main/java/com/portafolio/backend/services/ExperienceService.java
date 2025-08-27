package com.portafolio.backend.services;

import com.portafolio.backend.models.ExperienceModel;
import com.portafolio.backend.repositories.IExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class ExperienceService {

    @Autowired
    IExperienceRepository experienceRepository;

    public ArrayList<ExperienceModel> getExperiencies(){
        return (ArrayList<ExperienceModel>) experienceRepository.findAll();
    }

    public ExperienceModel saveExperience(ExperienceModel experience){
        return experienceRepository.save(experience);
    }

    public Optional <ExperienceModel> getById(Long id) {
        return experienceRepository.findById(id);
    }

    public ExperienceModel update(ExperienceModel request, Long id) {
        ExperienceModel experience = experienceRepository.findById(id).get();

        experience.setDescription(request.getDescription());
        experience.setCompanyName(request.getCompanyName());
        experience.setOcupation(request.getOcupation());
        experience.setPathCompanyIcon(request.getPathCompanyIcon());
        experience.setStartDate(request.getStartDate());
        experience.setEndDate(request.getEndDate());

        return experience;
    }

    public Boolean delete(Long id) {
        try {
            experienceRepository.deleteById(id);

            return true;
        } catch(Exception e){
            return false;
        }
    }
}
