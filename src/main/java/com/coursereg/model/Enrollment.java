package com.coursereg.model;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollment")
public class Enrollment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="semester", nullable = false)
    private String Semester;

    @Column(name="grade", nullable = true, )

}
