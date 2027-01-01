package com.amey.chess.model;

import java.util.ArrayList;
import java.util.List;

public class Round{
    private final int roundNumber;
    private final List<Match> matches;

    public Round(int roundNumber){
        if(roundNumber<=0){
            throw new IllegalArgumentException("Invalid Round number!");
        }
        this.roundNumber=roundNumber;
        matches = new ArrayList<>();
    }

    public int getRoundNumber(){
        return this.roundNumber;
    }

    public List<Match> getMatches(){
        return List.copyOf(this.matches);
    }

    public void addMatch(Match match){
        if(match==null){
            throw new IllegalArgumentException("Invalid match!");
        }
        if(matches.contains(match)){
            throw new IllegalArgumentException("Match already exists!");
        }
        matches.add(match);
    }

    public void removeMatch(Match match){
        if(match==null){
            throw new IllegalArgumentException("Invalid match!");
        }
        if(!(matches.remove(match))){
            throw new IllegalArgumentException("Match does not exist!");
        }
        
    }

    public int getMatchCount(){
        return matches.size();
    }

    @Override
    public String toString(){
        return "Round No.: "+this.getRoundNumber()+" Total matches: "+this.getMatchCount();
    }
}