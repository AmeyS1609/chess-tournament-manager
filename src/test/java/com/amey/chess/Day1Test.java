
package com.amey.chess;

import com.amey.chess.model.*;
import com.amey.chess.repository.Repository;
import com.amey.chess.strategy.PairingStrategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


// ==================== PLAYER TESTS ====================

class PlayerTest {

    @Test
    void testValidPlayer() {
        Player p = new Player(1, "Alex", 1500);

        assertEquals(1, p.getId());
        assertEquals("Alex", p.getName());
        assertEquals(1500, p.getRating());
    }

    @Test
    void testInvalidId() {
        assertThrows(IllegalArgumentException.class,
            () -> new Player(0, "Alex", 1500));

        assertThrows(IllegalArgumentException.class,
            () -> new Player(-1, "Alex", 1500));
    }

    @Test
    void testInvalidName() {
        assertThrows(IllegalArgumentException.class,
            () -> new Player(1, null, 1500));

        assertThrows(IllegalArgumentException.class,
            () -> new Player(1, "", 1500));

        assertThrows(IllegalArgumentException.class,
            () -> new Player(1, "   ", 1500));
    }

    @Test
    void testNegativeRating() {
        assertThrows(IllegalArgumentException.class,
            () -> new Player(1, "Alex", -1));
    }

    @Test
    void testRatingUpdate() {
        Player p = new Player(1, "Alex", 1500);

        p.setRating(1700);
        assertEquals(1700, p.getRating());

        p.setRating(0);
        assertEquals(0, p.getRating());
    }

    @Test
    void testInvalidRatingUpdatePreservesState() {
        Player p = new Player(1, "Alex", 1500);

        assertThrows(IllegalArgumentException.class,
            () -> p.setRating(-100));

        assertEquals(1500, p.getRating());
    }

    @Test
    void testEqualityAndHashCode() {
        Player a = new Player(1, "Alex", 1500);
        Player b = new Player(1, "Bob", 1800);
        Player c = new Player(2, "Alex", 1500);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(b, a);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertNotEquals(a, null);
        assertNotEquals(a, "Alex");
    }

    @Test
    void testHashCodeStableAfterRatingUpdate() {
        Player p = new Player(1, "Alex", 1500);
        int originalHash = p.hashCode();

        p.setRating(1900);

        assertEquals(originalHash, p.hashCode());
    }

    @Test
    void testToString() {
        Player p = new Player(1, "Alex", 1500);

        assertTrue(p.toString().contains("Alex"));
        assertTrue(p.toString().contains("1500"));
    }
}


// ================= TOURNAMENT TESTS ==================

class TournamentTest {

    private Tournament tournament;
    private Player player;

    @BeforeEach
    void setup() {
        tournament = new Tournament(1, "World Chess", 7);
        player = new Player(1, "Alex", 1500);
    }

    @Test
    void testTournamentCreation() {
        assertEquals(1, tournament.getId());
        assertEquals("World Chess", tournament.getName());
        assertEquals(7, tournament.getTotalRounds());
        assertEquals(0, tournament.getPlayerCount());
        assertTrue(tournament.getPlayers().isEmpty());
    }

    @Test
    void testInvalidConstructorArguments() {
        assertThrows(IllegalArgumentException.class,
            () -> new Tournament(0, "Chess", 7));

        assertThrows(IllegalArgumentException.class,
            () -> new Tournament(1, null, 7));

        assertThrows(IllegalArgumentException.class,
            () -> new Tournament(1, " ", 7));

        assertThrows(IllegalArgumentException.class,
            () -> new Tournament(1, "Chess", 0));

        assertThrows(IllegalArgumentException.class,
            () -> new Tournament(1, "Chess", -1));
    }

    @Test
    void testRegisterPlayer() {
        tournament.registerPlayer(player);

        assertEquals(1, tournament.getPlayerCount());
        assertTrue(tournament.getPlayers().contains(player));
    }

    @Test
    void testDuplicateRegistration() {
        tournament.registerPlayer(player);

        Player duplicate = new Player(1, "Bob", 1900);

        assertThrows(IllegalArgumentException.class,
            () -> tournament.registerPlayer(duplicate));

        assertEquals(1, tournament.getPlayerCount());
    }

    @Test
    void testNullRegistration() {
        assertThrows(IllegalArgumentException.class,
            () -> tournament.registerPlayer(null));

        assertEquals(0, tournament.getPlayerCount());
    }

