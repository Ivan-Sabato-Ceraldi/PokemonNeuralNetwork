package Pokemon;

import Pokemon.Exceptions.*;

import java.util.function.Function;

public class Trainer implements Runnable {
    private final int ID;
    private final Team team;
    private Battle battle;
    private Function<Battle, Integer> mainAlgorithm;
    private Function<Battle, Integer> replaceAlgorithm;
    private int mainChoice = -1;
    private int replaceChoice = -1;
    /* REQUESTS:
     0 = None
     1 = PokemonPackage.Main Choice
     2 = Replace Choice (battlerKOInterruption)
    */



// JOIN AND LEAVE BATTLE
    public void join(Battle battle) {
        this.battle = battle;
    }

    public void leave(){
        battle = null;
    }

// RUN
    @Override
    public void run() throws BattleNotFoundException, MissingAlgorithmException {
        if(battle == null){
            throw new BattleNotFoundException(ID);
        }
        if(mainAlgorithm == null | replaceAlgorithm == null){
            throw new MissingAlgorithmException(ID);
        }
        while (battle.getRequest() == 0) {
            try {
                team.doWait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        if(battle.getRequest() == 1){
            // System.out.printf("TRAINER %d : computing the main request...\n", ID);
            mainChoice = mainAlgorithm.apply(battle);
        }else if(battle.getRequest() == 2) {
            // System.out.printf("TRAINER %d : computing the replacement request...\n", ID);
            replaceChoice = replaceAlgorithm.apply(battle);
        }
        // System.out.printf("i'm TRAINER %d and i finished\n", ID);
    }

// CONSTRUCTORS
    Trainer(int ID, Battler[] team) {
        this.ID = ID;
        this.team = new Team(team, ID);
    }

    Trainer(int ID, int[] teamNumbers) throws InsufficientTeamMembersException {
        this.ID = ID;
        Battler[] array = new Battler[6];
        for (int i = 0; i < 6; i++) {
            array[i] = new Battler(teamNumbers[i]);
        }
        this.team = new Team(array, ID);
    }

// SETTERS (work only outside of battle)
    public void setAlgorithms(Function<Battle, Integer> mainAlgorithm, Function<Battle, Integer> replaceAlgorithm) {
    this.mainAlgorithm = mainAlgorithm;
    this.replaceAlgorithm = replaceAlgorithm;
}

    public void changeTeamMember(int indexOldMember, Battler newMember) throws IllegalBattleAction {
        if(battle == null) {
            team.set(indexOldMember, newMember);
        }
        else throw new IllegalBattleAction(ID, "change PokemonPackage.Team Member");
    }

    public void changeTeamMember(int indexOldMember, int newMemberNumber) throws IllegalBattleAction, PokedexOutOfBoundsException {
        if(battle == null) {
            team.set(indexOldMember, new Battler(newMemberNumber));
        }
        else throw new IllegalBattleAction(ID, "change PokemonPackage.Team Member");
    }

// GETTERS
    public Team getTeam() {
        return team;
    }

    public Function<Battle, Integer> getMainAlgorithm() {
        return mainAlgorithm;
    }

    public Function<Battle, Integer> getReplaceAlgorithm() {
        return replaceAlgorithm;
    }

    public Battle getBattle() {
        return battle;
    }

    public int getMainChoice() {
        return mainChoice;
    }

    public int getReplaceChoice() {
        return replaceChoice;
    }

    public int getID() {
        return ID;
    }
}




