package com.pratifolio.JobApp.service;

import com.pratifolio.JobApp.model.JobPost;
import com.pratifolio.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    public JobRepo repo;

    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();

    }

    public void addJobPost(JobPost jobPost) {
        repo.addJobPost(jobPost);

    }

    public JobPost getJob(int postId) {
        return repo.getJob(postId);
    }
}