    @Test
    void testRemovePlayer() {
        tournament.registerPlayer(player);
        tournament.removePlayer(player);

        assertEquals(0, tournament.getPlayerCount());
    }

    @Test
    void testRemoveNonexistentPlayer() {
        assertThrows(IllegalArgumentException.class,
            () -> tournament.removePlayer(player));

        tournament.registerPlayer(player);

        Player missing = new Player(2, "Bob", 1600);

        assertThrows(IllegalArgumentException.class,
            () -> tournament.removePlayer(missing));

        assertEquals(1, tournament.getPlayerCount());
    }

    @Test
    void testPlayerListProtection() {
        tournament.registerPlayer(player);

        List<Player> players = tournament.getPlayers();

        assertThrows(UnsupportedOperationException.class,
            () -> players.clear());

        assertEquals(1, tournament.getPlayerCount());
    }

    @Test
    void testPlayerListSnapshot() {
        tournament.registerPlayer(player);
        List<Player> snapshot = tournament.getPlayers();

        tournament.registerPlayer(
            new Player(2, "Bob", 1600));

        assertEquals(1, snapshot.size());
        assertEquals(2, tournament.getPlayerCount());
    }

    @Test
    void testUpdateRounds() {
        tournament.setTotalRounds(9);
        assertEquals(9, tournament.getTotalRounds());

        tournament.setTotalRounds(5);
        assertEquals(5, tournament.getTotalRounds());
    }

    @Test
    void testInvalidRoundUpdatePreservesState() {
        assertThrows(IllegalArgumentException.class,
            () -> tournament.setTotalRounds(0));

        assertThrows(IllegalArgumentException.class,
            () -> tournament.setTotalRounds(-2));

        assertEquals(7, tournament.getTotalRounds());
    }

    @Test
    void testEqualityAndHashCode() {
        Tournament other = new Tournament(1, "Other", 9);

        assertEquals(tournament, other);
        assertEquals(tournament.hashCode(), other.hashCode());

        int originalHash = tournament.hashCode();
        tournament.setTotalRounds(10);
        tournament.registerPlayer(player);

        assertEquals(originalHash, tournament.hashCode());

        assertNotEquals(tournament,
            new Tournament(2, "World Chess", 7));
    }

    @Test
    void testToString() {
        tournament.registerPlayer(player);

        String text = tournament.toString();

        assertTrue(text.contains("World Chess"));
        assertTrue(text.contains("Total Rounds: 7"));
        assertTrue(text.contains("Total Players: 1"));
    }
}


// ==================== MATCH TESTS ====================

class MatchTest {

    private Player white;
    private Player black;
    private Match match;

    @BeforeEach
    void setup() {
        white = new Player(1, "Alex", 1500);
        black = new Player(2, "Bob", 1600);
        match = new Match(1, white, black);
    }

    @Test
    void testMatchCreation() {
        assertEquals(1, match.getId());
        assertSame(white, match.getWhitePlayer());
        assertSame(black, match.getBlackPlayer());
    }

    @Test
    void testInvalidId() {
        assertThrows(IllegalArgumentException.class,
            () -> new Match(0, white, black));

        assertThrows(IllegalArgumentException.class,
            () -> new Match(-1, white, black));
    }

    @Test
    void testNullPlayers() {
        assertThrows(IllegalArgumentException.class,
            () -> new Match(1, null, black));

        assertThrows(IllegalArgumentException.class,
            () -> new Match(1, white, null));
    }

    @Test
    void testSelfPairing() {
        assertThrows(IllegalArgumentException.class,
            () -> new Match(1, white, white));
    }

    @Test
    void testLogicallyEqualPlayersCannotPlay() {
        Player duplicate = new Player(1, "Other", 2000);

        assertThrows(IllegalArgumentException.class,
            () -> new Match(1, white, duplicate));
    }

    @Test
    void testDefaultResult() {
        assertEquals(MatchResult.PENDING, match.getResult());
        assertEquals("-", match.getResultNotation());
    }

    @Test
    void testAllValidResults() {
        for (MatchResult result : MatchResult.values()) {
            match.setResult(result);

            assertEquals(result, match.getResult());
            assertEquals(result.getNotation(),
                         match.getResultNotation());
        }
    }

    @Test
    void testNullResultPreservesState() {
        match.setResult(MatchResult.WHITE_WIN);

        assertThrows(IllegalArgumentException.class,
            () -> match.setResult(null));

        assertEquals(MatchResult.WHITE_WIN,
                     match.getResult());
    }

