package main.java.com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequest {

    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotNull(message = "age cannot be null")
    @Min(value = 1, message = "age must be greater than 0")
    @Max(value = 150, message = "age must be less than or equal to 150")
    private Integer age;

    @NotBlank(message = "gender cannot be blank")
    private String gender;

    @NotBlank(message = "className cannot be blank")
    private String className;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
