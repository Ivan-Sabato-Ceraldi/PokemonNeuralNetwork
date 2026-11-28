package Pokemon;

import Pokemon.Exceptions.MovedexOutOfBoundsException;
import Pokemon.Exceptions.PokedexOutOfBoundsException;

import java.util.Arrays;
import java.util.Random;

public class Battler extends Pokemon{
// BATTLER'S SET VARIABLES
    private final int[] moveSetNumbers = new int[4]; //indices found in the movedex or ".getMoveName" Method
    private final Move[] moveSet = new Move[4]; //MOVE OBJECTS
    private int[] EVs = new int[6]; //[0 = MAX-HP, 1 = ATK, 2 = DEF, 3 = SP.ATK, 4 = SP.DEF, 5= SPE]
    private int[] IVs = new int[6]; //[0 = MAX-HP, 1 = ATK, 2 = DEF, 3 = SP.ATK, 4 = SP.DEF, 5= SPE]
    private final int[] statChanges = new int[6]; //[0 = MAX-HP, 1 = ATK, 2 = DEF, 3 = SP.ATK, 4 = SP.DEF, 5= SPE]
    private int[] nature = new int[2]; // [0 = NATURE+, 1= NATURE-]
// IN BATTLE VARIABLES
    private int HP = this.getStats()[0]; //STARTS AT MAX-HP
    private int critRate = 0; // 0 = 1/24 , 1 = 1/8, 2 = 1/2, 3 = guaranteed
    private int status = -1; // 0 = Poison, 1 = Freeze, 2 = Paralysis, 3 = Burn, 4 = Sleep, 5 = Flinch
    private int turnsOfSleep = 0;
    private int turnsOfFreeze = 0;
    private boolean protect = false;
    private boolean flinched = false;
    private boolean inTailwind = false;

// COPY
    public Battler copy(){
        return new Battler(getPokedexNumber(), moveSetNumbers, EVs, IVs, nature);
    }

//CONSTRUCTORS:
    //official Pokémon with specified set
    public Battler(int pokedexNumber, int[] moveSetNumbers, int[] EVs, int[] IVs, int[] nature) throws PokedexOutOfBoundsException, MovedexOutOfBoundsException {
        super(pokedexNumber);
        this.EVs = EVs;
        this.IVs = IVs;
        this.nature = nature;
        for (int i = 0; i < 4; i++) {
                this.moveSetNumbers[i] = moveSetNumbers[i];
                this.moveSet[i] = new Move(moveSetNumbers[i]);
        }
    }

    //official Pokémon with 31 IVs 0 EVs and random Moveset
    public Battler(int pokedexNumber) throws PokedexOutOfBoundsException{
        super(pokedexNumber);
        Random random = new Random();
        Arrays.fill(EVs, 0);
        Arrays.fill(IVs, 31);
        Arrays.fill(nature, 0);
        int len = this.getMovePool().length;
        if(len >= 4) {
            for (int i = 0; i < 4; i++) {
                int n = random.nextInt(len);
                while (Arrays.binarySearch(moveSetNumbers, this.getMovePool()[n]) >= 0) {
                    n = random.nextInt(len);
                }
                moveSetNumbers[i] = this.getMovePool()[n];
            }
        }
        else {
            for (int i = 0; i < len; i++) {
                moveSetNumbers[i] = this.getMovePool()[i];
            }
            Arrays.fill(moveSetNumbers, len, 4, 115);
        }
    }

    //custom Pokémon with specified set
    public Battler(int[] baseStats, int[] movePool, int[] typing, int[] EVs, int[] IVs, int[] moveSetNumbers, int[] nature) throws MovedexOutOfBoundsException {
        super(baseStats, movePool, typing);
        this.EVs = EVs;
        this.IVs = IVs;
        this.nature = nature;
        for (int i = 0; i < 4; i++) {
            this.moveSetNumbers[i] = moveSetNumbers[i];
            this.moveSet[i] = new Move(moveSetNumbers[i]);
        }
    }

    //custom Pokémon with specified set and custom Moves
    public Battler(int[] baseStats, int[] movePool, int[] typing, int[] EVs, int[] IVs, Move[] moveSet, int[] nature) {
        super(baseStats, movePool, typing);
        this.EVs = EVs;
        this.IVs = IVs;
        this.nature = nature;
        for (int i = 0; i < 4; i++) {
            this.moveSetNumbers[i] = -1;
            this.moveSet[i] = moveSet[i];
        }
    }

//IN BATTLE METHODS
    public void damage(int damage){
        HP = Math.min(getStats()[0], Math.max(HP - damage, 0)); // HP always between (0, MAX-HP)
    }

    public void increaseCritRate(int increment){
        // 0 = 1/24 , 1 = 1/8, 2 = 1/2, 3 = guaranteed
        if(critRate + increment < 0) critRate = 0;
        else if(critRate + increment > 3) critRate = 3;
        else critRate += increment;
    }

    public void changeStat(int stat, int change){
        if(1 <= stat & stat <= 5) {
            if(statChanges[stat] + change < -6) statChanges[stat] = -6;
            else if(statChanges[stat] + change > 6) statChanges[stat] = 6;
            else statChanges[stat] += change;
        }
        else return;
    }

    public void setMoveSetNumbers(int[] moveSetNumbers) throws MovedexOutOfBoundsException {
        if (moveSetNumbers.length == 4) {
            for (int i = 0; i < 4; i++) {
                this.moveSetNumbers[i] = moveSetNumbers[i];
                this.moveSet[i] = new Move(this.moveSetNumbers[i]);
            }
        }
    }

