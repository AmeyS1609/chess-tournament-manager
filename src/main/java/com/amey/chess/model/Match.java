package com.amey.chess.model;

import java.util.Objects;


public class Match{
    private final int id;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private MatchResult result;

    public Match(int id, Player whitePlayer, Player blackPlayer){
        if(id<=0){
            throw new IllegalArgumentException("Invalid ID!");
        }
        if(whitePlayer==null){
            throw new IllegalArgumentException("Invalid White player!");
        }
        if(blackPlayer==null){
            throw new IllegalArgumentException("Invalid Black player!");
        }
        if(whitePlayer.equals(blackPlayer)){
            throw new IllegalArgumentException("A player cannot play themselves!");
        }
        this.id=id;
        this.whitePlayer=whitePlayer;
        this.blackPlayer=blackPlayer;
        this.result=MatchResult.PENDING;
    }

    public int getId(){
        return this.id;
    }

    public Player getWhitePlayer(){
        return this.whitePlayer;
    }

    public Player getBlackPlayer(){
        return this.blackPlayer;
    }

    public MatchResult getResult(){
        return this.result;
    }

    public String getResultNotation(){
        return this.result.getNotation();
    }

    public void setResult(MatchResult result){
        if(result==null){
            throw new IllegalArgumentException("Invalid Result!");
        }
        this.result=result;
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof Match)) return false;
        Match m = (Match)o;
        return this.id==m.id;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

    @Override
    public String toString(){
        return (this.whitePlayer.getName()+" "+this.result.getNotation()+" "+this.blackPlayer.getName());
    }
}