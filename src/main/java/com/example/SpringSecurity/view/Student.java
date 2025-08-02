package com.example.SpringSecurity.view;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "student")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("Roll_Num")
    @Column(name = "roll_no")
    private Integer rollNo;

    @JsonProperty("Name")
    @Column(name = "name")
    private  String name;

    @JsonProperty("Marks")
    @Column(name = "marks")
    private Integer marks;

}
