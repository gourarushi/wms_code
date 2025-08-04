package com.example.picking.model;

public class Article {
    public String id;
    public String name;
    public Article() {
    	// TODO Auto-generated constructor stub
    }
    public Article(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {  
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
