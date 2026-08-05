package com.example.tourismapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class TourismController {
    @Autowired
    TourismService service;

    @GetMapping("/tourisms")
    public List<Tourism> getAllTourisms(){
        return service.getTourisms();
    }

//    @PostMapping("/tourisms")
//    public Tourism addTourism(@RequestBody Tourism tourism) {
//        return service.saveTourism(tourism);
//    }
//
//    @PutMapping("/tourisms")
//    public Tourism updateTourism(@RequestBody Tourism tourism) {
//        return service.updateTourism(tourism);
//    }
//
//    @GetMapping("/tourisms/{tourismId}")
//    public Tourism getATourism(@PathVariable String tourismId){
//        return service.getATourism(tourismId);
//    }
//
//    @DeleteMapping("/tourisms/{tourismId}")
//    public void deleteATourism(@PathVariable String tourismId){
//        service.deleteTourism(tourismId);
//    }
//
//    @DeleteMapping("/tourisms")
//    public void deleteAllTourisms(){
//        service.deleteTourismAll();
//    }
}
