package Pokemon;

import java.util.Arrays;
import java.util.Random;

public class DamageCalculator {
    private static final double [][] typeChart;
    private static final Random rng = new Random();
    static {
        typeChart = new double[][]{{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  0.5, 0,  1,  1,  0.5, 1},
                {1,  1,  0.5, 0.5, 1,  2,  2,  1,  1,  1,  1,  1,  2,  0.5, 1,  0.5, 1,  2,  1},
                {1,  1,  2,  0.5, 1,  0.5, 1,  1,  1,  2,  1,  1,  1,  2,  1,  0.5, 1,  1,  1},
                {1,  1,  1,  2,  0.5, 0.5, 1,  1,  1,  0,  2,  1,  1,  1,  1,  0.5, 1,  1,  1},
                {1,  1,  0.5, 2,  1,  0.5, 1,  1,  0.5, 2,  0.5, 1,  0.5, 2,  1,  0.5, 1,  0.5, 1},
                {1,  1,  0.5, 0.5, 1,  2,  0.5, 1,  1,  2,  2,  1,  1,  1,  1,  2,  1,  0.5, 1},
                {1,  2,  1,  1,  1,  1,  2,  1,  0.5, 1,  0.5, 0.5, 0.5, 2,  0,  1,  2,  2,  0.5},
                {1,  1,  1,  1,  1,  2,  1,  1,  0.5, 0.5, 1,  1,  1,  0.5, 0.5, 1,  1,  0,  2},
                {1,  1,  2,  1,  2,  0.5, 1,  1,  2,  1,  0,  1,  0.5, 2,  1,  1,  1,  2,  1},
                {1,  1,  1,  1,  0.5, 2,  1,  2,  1,  1,  1,  1,  2,  0.5, 1,  1,  1,  0.5, 1},
                {1,  1,  1,  1,  1,  1,  1,  2,  2,  1,  1,  0.5, 1,  1,  1,  1,  0,  0.5, 1},
                {1,  1,  0.5, 1,  1,  2,  1,  0.5, 0.5, 1,  0.5, 2,  1,  1,  0.5, 1,  2,  0.5, 0.5},
                {1,  1,  2,  1,  1,  1,  2,  0.5, 1,  0.5, 2,  1,  2,  1,  1,  1,  1,  0.5, 1},
                {1,  0,  1,  1,  1,  1,  1,  1,  1,  1,  1,  2,  1,  1,  2,  1,  0.5, 1,  1},
                {1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  2,  1,  0.5, 0},
                {1,  1,  1,  1,  1,  1,  1,  0.5, 1,  1,  1,  2,  1,  1,  2,  1,  0.5, 1,  0.5},
                {1,  1,  0.5, 0.5, 0.5, 1,  2,  1,  1,  1,  1,  1,  1,  2,  1,  1,  1,  0.5, 2},
                {1,  1,  0.5, 1,  1,  1,  1,  2,  0.5, 1,  1,  1,  1,  1,  1,  2,  2,  0.5, 1}}
        ;
        /*
            TYPE:
                0 = none
                else watch type chart online
        */
    }

//STATIC HELPER METHODS
    public static double getTypeChart(int offense, int defense){
        return typeChart[offense][defense];
    }

    public static int floorMultiplication(double[] products){
        double ret = 1;
        for(double product : products){
            ret = Math.floor(ret * product);
        }
        return (int) ret;
    }

    public static boolean sameType(Battler pokemon, Move move){
        return Arrays.binarySearch(pokemon.getTyping(), move.getType()) >= 0;
    }

    public static boolean sameType(Battler pokemon, int type){
        return Arrays.binarySearch(pokemon.getTyping(), type) >= 0;
    }

    public static double fieldEffectsMoveMult(int weather, int terrain, int type){
        if(weather == 1 & type == 2 | weather == 2 & type == 3)
            return 1.5;
        else if (terrain == 1 & type == 4 | terrain == 2 & type == 5 | terrain == 4 & type == 11) {
            return  1.3;
        } else if (weather == 1 & type == 3 | weather == 2 & type == 2 | terrain == 3 & type == 15)
            return 0.5;
        else return 1;

    }

