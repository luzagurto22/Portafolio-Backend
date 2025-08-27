package com.portafolio.backend.controllers;

import com.portafolio.backend.models.ExperienceModel;
import com.portafolio.backend.services.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/experience")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @GetMapping
    public ArrayList<ExperienceModel> getExperiencies() {
        return this.experienceService.getExperiencies();
    }

    @PostMapping
    public ExperienceModel saveExperience(@RequestBody ExperienceModel experience) {
        return this.experienceService.saveExperience(experience);
    }

    @GetMapping(path = "/{id}")
    public Optional<ExperienceModel> getExperienceById(@PathVariable Long id) {
        return this.experienceService.getById(id);
    }

    @PutMapping(path = "/{id}")
    public ExperienceModel updateExperience(@RequestBody ExperienceModel request, @PathVariable("id") Long id) {
        return this.experienceService.update(request, id);
    }

    @DeleteMapping(path = "/{id}")
    public String deleteExperience(@PathVariable("id") Long id) {
        boolean ok = this.experienceService.delete(id);

        if(ok) {
            return "Experience has been deleted successfully.";
        } else {
            return "Error, there was a problem deleting the experience.";
        }
    }
}
