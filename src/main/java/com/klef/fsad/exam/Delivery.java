package com.klef.fsad.exam;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Delivery 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private Date date;
    private String status;

    public Delivery() {}

    public Delivery(String name, Date date, String status) 
    {
        this.name = name;
        this.date = date;
        this.status = status;
    }
}
