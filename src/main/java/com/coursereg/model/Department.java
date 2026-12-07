package com.coursereg.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name="departments")

public class Department {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false, unique = true)
    private String name;

    @Column(name="title", nullable = false)
    private String title;

    @OneToMany(mappedBy="department", cascade=CascadeType.ALL)
    private List<Course> courses = new ArrayList<>();


    public Department()
    {

    }

    public Department(String name, String title)
    {
        this.name = name;
        this.title = title;
    }

    public Long getId()
    {
        return this.id;
    }
    public void setTitle(String Title)
    {
        this.title = Title;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course c)
    {
        courses.add(c);
        c.setDepartment(this);
    }

    public void printDetails()
    {
        System.out.println("Id: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Title: " + this.title);
        System.out.println("Assigned Courses:-> ");
        for(Course course : courses)
        {
            System.out.println("Course Code: " + course.getCode() + "   |   Course Title: "+ course.getTitle());
        }
        System.out.println();
    }
}
