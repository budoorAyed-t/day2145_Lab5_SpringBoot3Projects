package com.example.lab5.ProjectController;

import org.springframework.web.bind.annotation.*;
import com.example.lab5.Model.Project;
import com.example.lab5.Api.ApiResponse;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project-tracker")
public class Controller {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project project){
        projects.add(project);
        return new ApiResponse("A new project has been added successfully");
    }

    @GetMapping("/display")
    public ArrayList<Project> displayProjects(){
        return projects;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project project){
        projects.set(index, project);
        return new ApiResponse("Project data has been updated successfully.");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index){
        projects.remove(index);
        return new ApiResponse("Project data has been removed successfully.");
    }

    @PutMapping("/update-status/{index}")
    public ApiResponse changeProjectStatus(@PathVariable int index){
        projects.get(index).setStatus(!projects.get(index).isStatus());
        return new ApiResponse("Project status has been updated successfully.");
    }

    @GetMapping("/search-by-title/{title}")
    public Project searchByTitle(@PathVariable String title){
        for (Project project: projects){
            if (project.getTitle().equalsIgnoreCase(title)){
                return project;
            }
        }
        return null;
    }

    @GetMapping("/display-by-company/{company}")
    public ArrayList<Project> displayCompanyProjects(@PathVariable String company){
        ArrayList<Project> companyProjects = new ArrayList<>();
        for (Project project: projects){
            if (project.getCompanyName().equalsIgnoreCase(company)){
                companyProjects.add(project);
            }
        }
        return companyProjects;
    }
}
