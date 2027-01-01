package com.amey.chess.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Tournament{
    private final int id;
    private final String name;
    private int totalRounds;
    private List<Player>players;

    public Tournament(int id,String name,int totalRounds){
        if(id<=0||totalRounds<=0){
            throw new IllegalArgumentException("Invalid ID or Number of Rounds!");
        }
        if(name==null||name.isBlank()){
            throw new IllegalArgumentException("Invalid Name!");
        }
        this.id=id;
        this.name=name;
        this.totalRounds=totalRounds;
        this.players= new ArrayList<Player>();
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public int getTotalRounds(){
        return this.totalRounds;
    }

    public List<Player> getPlayers(){
        return List.copyOf(players);
    }

    public void setTotalRounds(int totalRounds){
        if(totalRounds<=0){
            throw new IllegalArgumentException("Invalid number of Rounds");
        }
        this.totalRounds=totalRounds;
    }

    public void registerPlayer(Player player){
        if(player == null){
            throw new IllegalArgumentException("Invalid Player!");
        }
        if(players.contains(player)){
            throw new IllegalArgumentException("Player already exists!");
        }
        this.players.add(player);
    }

    public void removePlayer(Player player){
        if(players.isEmpty()){
            throw new IllegalArgumentException("The Tournament has no players!");
        }
        if(!players.contains(player)){
            throw new IllegalArgumentException("The player does not exist!");
        }
        this.players.remove(player);
    }

    public int getPlayerCount(){
        return players.size();
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof Tournament)) return false;
        Tournament t = (Tournament)o;
        return t.id==this.id;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.id);
    }

    @Override
    public String toString(){
        return ("ID: "+this.id+" Name: "+this.name+" Total Rounds: "+this.totalRounds+" Total Players: "+this.getPlayerCount());
    }
}