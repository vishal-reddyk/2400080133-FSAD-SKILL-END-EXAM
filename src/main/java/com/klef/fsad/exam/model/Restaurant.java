package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "restaurant")
public class Restaurant 
{
    @Id
    private int rid;

    private String name;

    private LocalDate date;

    private String status;

    public Restaurant() {}

    public Restaurant(int rid, String name, LocalDate date, String status) 
    {
        this.rid = rid;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public int getRid() { return rid; }
    public void setRid(int rid) { this.rid = rid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}