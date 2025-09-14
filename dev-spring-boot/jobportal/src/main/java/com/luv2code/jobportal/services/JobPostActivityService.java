package com.luv2code.jobportal.services;

import com.luv2code.jobportal.entity.*;
import com.luv2code.jobportal.repository.JobPostActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class JobPostActivityService {

    private final JobPostActivityRepository jobPostAcivityRepository;

    @Autowired
    public JobPostActivityService(JobPostActivityRepository jobPostAcivityRepository) {
        this.jobPostAcivityRepository = jobPostAcivityRepository;
    }

    public JobPostActivity addNew(JobPostActivity jobPostActivity){
        return jobPostAcivityRepository.save(jobPostActivity);
    }


    public List<RecruiterJobsDtos> getRecruiterJobs(int recruiter){

        List<IRecruiterJobs> recruiterJobsDtos = jobPostAcivityRepository.getRecruiterJobs(recruiter);
        List<RecruiterJobsDtos> recruiterJobsDtosList = new ArrayList<>();

        for (IRecruiterJobs rec : recruiterJobsDtos){
            JobLocation loc = new JobLocation(rec.getLocationId(),rec.getCity(),rec.getState(),rec.getCountry());
            JobCompany comp = new JobCompany(rec.getCompanyId(), rec.getName(), "");
            recruiterJobsDtosList.add(new RecruiterJobsDtos(rec.getTotalCandidates(),rec.getJob_post_id(),rec.getJob_title(),loc,comp));

        }

        return recruiterJobsDtosList;
    }

    public JobPostActivity getOne(int id) {

        return jobPostAcivityRepository.findById(id).orElseThrow(() -> new RuntimeException("Job Not Found!"));
    }

    public List<JobPostActivity> getAll() {
        return jobPostAcivityRepository.findAll();
    }

    public List<JobPostActivity> search(String job, String location, List<String> type,
                                        List<String> remote, LocalDate searchDate) {

            return Objects.isNull(searchDate) ? jobPostAcivityRepository.searchWithoutDate(job,location,remote,type):
                    jobPostAcivityRepository.search(job,location,remote,type,searchDate);
    }
}
