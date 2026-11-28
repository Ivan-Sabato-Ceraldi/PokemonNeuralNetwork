package Pokemon;

import Pokemon.Exceptions.IllegalBattleAction;
import Pokemon.Exceptions.NoPPLeftException;
import Pokemon.Utility.Monitor;
import Pokemon.Utility.MyThread;

import java.util.Arrays;
import java.util.Random;

public class Battle implements Runnable{
    private final Monitor monitor;
    private final DamageCalculator dmgCalc = new DamageCalculator();
    private final Random rng = new Random();
    private final int ID;
    private boolean ended = false;
    //[0 = team0, 1 = team1]
    private final int[] requests = {0,0};
    /* REQUESTS:
     0 = None
     1 = PokemonPackage.Main Choice
     2 = Replace Choice (battlerKOInterruption)
    */
    private final Team[] teams = new Team[2];
    private final Battler[] currentPokemons = new Battler[2];
    private final int[] mainChoices = {-1,-1};
    /* MAIN CHOICES:
    i = -1 -> NULL (invalid)
    i ∈ (0,3) = select currentPokemon.getMoveSet[i]
    i ∈ (4,9) = switch to team[i-4]
    */
    private final int[] replacementChoices = {-1, -1};
    /* REPLACEMENT CHOICES
    i ∈ (0,5) = switch to team[i]
    */
    private final int[] fieldEffects = new int[9];
    /* [0 = "weather"
                0 = none
                1 = sun
                2 = rain
                3 = sand
                4 = snow
      , 1 = "terrain"
                0 = none
                1 = electric
                2 = grassy
                3 = misty
                4 = psychic
      , 2 = "trickRoom"
                0 = no, 1 = yes
      , 3 = "tailwind0"
                0 = no, 1 = yes
      , 4 = "tailwind1"
                0 = no, 1 = yes
      , 5 = "reflect0"
                0 = no, 1 = yes
      , 6 = "reflect1"
                0 = no, 1 = yes
      , 7 = "lightscreen0"
                0 = no, 1 = yes
      , 8 = "lightscreen1"
                0 = no, 1 = yes
    */
    private final int[] tailwindTurns = {0,0};
    private final int[] reflectTurns = {0,0};
    private final int[] lightScreenTurns = {0,0};
    private int trickRoomTurns = 0;
    private int weatherTurns = 0;
    private int terrainTurns = 0;
    private int turnCounter = 0;






//MAIN METHODS
    @Override
    public void run(){
        System.out.println("TEAM 0 :" + teams[0].find(currentPokemons[0]));
        System.out.println("TEAM 1 :" + teams[1].find(currentPokemons[1]));
        //requests = [1,1]
        Arrays.fill(requests, 1);
        teams[0].doNotify();
        teams[1].doNotify();
        while (mainChoices[0] == -1){
            try {
                teams[0].doWait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        while (mainChoices[1] == -1){
            try {
                teams[1].doWait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // System.out.println("main choices received : [" + mainChoices[0] + ", " + mainChoices[1] + "]");
        ended = turn();
        monitor.doNotify();
        if(ended){
            return;
        }
        if(requests[0] == 2){
            while (replacementChoices[0] == -1){
                try {
                    teams[0].doWait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            // System.out.println("REPLACEMENT CHOICE : " + replacementChoices[0]);
            currentPokemons[0].reset();
            currentPokemons[0] = teams[0].get(replacementChoices[0]);
            //APPLY TAILWIND IF NEEDED
            if(fieldEffects[3] == 1){
                currentPokemons[0].tailwind();
            }
        }
        if(requests[1] == 2){
            while (replacementChoices[1] == -1){
                try {
                    teams[1].doWait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            //  System.out.println("REPLACEMENT CHOICE : " + replacementChoices[1]);
            currentPokemons[1].reset();
            currentPokemons[1] = teams[1].get(replacementChoices[1]);
            //APPLY TAILWIND IF NEEDED
            if(fieldEffects[3 + 1] == 1){
                currentPokemons[1].tailwind();
            }
        }
    }

    public boolean turn(){
    //INIT ADDITIONAL TURN VARIABLES
        boolean[] switchedIn = {false, false};
        Move[] moves = {new Move(115), new Move(115)}; //filled with NULL PokemonPackage.Move

    //START OF TURN - DECODE CHOICES AND MAKE SWITCHES
        for(int i : order()){
            //IF (CHOOSE TO MOVE) -> SELECT attacker.getMoveSet[choice]
            if(0 <= mainChoices[i] & mainChoices[i] <= 3){
                moves[i] = currentPokemons[i].getMoveSet()[mainChoices[i]];
                // System.out.println("PokemonPackage.Move chosen by team " + i + ": " + moves[i].getMoveName());
            }
            //ELSE (CHOOSE TO SWITCH) -> SWITCH TO team[i][choice - 4]
            else if (4 <= mainChoices[i] & mainChoices[i] <= 9) {
                currentPokemons[i].reset();
                currentPokemons[i] = teams[i].get(mainChoices[i] - 4);
                switchedIn[i] = true;
                //APPLY TAILWIND IF NEEDED
                if(fieldEffects[3 + i] == 1){
                    currentPokemons[i].tailwind();
                }
            }
        }

    //MOVE'S ACTIONS
        for(int i : moveOrder(moves)){
            Battler attacker = currentPokemons[i];
            Battler defender = currentPokemons[1-i];
            //IF (attacker just switched in or was K.O.) -> CONTINUE
            if(switchedIn[i] | attacker.isKO()){
                continue;
            }
            //APPLY START OF TURN STATUS EFFECTS
            dmgCalc.applyStartOfTurnStatusEffects(attacker);
            //IF (ATTACKER IS NOT FLINCHED) USE THE MOVE
            if(!attacker.isFlinched()){
                moves[i].use();
                //IF (STATUS MOVES)
                if (moves[i].getCategory() == 2) {
                    //APPLY STATUS MOVE'S EFFECTS AND GET FIELD EFFECT CODE
                    int fieldEffectCode = dmgCalc.applyMoveEffects(attacker, defender, moves[i], 0);
                    //SPECIAL MOVES
                    if (1 <= fieldEffectCode & fieldEffectCode <= 12) {
                        switch (fieldEffectCode) {
                            case 1 /*Reflect*/ -> {
                                fieldEffects[5 + i] = 1;
                                reflectTurns[i]++;
                            }
                            case 2 /*Light Screen*/ -> {
                                fieldEffects[7 + i] = 1;
                                lightScreenTurns[i]++;
                            }
                            case 3 /*Sun*/ -> {
                                fieldEffects[0] = 1;
                                weatherTurns++;
                            }
                            case 4 /*Rain*/ -> {
                                fieldEffects[0] = 2;
                                weatherTurns++;
                            }
                            case 5 /*Sand*/ -> {
                                fieldEffects[0] = 3;
                                weatherTurns++;
                            }
                            case 6 /*Snow*/ -> {
                                fieldEffects[0] = 4;
                                weatherTurns++;
                            }
                            case 7 /*Electric Terrain*/ -> {
                                fieldEffects[1] = 1;
                                terrainTurns++;
                            }
                            case 8 /*Grassy Terrain*/ -> {
                                fieldEffects[1] = 2;
                                terrainTurns++;
                            }
                            case 9 /*Misty Terrain*/ -> {
                                fieldEffects[1] = 3;
                                terrainTurns++;
                            }
                            case 10 /*Psychic Terrain*/ -> {
                                fieldEffects[1] = 4;
                                terrainTurns++;
                            }
                            case 11 /*Trick Room*/ -> {
                                fieldEffects[2] = 1;
                                trickRoomTurns++;
                            }
                            case 12 /*Tailwind*/ -> {
                                fieldEffects[3 + i] = 1;
                                tailwindTurns[i]++;
                                currentPokemons[i].tailwind();
                            }
                        }
                    }
                }
                //ELSE (ATTACKING MOVES)
                else {
                    //CALC DAMAGE
                    int dmg = dmgCalc.getDamage(i, fieldEffects, attacker, defender, moves[i]);
                    // System.out.println("Damage from team " + i + ": " + dmg);
                    //IF(DEFENDER IS NOT PROTECTED OR IS NOT IMMUNE) -> APPLY DAMAGE AND SECONDARY EFFECTS
                    if(dmg != 0){
                        defender.damage(dmg);
                        dmgCalc.applyMoveEffects(attacker, defender, moves[i], dmg);
                    }
                    //ELSE -> DO NOTHING
                }
            }
        }

    //END OF TURN EFFECTS (Sand damage in the next section)
        for(int i : order()){
            //IF(currentPokemons[i] IS NOT K.O.) -> APPLY END OF TURN STATUS EFFECTS
            if(!currentPokemons[i].isKO()) {
                dmgCalc.applyEndOfTurnStatusEffects(currentPokemons[i]);
            }
        }

    //RESET TURN VARIABLES AND UPDATE COUNTERS (+ Sand damage)
        //WEATHER
        if(1 <= fieldEffects[0] & fieldEffects[0] <= 4){
            weatherTurns++;
            if(weatherTurns > 5){
                fieldEffects[0] = 0;
            }
            else {
                //APPLY SAND DAMAGE
                if(fieldEffects[0] == 3){
                    currentPokemons[0].damage((int) Math.floor((double) 1/16 * currentPokemons[0].getStats()[0]));
                    currentPokemons[1].damage((int) Math.floor((double) 1/16 * currentPokemons[1].getStats()[0]));
                }
            }
        }
        //TERRAIN
        if(1 <= fieldEffects[1] & fieldEffects[1] <= 4){
            terrainTurns++;
            if(terrainTurns > 5){
                fieldEffects[1] = 0;
            }
        }
        //TRICK ROOM
        if(fieldEffects[2] == 1){
            trickRoomTurns++;
            if(trickRoomTurns > 5){
                fieldEffects[2] = 0;
            }
        }
        //TAILWIND - REFLECT - LIGHT SCREEN - RESET TURN VARIABLES
        for (int i = 0; i < 2; i++) {
            //TAILWIND
            if(fieldEffects[3 + i] == 1){
                tailwindTurns[i]++;
                if(tailwindTurns[i] > 4){
                    currentPokemons[i].endTailwind();
                    fieldEffects[3 + i] = 0;
                }
            }
            //REFLECT
            if(fieldEffects[5 + i] == 1){
                reflectTurns[i]++;
                if(reflectTurns[i] > 5){
                    fieldEffects[5 + i] = 0;
                }
            }
            //LIGHTSCREEN
            if(fieldEffects[7 + i] == 1){
                lightScreenTurns[i]++;
                if(lightScreenTurns[i] > 5){
                    fieldEffects[7 + i] = 0;
                }
            }
            //RESET TURN VARIABLES
            currentPokemons[i].endFlinch();
            currentPokemons[i].endProtect();
        }
        //RESET CHOICES AND turnCounter++
        Arrays.fill(mainChoices, -1);
        turnCounter++;

    //IF(any team.isKO) -> RETURN TRUE
        // System.out.println("************ Team0:" + teams[0].isKO() + "************");
        // System.out.println("************ Team1:" + teams[0].isKO() + "************");
        if(teams[0].isKO() | teams[1].isKO()){
            return true;
        }

    //CHECK IF REPLACEMENT IS NEEDED
        for (int i = 0; i < 2; i++) {
            //IF (currentPokemons[i] WAS K.O.) -> request[i] = 2
            if (currentPokemons[i].isKO()) {
                requests[i] = 2;
            }
            //ELSE -> request[i] = 0
            else {
                requests[i] = 0;
            }
        }

        // System.out.println("charmender HP: " + currentPokemons[0].getHP());
        // System.out.println("squirtle HP: " + currentPokemons[1].getHP());
        return false;
    }

    public void setMainChoiceTeam0(int choiceTeam0) throws NoPPLeftException, IllegalBattleAction {
        if(0 <= choiceTeam0 & choiceTeam0 <= 3) { //select currentPokemon.getMoveSet[choice]
            if(currentPokemons[0].getMoveSetNumbers()[choiceTeam0] > 115){ //check if move == NULL
                throw new IllegalBattleAction("use the " + choiceTeam0 + "° move with " + currentPokemons[0].getPokemonName() + " since it's a null move");
            }
            else if(currentPokemons[0].getMoveSet()[choiceTeam0].getPP() <= 0){ //check if there are no PP left
                throw new NoPPLeftException(currentPokemons[0].getPokedexNumber(), choiceTeam0);
            }
            else this.mainChoices[0] = choiceTeam0;
        }
        else if(4 <= choiceTeam0 & choiceTeam0 <= 9){ //switch to team[choice - 4]
            int i = choiceTeam0 - 4;
            if(teams[0].get(i).isKO()){
                throw new IllegalBattleAction("switch to the " + i + "° member of the team since it's K.O.");
            }
            else this.mainChoices[0] = choiceTeam0;
        }
    }

    public void setMainChoiceTeam1(int choiceTeam1) throws NoPPLeftException, IllegalBattleAction{
        if(0 <= choiceTeam1 & choiceTeam1 <= 3) { //select currentPokemon.getMoveSet[choice]
            if(currentPokemons[1].getMoveSetNumbers()[choiceTeam1] > 115){ //check if move == NULL
                throw new IllegalBattleAction("use the " + choiceTeam1 + "° move with " + currentPokemons[1].getPokemonName() + " since it's a null move");
            }
            else if(currentPokemons[1].getMoveSet()[choiceTeam1].getPP() <= 0){ //check if there are no PP left
                throw new NoPPLeftException(currentPokemons[1].getPokedexNumber(), choiceTeam1);
            }
            else this.mainChoices[1] = choiceTeam1;
        }
        else if(4 <= choiceTeam1 & choiceTeam1 <= 9) { //switch to team[choice - 4]
            int i = choiceTeam1 - 4;
            if (teams[1].get(i).isKO()) { //check if Pokémon is alive
                throw new IllegalBattleAction("switch to the " + i + "° member of the team since it's K.O.");
            } else this.mainChoices[1] = choiceTeam1;
        }
    }

    public void setReplacementChoiceTeam0(int choiceTeam0) throws IllegalBattleAction{
        if(teams[0].get(choiceTeam0).isKO()){
            throw new IllegalBattleAction("switch to the " + choiceTeam0 + "° member of the team since it's K.O.");
        }
        else{
            System.out.println("REPLACED TEAM 0 WITH" + choiceTeam0);
            this.replacementChoices[0] = choiceTeam0;
        }
    }

    public void setReplacementChoiceTeam1(int choiceTeam1) throws IllegalBattleAction{
        if(teams[1].get(choiceTeam1).isKO()){
            throw new IllegalBattleAction("switch to the " + choiceTeam1 + "° member of the team since it's K.O.");
        }
        else{
            System.out.println("REPLACED TEAM 1 WITH" + choiceTeam1);
            this.replacementChoices[1] = choiceTeam1;
        }
    }

//WAIT AND NOTIFY


//HELPER METHODS
    @SuppressWarnings("DataFlowIssue")
    public int[] order(){
        int[] order = new int[2];
        if(currentPokemons[0].getStats()[5] > currentPokemons[1].getStats()[5]){
            order[0] = 0;
            order[1] = 1;
        }
        else if (currentPokemons[0].getStats()[5] < currentPokemons[1].getStats()[5]) {
            order[0] = 1;
            order[1] = 0;
        }
        else /*SPEED TIE*/ {
            if(rng.nextBoolean()){
                order[0] = 0;
                order[1] = 1;
            }
            else {
                order[0] = 1;
                order[1] = 0;
            }
        }
        if(fieldEffects[2] == 1) /*TRICK ROOM REVERSAL*/ {
            order[0] = 1 - order[0];
            order[1] = 1 - order[1];
        }
        return order;
    }

    public int[] moveOrder(Move[] moves){
        int[] moveOrder = new int[2];
        if(moves[0].getPriority() > moves[1].getPriority()){
            moveOrder[0] = 0;
            moveOrder[1] = 1;
        }
        else if (moves[1].getPriority() > moves[0].getPriority()) {
            moveOrder[0] = 1;
            moveOrder[1] = 0;
        }
        else /*PRIORITY TIE*/ {
            moveOrder = order();
        }
        return moveOrder;
    }

//CONSTRUCTORS
    public Battle(int ID, Team team0, Team team1, Monitor monitor) {
        this.ID = ID;
        this.monitor = monitor;
        teams[0] = team0;
        teams[1] = team1;
        currentPokemons[0] = team0.get(0);
        currentPokemons[1] = team1.get(0);
        Arrays.fill(fieldEffects, 0);
    }

//GETTERS
    public boolean isChoiceValid(int side, int choice){
        if(0 <= choice & choice <= 3) { //select currentPokemon.getMoveSet[choice]
            //check if there are no PP left
            if(currentPokemons[side].getMoveSetNumbers()[choice] > 115){ //check if move == NULL
                return false;
            }
            return currentPokemons[side].getMoveSet()[choice].getPP() > 0;
        }
        else if(4 <= choice & choice <= 9) { //switch to team[choice - 4]
            int i = choice - 4;
            return !(teams[side].get(i).isKO());
        }
        return false;
    }

    public boolean isEnded() {
        return ended;
    }

    public int[] getRequests() {
        return requests;
    }

    public int getRequest() {
        Thread user = Thread.currentThread();
        if(user.getClass().equals(MyThread.class)) {
            Runnable target = ((MyThread) user).getTarget();
            Class<? extends Runnable> runnableClass = (target.getClass());
            if (runnableClass.equals(Trainer.class)) {
                if (teams[0].equals(((Trainer) target).getTeam())) {
                    return requests[0];
                }
                else if (teams[1].equals(((Trainer) target).getTeam())) {
                    return requests[1];
                } else return 0;
            } else return 0;
        }
        else  return 0;
    }

    public int getID() {
        return ID;
    }

    public Team[] getTeams() {
        return teams;
    }

    public Battler[] getCurrentPokemons() {
        return currentPokemons;
    }

    public int[] getMainChoices() {
        return mainChoices;
    }

    public int[] getReplacementChoices() {
        return replacementChoices;
    }

    public int[] getFieldEffects() {
        return fieldEffects;
    }

    public int[] getTailwindTurns() {
        return tailwindTurns;
    }

    public int[] getReflectTurns() {
        return reflectTurns;
    }

    public int[] getLightScreenTurns() {
        return lightScreenTurns;
    }

    public int getTrickRoomTurns() {
        return trickRoomTurns;
    }

    public int getWeatherTurns() {
        return weatherTurns;
    }

    public int getTerrainTurns() {
        return terrainTurns;
    }

    public int getTurnCounter() {
        return turnCounter;
    }
}
