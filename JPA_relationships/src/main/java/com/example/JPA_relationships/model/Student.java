package com.example.JPA_relationships.model;

import jakarta.persistence.*;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor


@Entity
public class Student {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private long  id;

    private String name;
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "dept_id" )
    private  Department department;
}