    public static int critChanceMult(int critRate){
        switch (critRate){
            case 1 -> {return 3;}
            case 2 -> {return 12;}
            case 3 -> {return 24;}
            default -> {return 1;}
        }
    }

//MAIN METHODS
    public int getDamage(int attackerSide , int[] fieldEffects, Battler attacker, Battler defender, Move move){
        //IF(DEFENDER IS PROTECTED) -> RETURN 0
        if(defender.isProtected()){
            return 0;
        }
        //ELSE:
        // check if we need to use Atk-Def or SpA-SpD
        int i = (move.getCategory() == 0) ? 1 : 3;
        // calc power and all multipliers (with rng rolls if needed)
        double power = move.getBasePower();
        double weatherDefMult /*check if defender is ice/rock in snow/sand*/ = (move.getCategory() == 0 & fieldEffects[0] == 4 & sameType(defender, 6) | move.getCategory() == 1 & fieldEffects[0] == 3 & sameType(defender, 13)) ? 1.5 : 1;
        double critChance = (double) 1/24 * critChanceMult(attacker.getCritRate() + move.getCritRate());
        double crit = (rng.nextDouble() > critChance) ? 1 : 1.5;
        double random = (double) (rng.nextInt(85, 101)) /100;
        double STAB = (sameType(attacker, move)) ? 1.5 : 1;
        double screenMult = (fieldEffects[i + 5 - attackerSide] == 1 & crit == 1) ? 0.5 : 1;
        double typeEffectiveness = (typeChart[move.getType()][defender.getTyping()[0]] * typeChart[move.getType()][defender.getTyping()[1]]);
        double fieldEffectsMoveMult = fieldEffectsMoveMult(fieldEffects[0], fieldEffects[1], move.getType());
        // calc effective attacking and defending stats (CHECK IF CRIT)
        double A = ((crit == 1.5) & (attacker.getStatChangesMult()[i] < 0)) ? (attacker.getStats()[i]) : (attacker.getStats()[i] * attacker.getStatChangesMult()[i]);
        double D = ((crit == 1.5) & (defender.getStatChangesMult()[i + 1] > 0)) ? (defender.getStats()[i + 1] * weatherDefMult) : (defender.getStats()[i + 1] * defender.getStatChangesMult()[i + 1] * weatherDefMult);
        // apply damage formula
        double[] products = {Math.floor((double) 11/25 * power * A/D +2), screenMult, fieldEffectsMoveMult , crit, random, STAB, typeEffectiveness};
        return floorMultiplication(products);
    }

    public int getMaxDamage(int attackerSide , int[] fieldEffects, Battler attacker, Battler defender, Move move){
        //IF(DEFENDER IS PROTECTED) -> RETURN 0
        if(defender.isProtected()){
            return 0;
        }
        //ELSE:
        // check if we need to use Atk-Def or SpA-SpD
        int i = (move.getCategory() == 0) ? 1 : 3;
        // calc power and all multipliers (with rng rolls if needed)
        double power = move.getBasePower();
        double weatherDefMult /*check if defender is ice/rock in snow/sand*/ = (move.getCategory() == 0 & fieldEffects[0] == 4 & sameType(defender, 6) | move.getCategory() == 1 & fieldEffects[0] == 3 & sameType(defender, 13)) ? 1.5 : 1;
        double critChance = (double) 1/24 * critChanceMult(attacker.getCritRate() + move.getCritRate());
        double crit = (rng.nextDouble() > critChance) ? 1 : 1.5;
        double STAB = (sameType(attacker, move)) ? 1.5 : 1;
        double screenMult = (fieldEffects[i + 5 - attackerSide] == 1 & crit == 1) ? 0.5 : 1;
        double typeEffectiveness = (typeChart[move.getType()][defender.getTyping()[0]] * typeChart[move.getType()][defender.getTyping()[1]]);
        double fieldEffectsMoveMult = fieldEffectsMoveMult(fieldEffects[0], fieldEffects[1], move.getType());
        // calc effective attacking and defending stats (CHECK IF CRIT)
        double A = ((crit == 1.5) & (attacker.getStatChangesMult()[i] < 0)) ? (attacker.getStats()[i]) : (attacker.getStats()[i] * attacker.getStatChangesMult()[i]);
        double D = ((crit == 1.5) & (defender.getStatChangesMult()[i + 1] > 0)) ? (defender.getStats()[i + 1] * weatherDefMult) : (defender.getStats()[i + 1] * defender.getStatChangesMult()[i + 1] * weatherDefMult);
        // apply damage formula
        double[] products = {Math.floor((double) 11/25 * power * A/D +2), screenMult, fieldEffectsMoveMult , crit, STAB, typeEffectiveness};
        return floorMultiplication(products);
    }

