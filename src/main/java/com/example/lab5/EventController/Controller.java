package com.example.lab5.EventController;

import com.example.lab5.Api.ApiResponse;
import com.example.lab5.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class Controller {
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event){
        events.add(event);
        return new ApiResponse("A new event has been added successfully.");
    }

    @GetMapping("/display")
    public ArrayList<Event> displayEvents(){
        return events;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event event){
        events.set(index, event);
        return new ApiResponse("Event data has been updated successfully.");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        events.remove(index);
        return new ApiResponse("Event data has been removed successfully.");
    }

    @PutMapping("/update-capacity/{index}/{capacity}")
    public ApiResponse changeEventCapacity(@PathVariable int index, @PathVariable int capacity){
        if (capacity >= 0) {
            events.get(index).setCapacity(capacity);
            return new ApiResponse("Event capacity has been updated successfully.");
        }
        return new ApiResponse("Capacity value is invalid, it must be 0 or greater.\nThe Event capacity has not been changed.");
    }

    @GetMapping("search-by-id/{ID}")
    public Event searchEventByID(@PathVariable String ID) {
        for (Event event: events){
            if (event.getID().equals(ID)){
                return event;
            }
        }
        return null;
    }
}
