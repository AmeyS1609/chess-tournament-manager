package com.amey.chess.strategy;

import java.util.List;

import com.amey.chess.model.Match;
import com.amey.chess.model.Tournament;

public interface PairingStrategy{
    List<Match> generatePairings(Tournament tournament, int roundNumber);
}