    @Test
    void testEqualityAndHashCode() {
        Match other = new Match(1, black, white);

        assertEquals(match, other);
        assertEquals(match.hashCode(), other.hashCode());

        assertNotEquals(match,
            new Match(2, white, black));
    }

    @Test
    void testHashStableAfterResultUpdate() {
        int originalHash = match.hashCode();

        match.setResult(MatchResult.DRAW);

        assertEquals(originalHash, match.hashCode());
    }

    @Test
    void testToString() {
        match.setResult(MatchResult.WHITE_WIN);

        assertEquals("Alex 1-0 Bob", match.toString());
    }
}


// ================= MATCH RESULT TESTS =================

class MatchResultTest {

    @Test
    void testResultNotations() {
        assertEquals("1-0",
            MatchResult.WHITE_WIN.getNotation());

        assertEquals("0-1",
            MatchResult.BLACK_WIN.getNotation());

        assertEquals("0.5-0.5",
            MatchResult.DRAW.getNotation());

        assertEquals("-",
            MatchResult.PENDING.getNotation());

        assertEquals("+-",
            MatchResult.WHITE_FORFEIT_WIN.getNotation());

        assertEquals("-+",
            MatchResult.BLACK_FORFEIT_WIN.getNotation());

        assertEquals("--",
            MatchResult.DOUBLE_FORFEIT.getNotation());
    }
}


// ==================== ROUND TESTS ====================

class RoundTest {

    private Round round;
    private Match match;
    private Player white;
    private Player black;

    @BeforeEach
    void setup() {
        white = new Player(1, "Alex", 1500);
        black = new Player(2, "Bob", 1600);

        round = new Round(1);
        match = new Match(1, white, black);
    }

    @Test
    void testRoundCreation() {
        assertEquals(1, round.getRoundNumber());
        assertEquals(0, round.getMatchCount());
        assertTrue(round.getMatches().isEmpty());
    }

    @Test
    void testInvalidRoundNumber() {
        assertThrows(IllegalArgumentException.class,
            () -> new Round(0));

        assertThrows(IllegalArgumentException.class,
            () -> new Round(-1));
    }

    @Test
    void testAddMatch() {
        round.addMatch(match);

        assertEquals(1, round.getMatchCount());
        assertTrue(round.getMatches().contains(match));
    }

    @Test
    void testDuplicateMatchId() {
        round.addMatch(match);

        Match duplicate = new Match(1, black, white);

        assertThrows(IllegalArgumentException.class,
            () -> round.addMatch(duplicate));

        assertEquals(1, round.getMatchCount());
    }

    @Test
    void testNullMatch() {
        assertThrows(IllegalArgumentException.class,
            () -> round.addMatch(null));

        assertThrows(IllegalArgumentException.class,
            () -> round.removeMatch(null));
    }

    @Test
    void testRemoveMatch() {
        round.addMatch(match);
        round.removeMatch(match);

        assertEquals(0, round.getMatchCount());
    }

    @Test
    void testRemoveNonexistentMatch() {
        assertThrows(IllegalArgumentException.class,
            () -> round.removeMatch(match));
    }

    @Test
    void testMatchListProtection() {
        round.addMatch(match);

        List<Match> matches = round.getMatches();

        assertThrows(UnsupportedOperationException.class,
            () -> matches.clear());

        assertEquals(1, round.getMatchCount());
    }

    @Test
    void testMatchListSnapshot() {
        round.addMatch(match);
        List<Match> snapshot = round.getMatches();

        round.removeMatch(match);

        assertEquals(1, snapshot.size());
        assertEquals(0, round.getMatchCount());
    }

    @Test
    void testToString() {
        round.addMatch(match);

        assertTrue(round.toString().contains("Round No.: 1"));
        assertTrue(round.toString().contains("Total matches: 1"));
    }
}


// ================= REPOSITORY TESTS =================

class RepositoryTest {

    private Repository<Player> repository;
    private Player player;

    @BeforeEach
    void setup() {
        repository = new Repository<>();
        player = new Player(1, "Alex", 1500);
    }

    @Test
    void testEmptyRepository() {
        assertEquals(0, repository.count());
        assertTrue(repository.findAll().isEmpty());
        assertFalse(repository.existsById(1));
    }

    @Test
    void testSaveAndRetrieve() {
        repository.save(1, player);

        assertEquals(1, repository.count());
        assertSame(player, repository.findById(1));
        assertTrue(repository.existsById(1));
    }