    public int applyMoveEffects(Battler attacker, Battler defender, Move move, int damageDealt){
        //IF (SPECIAL MOVES) -> PROTECTS OR RETURNS THE MOVEDEX N. TO APPLY THE FIELD EFFECT CONDITION
        if(move.getMovedexNumber() == 0){
            attacker.protect();
            return 0;
        } else if (1 <= move.getMovedexNumber() & move.getMovedexNumber() <= 12) {
            return move.getMovedexNumber();
        }
        //ELSE (NORMAL MOVES) -> ALWAYS RETURNS 0
        else{
            if (move.getSelfStatsChanges()[0] != 0) {
                //CALC RECOIL
                double recoil = - (double) move.getSelfStatsChanges()[0] / 100;
                //IF(MOVE IS STATUS) -> APPLY RECOIL/HEALING ON ATTACKER'S MAX-HP
                if(move.getCategory() == 2) {
                    attacker.damage((int) Math.floor(recoil * attacker.getStats()[0]));
                }
                //ELSE(MOVE IS ATTACKING) -> APPLY RECOIL ON DAMAGE DEALT TO THE OPPONENT
                else{
                    attacker.damage((int) Math.floor(recoil * damageDealt));
                }
            }
            for (int i = 1; i < 6; i++) {
                if (move.getSelfStatsChanges()[i] != 0)
                    attacker.changeStat(i, move.getSelfStatsChanges()[i]); //apply self stat changes
                if (move.getOppStatsChanges()[i] != 0 & !defender.isProtected()) { //check protect
                    if (rng.nextInt(1, 101) <= move.getChancesOfStatsChanges()[i]) //rng roll for stat change to the opponent
                        defender.changeStat(i, move.getOppStatsChanges()[i]); //apply stat changes to the opponent
                }
            }
            if(move.getCategory() == 2 & move.getCritRate() != 0){ //check if it's a status move that increases Crit Rate
                attacker.increaseCritRate(move.getCritRate()); //increase Crit Rate
            }

            for (int i = 0; i < 6; i++) {
                if (move.getChancesOfStatus()[i] != 0 & !defender.isProtected()) { //check protect
                    if (rng.nextInt(1, 101) <= move.getChancesOfStatus()[i]) { //rng roll for status to the opponent
                        defender.setStatus(i); //apply status change to the opponent
                    }
                }
            }
            return 0;
        }
    } //returns Field Effect if necessary

    public void applyStartOfTurnStatusEffects(Battler pokemon){
        // 0 = Poison, 1 = Freeze, 2 = Paralysis, 3 = Burn, 4 = Sleep, 5 = Flinch
        /* [0 = damage denominator (1/n, if n=0 -> no damage) ,
            1 = chance of ending at the start of the turn denominator (1/n, if n=0 -> no chance),
            2 = chance of ending at the end of the turn denominator (1/n, if n=0 -> no chance) ,
            3 = chance of flinching denominator (1/n, if n=0 -> no chance),
            4 = halved stat]  */
        int status = pokemon.getStatus();
        int endChance = pokemon.getStatusInformation()[1];
        int flinchChance = pokemon.getStatusInformation()[3];
        if(rng.nextDouble() <= (double) 1 / endChance){
            pokemon.resetStatus();
        }
        else{
            if(rng.nextDouble() <= (double) 1 / flinchChance){
                pokemon.flinch();
            }
            if(status == 1) {
                pokemon.freeze(); //turnsOfFreeze++
            }
            else if (status == 4) {
                pokemon.sleep(); //turnsOfSleep++
            }
        }
    }
        //the stats halved effect is already applied int the "PokemonPackage.Battler" class ".getStats()" method
    public void applyEndOfTurnStatusEffects(Battler pokemon){
        // 0 = Poison, 1 = Freeze, 2 = Paralysis, 3 = Burn, 4 = Sleep, 5 = Flinch
        /* [0 = damage denominator (1/n, if n=0 -> no damage) ,
            1 = chance of ending at the start of the turn denominator (1/n, if n=0 -> no chance),
            2 = chance of ending at the end of the turn denominator (1/n, if n=0 -> no chance) ,
            3 = chance of flinching denominator (1/n, if n=0 -> no chance),
            4 = halved stat]  */
        int endChance = pokemon.getStatusInformation()[2];
        int damage = pokemon.getStatusInformation()[0];
        if(rng.nextDouble() <= (double) 1 / endChance){
            pokemon.resetStatus();
        }
        else {
            if (damage != 0) {
                double recoil = (double) 1 / damage; //calc recoil
                pokemon.damage((int) Math.floor(recoil * pokemon.getStats()[0])); //apply recoil
            }
        }
    }
}
