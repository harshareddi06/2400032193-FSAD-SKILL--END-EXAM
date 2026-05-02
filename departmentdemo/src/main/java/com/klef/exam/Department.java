package com.klef.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String status;

    @Temporal(TemporalType.DATE)
    private Date date;

    public Department(){}

    public Department(String name,String description,String status,Date date)
    {
        this.name=name;
        this.description=description;
        this.status=status;
        this.date=date;
    }

    public int getId()
    {
        return id;
    }
}