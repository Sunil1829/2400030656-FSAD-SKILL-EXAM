package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="movie")
public class Movie
{
@Id
@Column(name="id")
private int id;

@Column(name="name")
private String name;

@Column(name="date")
private String date;

@Column(name="status")
private String status;

public Movie(){}

public int getId(){ return id;}
public void setId(int id){this.id=id;}

public String getName(){return name;}
public void setName(String name){this.name=name;}

public String getDate(){return date;}
public void setDate(String date){this.date=date;}

public String getStatus(){return status;}
public void setStatus(String status){this.status=status;}
}