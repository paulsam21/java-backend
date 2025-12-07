package com.example.rest_api;

import com.example.rest_api.model.JobPost;
import com.example.rest_api.service.Jobservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")  /*this is for accepting the request from the react */
public class jobController {

    @Autowired
    private Jobservice jobservice;


    @GetMapping("jobpost")
    public List<JobPost> jobdetails(){   /*this method is for fetching all jobs from the repo*/
        return jobservice.jobsret();
    }

    @GetMapping("jobid/{id}")
    public JobPost jobid(@PathVariable int id){   /*this method if for fetching the job by the id */
        return jobservice.uniquejob(id);
    }

    @PostMapping("addjob")
    public JobPost Addjob(@RequestBody JobPost job){   /*this  method is for adding the job in repo layer*/
        jobservice.AddJob(job);
        return jobservice.uniquejob(job.getPostId());
    }

    @PutMapping("update")
    public JobPost Updatejob(@RequestBody JobPost jobpost){   /*this  method is for updating the job in repo layer*/
        jobservice.updatejob(jobpost);
        return jobservice.uniquejob(jobpost.getPostId());
    }

    @DeleteMapping("delete/{id}")
    public String Deletejob(@PathVariable int id){  /*this method is for deleting the job based on id*/
        jobservice.deletejob(id);
        return "successfully deleted";
    }

    @GetMapping("load")
    public String loaddata(){
        return jobservice.loaddata();
    }

    @GetMapping("jobpost/keyword/{key}")
    public List<JobPost> searchjob(@PathVariable String key){
        return jobservice.search(key,key);
    }
}