    @Test
    void testDuplicateId() {
        repository.save(1, player);

        Player replacement = new Player(1, "Bob", 1800);

        assertThrows(IllegalArgumentException.class,
            () -> repository.save(1, replacement));

        assertSame(player, repository.findById(1));
        assertEquals(1, repository.count());
    }

    @Test
    void testNullEntity() {
        assertThrows(IllegalArgumentException.class,
            () -> repository.save(1, null));

        repository.save(1, player);

        assertThrows(IllegalArgumentException.class,
            () -> repository.update(1, null));

        assertSame(player, repository.findById(1));
    }

    @Test
    void testInvalidIdsAcrossAllOperations() {
        for (int id : new int[]{0, -1}) {
            assertThrows(IllegalArgumentException.class,
                () -> repository.save(id, player));

            assertThrows(IllegalArgumentException.class,
                () -> repository.findById(id));

            assertThrows(IllegalArgumentException.class,
                () -> repository.update(id, player));

            assertThrows(IllegalArgumentException.class,
                () -> repository.deleteById(id));

            assertThrows(IllegalArgumentException.class,
                () -> repository.existsById(id));
        }
    }

    @Test
    void testFindMissingEntity() {
        assertThrows(IllegalArgumentException.class,
            () -> repository.findById(99));
    }

    @Test
    void testUpdateEntity() {
        repository.save(1, player);

        Player replacement = new Player(1, "Bob", 1800);

        repository.update(1, replacement);

        assertSame(replacement, repository.findById(1));
        assertEquals(1, repository.count());
    }

    @Test
    void testUpdateMissingEntity() {
        assertThrows(IllegalArgumentException.class,
            () -> repository.update(99, player));

        assertEquals(0, repository.count());
    }

    @Test
    void testDeleteEntity() {
        repository.save(1, player);
        repository.deleteById(1);

        assertFalse(repository.existsById(1));
        assertEquals(0, repository.count());

        assertThrows(IllegalArgumentException.class,
            () -> repository.findById(1));
    }

    @Test
    void testDeleteMissingEntity() {
        assertThrows(IllegalArgumentException.class,
            () -> repository.deleteById(99));
    }

    @Test
    void testFindAll() {
        Player second = new Player(2, "Bob", 1600);

        repository.save(1, player);
        repository.save(2, second);

        List<Player> players = repository.findAll();

        assertEquals(2, players.size());
        assertTrue(players.contains(player));
        assertTrue(players.contains(second));
    }

    @Test
    void testFindAllProtection() {
        repository.save(1, player);

        List<Player> players = repository.findAll();

        assertThrows(UnsupportedOperationException.class,
            () -> players.clear());

        assertEquals(1, repository.count());
    }

    @Test
    void testFindAllSnapshot() {
        repository.save(1, player);
        List<Player> snapshot = repository.findAll();

        repository.deleteById(1);

        assertEquals(1, snapshot.size());
        assertEquals(0, repository.count());
    }

    @Test
    void testClear() {
        repository.save(1, player);
        repository.save(2, new Player(2, "Bob", 1800));

        repository.clear();

        assertEquals(0, repository.count());
        assertTrue(repository.findAll().isEmpty());
        assertFalse(repository.existsById(1));
        assertFalse(repository.existsById(2));
    }

    @Test
    void testGenericRepositoryWithStrings() {
        Repository<String> strings = new Repository<>();

        strings.save(1, "Hello");

        assertEquals("Hello", strings.findById(1));
    }

    @Test
    void testGenericRepositoryWithTournaments() {
        Repository<Tournament> tournaments =
            new Repository<>();

        Tournament t = new Tournament(1, "Chess", 7);

        tournaments.save(1, t);

        assertSame(t, tournaments.findById(1));
    }

    @Test
    void testIndependentRepositoryInstances() {
        Repository<Player> other = new Repository<>();

        repository.save(1, player);

        assertEquals(1, repository.count());
        assertEquals(0, other.count());
    }
}


// =============== PAIRING STRATEGY TESTS ===============

class PairingStrategyTest {

    @Test
    void testInterfaceContract() {
        Tournament tournament =
            new Tournament(1, "Chess", 7);

        PairingStrategy strategy = new PairingStrategy() {
            @Override
            public List<Match> generatePairings(
                    Tournament t, int roundNumber) {

                assertSame(tournament, t);
                assertEquals(1, roundNumber);

                return List.of();
            }
        };

        List<Match> result =
            strategy.generatePairings(tournament, 1);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
