package com.Aditya.jobms.job;

import com.Aditya.jobms.dto.JobDto;

import java.util.List;

public interface JobService {
    List<JobDto> findAll();

    void createJob(Job job);

    JobDto getJobById(Long id);

    boolean deleteJobById(Long id);

    boolean updateJob(Long id, Job updatedJob);
}
