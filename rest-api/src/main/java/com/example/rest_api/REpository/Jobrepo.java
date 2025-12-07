package com.example.rest_api.REpository;


import com.example.rest_api.model.JobPost;
import org.apache.catalina.valves.StuckThreadDetectionValve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Jobrepo extends JpaRepository <JobPost,Integer> {

//    @Query("SELECT s FROM JobPost s WHERE s.postProfile LIKE %:key1% OR s.postProfile LIKE %:key2%")
//    public List<JobPost> search(String key1,String key2);  /*this is one type we achieve with the help of the querry*/

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String key1, String key2);  /*this is for filtering based on keyword*/


}
