package com.pratifolio.JobApp.controller;

import com.pratifolio.JobApp.model.JobPost;
import com.pratifolio.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping("/jobPosts")
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();
    }

//    @GetMapping("/jobPost/{postId}")
//    public JobPost getJob(@PathVariable("postId") int postId) {
//        return service.getJob(postId);
//    }

    @GetMapping("/jobPost")
    public JobPost getJob(@RequestParam("postId") int postId) {
        return service.getJob(postId);
    }

    @GetMapping("/jobPost/keyword")
    public List<JobPost> searchByKeyword(@RequestParam("keyword") String keyword) {
        return service.search(keyword);
    }

    @PostMapping("/jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost) {
        service.addJobPost(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("/jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("/jobPost/{postId}")
    public String deleteJob(@PathVariable("postId") int postId) {
        service.deleteJob(postId);
        if (service.getJob(postId) == null)
            return "Success";
        return "Failed";
    }

    @PostMapping("/load")
    public String loadJobs() {
        service.load();

        return "Success";
    }
}
