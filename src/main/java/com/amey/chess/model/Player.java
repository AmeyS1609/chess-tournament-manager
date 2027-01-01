package com.amey.chess.model;

import java.util.Objects;

public class Player{
    private int id;
    private String name;
    private int rating;

    public Player(int id, String name, int rating){
        if(id<=0 || rating<0){
            throw new IllegalArgumentException("Invalid id or rating!");
        }
        if(name == null|| name.isBlank()){
            throw new IllegalArgumentException("Invalid Name!");
        }
        this.id=id;
        this.name=name;
        this.rating=rating;
    }
    
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getRating(){
        return rating;
    }

    public void setRating(int rating){
        if(rating<0){
            throw new IllegalArgumentException("Invalid id or rating!");
        }
        this.rating=rating;
    }

    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(!(obj instanceof Player)) return false;
        Player p = (Player) obj;
        return Objects.equals(p.id, this.id);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }
    
    @Override
    public String toString(){
        return ("ID: "+id+" NAME: "+name+" Rating: "+rating);
    }
}