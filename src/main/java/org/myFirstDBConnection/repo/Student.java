package org.myFirstDBConnection.repo;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
     private int id;
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    @Column(name = "math_marks", nullable = false)
    private int math_marks;
    @Column(name = "science_marks", nullable = false)
    private int science_marks;
    @Column(name = "social_marks", nullable = false)
    private int social_marks;

    public Student(String name, int math_marks, int science_marks, int social_marks) {
        this.name = name;
        this.math_marks = math_marks;
        this.science_marks = science_marks;
        this.social_marks = social_marks;
    }


}
