package com.Aditya.jobms.job;

import com.Aditya.jobms.dto.JobDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<List<JobDto>> findAll(){
        return ResponseEntity.ok(jobService.findAll());
    }

    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>(
                "job added sucessfully",HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobDto> getJobById(@PathVariable Long id){
        JobDto dto =  jobService.getJobById(id);
        if(dto != null)
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id) {
        if (jobService.deleteJobById(id)) {
            return ResponseEntity.ok("Job deleted successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJob(
            @PathVariable Long id,
            @RequestBody Job updatedJob
            ){
        if (jobService.updateJob(id,updatedJob)) {
            return ResponseEntity.ok("Job updated successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found");
    }


}
