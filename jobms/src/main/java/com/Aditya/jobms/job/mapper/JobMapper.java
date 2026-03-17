package com.Aditya.jobms.job.mapper;

import com.Aditya.jobms.dto.JobDto;
import com.Aditya.jobms.external.Company;
import com.Aditya.jobms.external.Review;
import com.Aditya.jobms.job.Job;

import java.util.List;

public class JobMapper {
    public static JobDto mapToJobWithCompanyDto(Job job,
                                                Company company,
                                                List<Review> reviews
                                                ){
        JobDto dto = new JobDto();
        dto.setId(job.getId());
        dto.setDescription(job.getDescription());
        dto.setLocation(job.getLocation());
        dto.setTitle(job.getTitle());
        dto.setMinSalary(job.getMinSalary());
        dto.setMaxSalary(job.getMaxSalary());
        dto.setCompany(company);
        dto.setReviews(reviews);

        return dto;
    }
}
