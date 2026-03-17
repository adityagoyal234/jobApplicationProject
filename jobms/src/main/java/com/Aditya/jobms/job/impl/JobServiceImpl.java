package com.Aditya.jobms.job.impl;


import com.Aditya.jobms.clients.CompanyClient;
import com.Aditya.jobms.clients.ReviewClient;
import com.Aditya.jobms.dto.JobDto;
import com.Aditya.jobms.external.Company;
import com.Aditya.jobms.external.Review;
import com.Aditya.jobms.job.Job;
import com.Aditya.jobms.job.JobRepository;
import com.Aditya.jobms.job.JobService;
import com.Aditya.jobms.job.mapper.JobMapper;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CompanyClient companyClient;
    private final ReviewClient reviewClient;

    int attempt = 0;


    public JobServiceImpl(JobRepository jobRepository,
                          CompanyClient companyClient,
                          ReviewClient reviewClient
    ) {
        this.companyClient = companyClient;
        this.jobRepository = jobRepository;
        this.reviewClient = reviewClient;
    }

    @Override
    @CircuitBreaker(name = "companyBreaker",
            fallbackMethod = "companyBreakerFallback")
    @Retry(name = "companyBreaker",
            fallbackMethod = "companyBreakerFallback")
    @RateLimiter(name = "companyBreaker",
            fallbackMethod = "companyBreakerFallback")
    public List<JobDto> findAll() {
        System.out.println("Attempt: " + ++attempt);
        List<Job>jobs = jobRepository.findAll();
        return jobs.stream().map(this::convertJobToDto).toList();
    }

    public List<String> companyBreakerFallback(Exception e){
        List<String> list = new ArrayList<>();
        list.add("Dummy");
        return list;
    }

    private JobDto convertJobToDto(Job job){
        if(job == null)return null;

        Company company = companyClient.getCompany(job.getCompanyId());
        List<Review> reviews = reviewClient.getReviewsByCompanyId(job.getCompanyId());

        return  JobMapper.mapToJobWithCompanyDto(job,company,reviews);
    }

    @Override
    public void createJob(Job job) {
        jobRepository.save(job);
    }

    @Override
    public JobDto getJobById(Long id) {
        Job job =  jobRepository.findById(id).orElse(null);
        return convertJobToDto(job);
    }

    @Override
    public boolean deleteJobById(Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return true;
        }
        return false;
    }


    @Override
    public boolean updateJob(Long id, Job updatedJob) {
        Optional<Job> jobOptional = jobRepository.findById(id);
        if (jobOptional.isPresent()) {
            Job job = jobOptional.get();

            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setMaxSalary(updatedJob.getMaxSalary());
            job.setLocation(updatedJob.getLocation());

            jobRepository.save(job);
            return true;
        }
        return false;
    }



}
