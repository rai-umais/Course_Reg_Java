package com.coursereg.model;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;

@Entity
@Table(name="courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false)
    private String code;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "credit_hours")
    private int creditHours;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Course() {

    }

    public Course(String code, String title, int CreditHours) {
        this.code = code;
        this.title = title;
        this.creditHours = CreditHours;
    }
    public Long getId(){ return this.id; }

    public String getCode() {
        return this.code;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCode(String code)
    {
        this.code = code;
    }

    public void setTitle(String Title)
    {
        this.title = Title;
    }

    public void setDepartment(Department d)
    {
        this.department = d;
    }


}
