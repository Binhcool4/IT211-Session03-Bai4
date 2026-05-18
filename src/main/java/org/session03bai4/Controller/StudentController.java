package org.session03bai4.Controller;

import org.session03bai4.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @GetMapping(
            value = "/sudent",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public List<Student> getStudent() {

        return List.of(
                new Student("SV001", "Nguyen Van A", 8.5),
                new Student("SV002", "Tran Thi B", 7.8),
                new Student("SV003", "Le Van C", 9.2)
        );
    }
}