    public void setStatus(int status){
        if(this.status == -1 & 0 <= status & status <= 5)
            this.status = status;
    }

    public void resetStatus(){
        turnsOfSleep = turnsOfFreeze = 0;
        status = -1;
    }

    public void reset(){
        Arrays.fill(statChanges, 0);
        critRate = 0;
        protect = false;
        flinched = false;
        inTailwind = false;
    }

    public void sleep(){turnsOfSleep++;} //to end sleep .resetStatus()

    public void freeze(){turnsOfFreeze++;} //to end freeze .resetStatus()

    public void protect(){protect = true;}

    public void endProtect(){protect = false;}

    public void flinch(){flinched = true;}

    public void endFlinch(){flinched = false;}

    public void tailwind(){inTailwind = true;}

    public void endTailwind(){inTailwind = false;}

    //GETTERS
    public boolean isKO(){
        return (HP == 0);
    }

    public int[] getStats() {
        int[] stats = new int[6];
        int[] baseStats = this.getBaseStats(); //LOAD BASE STATS FROM SUPERCLASS
        stats[0] = baseStats[0] + EVs[0]/8 + IVs[0]/2 + 60; //ADD EVs AND IVs to MAX-HP STAT
        for (int i = 1; i < 6; i++) {
            stats[i] = baseStats[i] + EVs[i]/8 + IVs[i]/2 + 5; //ADD EVs AND IVs to OTHER STATS
            if(nature[0] == i){
                stats[i] += stats[i]/10; //NATURE +
            }
            if(nature[1] == i){
                stats[i] -= stats[i]/10; //NATURE -
            }
            if(this.getStatusInformation()[4] == i){
                stats[i] /= 2; //HALF THE ATK/SPE IN CASE OF BURN/PARALISYS
            }
        }
        if(inTailwind){
            stats[5] *= 2;
        }
        return stats;
    }

    public int[] getStatChanges() {
        return statChanges;
    }

    public double[] getStatChangesMult() {
        double[] result = new double[6];
        for (int i = 0; i < 6; i++) {
            switch (statChanges[i]){
                case -6 -> result[i] = (double) 2/8;
                case -5 -> result[i] = (double) 2/7;
                case -4 -> result[i] = (double) 2/6;
                case -3 -> result[i] = (double) 2/5;
                case -2 -> result[i] = (double) 2/4;
                case -1 -> result[i] = (double) 2/3;
                case 6 -> result[i] = (double) 8/2;
                case 5 -> result[i] = (double) 7/2;
                case 4 -> result[i] = (double) 6/2;
                case 3 -> result[i] = (double) 5/2;
                case 2 -> result[i] = (double) 4/2;
                case 1 -> result[i] = (double) 3/2;
                case 0 -> result[i] = 1;
                default -> result[i] = 0;
            }
        }
        return result;
    }

    public int[] getStatusInformation(){
        // 0 = Poison, 1 = Freeze, 2 = Paralysis, 3 = Burn, 4 = Sleep, 5 = Flinch
        int[] ret = new int[5]; /* [0 = damage denominator (1/n, if n=0 -> no damage) ,
                                    1 = chance of ending at the start of the turn denominator (1/n, if n=0 -> no chance),
                                    2 = chance of ending at the end of the turn denominator (1/n, if n=0 -> no chance) ,
                                    3 = chance of flinching denominator (1/n, if n=0 -> no chance),
                                    4 = halved stat]  */
        switch (status){
            case 0 -> {
                ret[0] = 8;
                ret[1] = 0;
                ret[2] = 0;
                ret[3] = 0;
                ret[4] = 0;
            }
            case 1 -> {
                ret[0] = 0;
                ret[1] = (turnsOfFreeze < 3) ? 4 : 1;
                ret[2] = 0;
                ret[3] = 1;
                ret[4] = 0;
            }
            case 2 -> {
                ret[0] = 0;
                ret[1] = 0;
                ret[2] = 0;
                ret[3] = 8;
                ret[4] = 5;
            }
            case 3 -> {
                ret[0] = 16;
                ret[1] = 0;
                ret[2] = 0;
                ret[3] = 0;
                ret[4] = 1;
            }
            case 4 -> {
                ret[0] = 0;
                ret[1] = (turnsOfSleep < 2) ? turnsOfSleep * 3 : 1;
                ret[2] = 0;
                ret[3] = 1;
                ret[4] = 0;
            }
            case 5 -> {
                ret[0] = 0;
                ret[1] = 0;
                ret[2] = 1;
                ret[3] = 1;
                ret[4] = 0;
            }
            default -> Arrays.fill(ret, 0);
        }
        return ret;
    }

    public int getHP() {
        return HP;
    }

    public int getStatus() {
        return status;
    }

    public int[] getMoveSetNumbers() {
        return moveSetNumbers;
    }

    public Move[] getMoveSet() {
        return moveSet;
    }

    public int[] getEVs() {
        return EVs;
    }

    public int[] getIVs() {
        return IVs;
    }

    public int[] getNature() {
        return nature;
    }

    public int getCritRate() {
        return critRate;
    }

    public int getTurnsOfSleep() {
        return turnsOfSleep;
    }

    public int getTurnsOfFreeze() {
        return turnsOfFreeze;
    }

    public boolean isProtected() {
        return protect;
    }

    public boolean isFlinched() {
        return flinched;
    }

    public boolean isInTailwind() {
        return inTailwind;
    }
}
