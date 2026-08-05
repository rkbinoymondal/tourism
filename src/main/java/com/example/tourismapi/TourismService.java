package com.example.tourismapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourismService {
    @Autowired
    TourismRepository repo;

    public List<Tourism> getTourisms(){
        return repo.findAll();
    }

//    public Tourism saveTourism(Tourism tour) {
//        return repo.save(tour);
//    }
//
//    public Tourism updateTourism(Tourism tour) {
//        return repo.save(tour);
//    }
//
//    public void deleteTourism(String tourId){
//        repo.deleteById(tourId);
//    }
//
//    public Tourism getATourism(String tourId){
//        return repo.findById(tourId).orElse(null);
//    }
//
//    public void deleteTourismAll(){
//        repo.deleteAll();
//    }
}
