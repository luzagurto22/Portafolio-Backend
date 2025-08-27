package com.portafolio.backend.models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "EXPERIENCE")
public class ExperienceModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "n_id_experience")
    private Long idExperience;

    @Column(name="v_description")
    private String description;

    @Column(name="v_company_name")
    private String companyName;

    @Column(name = "d_start_date")
    private Date startDate;

    @Column(name = "d_end_date")
    private Date endDate;

    @Column(name = "v_ocupation")
    private String ocupation;

    @Column(name = "v_path_company_icon")
    private String pathCompanyIcon;

    @Column(name = "n_id_profile")
    private Long profileId;

    public Long getIdExperience() {
        return idExperience;
    }

    public void setIdExperience(Long idExperience) {
        this.idExperience = idExperience;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getOcupation() {
        return ocupation;
    }

    public void setOcupation(String ocupation) {
        this.ocupation = ocupation;
    }

    public String getPathCompanyIcon() {
        return pathCompanyIcon;
    }

    public void setPathCompanyIcon(String pathCompanyIcon) {
        this.pathCompanyIcon = pathCompanyIcon;
    }

    public Long getProfileId() {
        return profileId;
    }

    public void setProfileId(Long profileId) {
        this.profileId = profileId;
    }
}
