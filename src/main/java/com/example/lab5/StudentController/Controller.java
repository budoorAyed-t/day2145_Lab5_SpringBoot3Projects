package com.example.lab5.StudentController;

import com.example.lab5.Api.ApiResponse;
import com.example.lab5.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class Controller {
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Student> firstHonor = new ArrayList<>();
    ArrayList<Student> secondHonor = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student){
        students.add(student);
        System.out.print("add student method");
        return new ApiResponse("A new student has been added successfully.");
    }

    @GetMapping("/display")
    public ArrayList<Student> displayStudents(){
        return students;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student student){
        students.set(index, student);
        return new ApiResponse("Student data has been updated successfully.");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        students.remove(index);
        return new ApiResponse("Student data has been removed successfully.");
    }

    @PostMapping("/classify")
    public ApiResponse categoryStudents(){
        for (int i = 0; i < students.size(); i++){
            if (students.get(i).getGPA() >= 4.75){
                firstHonor.add(students.get(i));
            }
            else if (students.get(i).getGPA() >= 4.5){
                secondHonor.add(students.get(i));
            }
        }
        return new ApiResponse("The classification of students based on honors has been completed.");
    }

    @GetMapping("/gpa-larger-than-average")
    public ArrayList<Student> studentsWithGPAGreaterThanAvr(){
        ArrayList<Student> studentsList = new ArrayList<>();
        double GPAAvr = GPAAvr();
        for (Student student: students){
            if (student.getGPA() > GPAAvr){
                studentsList.add(student);
            }
        }
        return studentsList;
    }

    private double GPAAvr(){
        double sum = 0;
        for (Student student: students){
            sum += student.getGPA();
        }
        return sum/students.size();
    }
}
