package com.example.rest_api.service;



import com.example.rest_api.model.JobPost;
import com.example.rest_api.REpository.Jobrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class Jobservice {

    @Autowired
    private Jobrepo repo;



    public void AddJob(JobPost jobpost){
        repo.save(jobpost);
    }

    public List<JobPost> jobsret(){
        return repo.findAll();
    }

    public JobPost uniquejob(int jobid) {
        return repo.findById(jobid).orElse(new JobPost());
    }

    public void updatejob(JobPost jobpost) {
        repo.save(jobpost);
    }

    public void deletejob(int id) {

        repo.deleteById(id);
    }

    public String loaddata() {
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(

                new JobPost(1, "Java Full-Stack Developer",
                        "Hands-on experience in modern Java, Spring Boot microservices, and cloud-native development.",
                        2,
                        List.of("Java 21", "Spring Boot 3/4", "Microservices", "Docker", "Kubernetes", "PostgreSQL")),

                new JobPost(2, "Frontend Developer",
                        "Build high-performance web apps with modern frontend frameworks and state management.",
                        3,
                        List.of("HTML5", "CSS3", "JavaScript ES2023", "React 18", "Next.js 14", "Redux Toolkit")),

                new JobPost(3, "Data Scientist",
                        "Expertise in machine learning, deep learning, and data pipelines.",
                        4,
                        List.of("Python", "TensorFlow", "PyTorch", "Scikit-Learn", "Pandas", "MLOps", "AWS Sagemaker")),

                new JobPost(4, "Cloud / DevOps Engineer",
                        "Deploy and manage scalable cloud infrastructure with automation and CI/CD.",
                        5,
                        List.of("AWS", "Azure", "Docker", "Kubernetes", "Terraform", "CI/CD", "Linux", "GitHub Actions")),

                new JobPost(5, "Mobile App Developer",
                        "Develop next-generation cross-platform mobile apps using modern frameworks.",
                        3,
                        List.of("Flutter", "Dart", "React Native", "Android (Kotlin)", "iOS (SwiftUI)"))
        ));
        repo.saveAll(jobs);
        return "success";
    }

    public List<JobPost> search(String key1,String key2) {
        return repo.findByPostProfileContainingOrPostDescContaining(key1,key2);
    }
}
