package Pokemon;

import Pokemon.Database.Movedex;
import Pokemon.Exceptions.MovedexOutOfBoundsException;
import Pokemon.Exceptions.NoPPLeftException;

public class Move {
    private final int type;
    /*
    TYPE:
       0 = none
       else watch type chart online
    */
    private final int category;
    /*
    MOVE CATEGORIES:
        0 = physical
        1 = special
        2 = status
    */
    private final int basePower;
    private final int maxPP;
    private int PP;
    private final double accuracy;
    private final int priority;
    private final int critRate;
    private final int[] selfStatsChanges = new int[6];
    private final int[] oppStatsChanges = new int[6];
    private final int[] chancesOfStatsChanges = new int[6];
    private final int[] chancesOfStatus = new int[6];
    private final int movedexNumber;

//STATIC UTILITY METHODS
    public static String getMoveName(int movedexNumber) {
        return switch (movedexNumber) {
            case 0 -> "Protect";
            case 1 -> "Reflect";
            case 2 -> "Light Screen";
            case 3 -> "Sunny Day";
            case 4 -> "Rain Dance";
            case 5 -> "Sandstorm";
            case 6 -> "Snowscape";
            case 7 -> "Electric Terrain";
            case 8 -> "Grassy Terrain";
            case 9 -> "Misty Terrain";
            case 10 -> "Psychic Terrain";
            case 11 -> "Trick Room";
            case 12 -> "Tailwind";
            case 13 -> "Tackle";
            case 14 -> "Quick Attack";
            case 15 -> "Extreme Speed";
            case 16 -> "Fake Out";
            case 17 -> "Body Slam";
            case 18 -> "Double-Edge";
            case 19 -> "Swords Dance";
            case 20 -> "Shell Smash";
            case 21 -> "Belly Drum";
            case 22 -> "Recover";
            case 23 -> "Focus Energy";
            case 24 -> "Growl";
            case 25 -> "Leer";
            case 26 -> "Screech";
            case 27 -> "Scary Face";
            case 28 -> "Sing";
            case 29 -> "Ember";
            case 30 -> "Fire Punch";
            case 31 -> "Flamethrower";
            case 32 -> "Fire Blast";
            case 33 -> "Overheat";
            case 34 -> "Flare Blitz";
            case 35 -> "Will-O-Wisp";
            case 36 -> "Water Gun";
            case 37 -> "Waterfall";
            case 38 -> "Surf";
            case 39 -> "Hydro Pump";
            case 40 -> "Scald";
            case 41 -> "Liquidation";
            case 42 -> "Thunder Shock";
            case 43 -> "Thunder Punch";
            case 44 -> "Thunderbolt";
            case 45 -> "Thunder";
            case 46 -> "Discharge";
            case 47 -> "Volt Switch";
            case 48 -> "Wild Charge";
            case 49 -> "Thunder Wave";
            case 50 -> "Vine Whip";
            case 51 -> "Razor Leaf";
            case 52 -> "Energy Ball";
            case 53 -> "Spore";
            case 54 -> "Sleep Powder";
            case 55 -> "Stun Spore";
            case 56 -> "Ice Punch";
            case 57 -> "Ice Beam";
            case 58 -> "Blizzard";
            case 59 -> "Ice Spinner";
            case 60 -> "Mach Punch";
            case 61 -> "Karate Chop";
            case 62 -> "Submission";
            case 63 -> "Cross Chop";
            case 64 -> "Superpower";
            case 65 -> "Close Combat";
            case 66 -> "Aura Sphere";
            case 67 -> "Bulk Up";
            case 68 -> "Poison Sting";
            case 69 -> "Sludge";
            case 70 -> "Poison Jab";
            case 71 -> "Sludge Bomb";
            case 72 -> "Gunk Shot";
            case 73 -> "Poison Powder";
            case 74 -> "Toxic";
            case 75 -> "Earth Power";
            case 76 -> "Earthquake";
            case 77 -> "Peck";
            case 78 -> "Air Slash";
            case 79 -> "Drill Peck";
            case 80 -> "Hurricane";
            case 81 -> "Roost";
            case 82 -> "Confusion";
            case 83 -> "Zen Headbutt";
            case 84 -> "Psychic";
            case 85 -> "Calm Mind";
            case 86 -> "Agility";
            case 87 -> "Amnesia";
            case 88 -> "Hypnosis";
            case 89 -> "Twineedle";
            case 90 -> "Leech Life";
            case 91 -> "Bug Buzz";
            case 92 -> "Megahorn";
            case 93 -> "Quiver Dance";
            case 94 -> "Rock Throw";
            case 95 -> "Rock Slide";
            case 96 -> "Stone Edge";
            case 97 -> "Lick";
            case 98 -> "Shadow Sneak";
            case 99 -> "Shadow Ball";
            case 100 -> "Dragon Claw";
            case 101 -> "Dragon Pulse";
            case 102 -> "Dragon Dance";
            case 103 -> "Bite";
            case 104 -> "Crunch";
            case 105 -> "Dark Pulse";
            case 106 -> "Nasty Plot";
            case 107 -> "Flash Cannon";
            case 108 -> "Iron Head";
            case 109 -> "Iron Tail";
            case 110 -> "Iron Defense";
            case 111 -> "Metal Sound";
            case 112 -> "Dazzling Gleam";
            case 113 -> "Play Rough";
            case 114 -> "Moonblast";
            case 115 -> "NULL";
            default -> "Unknown PokemonPackage.Move";
        };
    }

//CONSTRUCTORS
    public Move(int movedexNumber) throws MovedexOutOfBoundsException {
        try {
            this.movedexNumber = movedexNumber;
            int[][] move = Movedex.movedex[movedexNumber];
            this.type = move[0][0];
            this.category = move[0][1];
            this.basePower = move[0][2];
            this.PP = this.maxPP = move[0][3];
            this.accuracy = move[0][4];
            this.priority = move[0][5];
            this.critRate = move[0][6];
            for (int i = 0; i < 6; i++) {
                this.selfStatsChanges[i] = move[1][i];
                this.oppStatsChanges[i] = move[2][i];
                this.chancesOfStatsChanges[i] = move[3][i];
                this.chancesOfStatus[i] = move[4][i];
            }
        } catch (ArrayIndexOutOfBoundsException e){
            throw new MovedexOutOfBoundsException(movedexNumber);
        }
    }

    public Move(int type, int category, int basePower, int maxPP, double accuracy, int priority, int critRate, int[] selfStatsChanges,int[] oppStatsChanges, int[] chancesOfStatsChanges,int[] chancesOfStatus) {
        this.movedexNumber = -1;
        this.type = type;
        this.category = category;
        this.basePower = basePower;
        this.PP = this.maxPP = maxPP;
        this.accuracy = accuracy;
        this.critRate = critRate;
        this.priority = priority;
        for (int i = 0; i < 6; i++) {
            this.selfStatsChanges[i] = selfStatsChanges[i];
            this.oppStatsChanges[i] = oppStatsChanges[i];
            this.chancesOfStatsChanges[i] = chancesOfStatsChanges[i];
            this.chancesOfStatus[i] = chancesOfStatus[i];
        }
    }

//BATTLE METHODS
    public void use() throws NoPPLeftException {
        if(PP > 0){
            PP--;
        }
        else throw new NoPPLeftException(movedexNumber);
    }

//GETTERS
    public String getMoveName() {
        return switch (movedexNumber) {
            case 0 -> "Protect";
            case 1 -> "Reflect";
            case 2 -> "Light Screen";
            case 3 -> "Sunny Day";
            case 4 -> "Rain Dance";
            case 5 -> "Sandstorm";
            case 6 -> "Snowscape";
            case 7 -> "Electric Terrain";
            case 8 -> "Grassy Terrain";
            case 9 -> "Misty Terrain";
            case 10 -> "Psychic Terrain";
            case 11 -> "Trick Room";
            case 12 -> "Tailwind";
            case 13 -> "Tackle";
            case 14 -> "Quick Attack";
            case 15 -> "Extreme Speed";
            case 16 -> "Fake Out";
            case 17 -> "Body Slam";
            case 18 -> "Double-Edge";
            case 19 -> "Swords Dance";
            case 20 -> "Shell Smash";
            case 21 -> "Belly Drum";
            case 22 -> "Recover";
            case 23 -> "Focus Energy";
            case 24 -> "Growl";
            case 25 -> "Leer";
            case 26 -> "Screech";
            case 27 -> "Scary Face";
            case 28 -> "Sing";
            case 29 -> "Ember";
            case 30 -> "Fire Punch";
            case 31 -> "Flamethrower";
            case 32 -> "Fire Blast";
            case 33 -> "Overheat";
            case 34 -> "Flare Blitz";
            case 35 -> "Will-O-Wisp";
            case 36 -> "Water Gun";
            case 37 -> "Waterfall";
            case 38 -> "Surf";
            case 39 -> "Hydro Pump";
            case 40 -> "Scald";
            case 41 -> "Liquidation";
            case 42 -> "Thunder Shock";
            case 43 -> "Thunder Punch";
            case 44 -> "Thunderbolt";
            case 45 -> "Thunder";
            case 46 -> "Discharge";
            case 47 -> "Volt Switch";
            case 48 -> "Wild Charge";
            case 49 -> "Thunder Wave";
            case 50 -> "Vine Whip";
            case 51 -> "Razor Leaf";
            case 52 -> "Energy Ball";
            case 53 -> "Spore";
            case 54 -> "Sleep Powder";
            case 55 -> "Stun Spore";
            case 56 -> "Ice Punch";
            case 57 -> "Ice Beam";
            case 58 -> "Blizzard";
            case 59 -> "Ice Spinner";
            case 60 -> "Mach Punch";
            case 61 -> "Karate Chop";
            case 62 -> "Submission";
            case 63 -> "Cross Chop";
            case 64 -> "Superpower";
            case 65 -> "Close Combat";
            case 66 -> "Aura Sphere";
            case 67 -> "Bulk Up";
            case 68 -> "Poison Sting";
            case 69 -> "Sludge";
            case 70 -> "Poison Jab";
            case 71 -> "Sludge Bomb";
            case 72 -> "Gunk Shot";
            case 73 -> "Poison Powder";
            case 74 -> "Toxic";
            case 75 -> "Earth Power";
            case 76 -> "Earthquake";
            case 77 -> "Peck";
            case 78 -> "Air Slash";
            case 79 -> "Drill Peck";
            case 80 -> "Hurricane";
            case 81 -> "Roost";
            case 82 -> "Confusion";
            case 83 -> "Zen Headbutt";
            case 84 -> "Psychic";
            case 85 -> "Calm Mind";
            case 86 -> "Agility";
            case 87 -> "Amnesia";
            case 88 -> "Hypnosis";
            case 89 -> "Twineedle";
            case 90 -> "Leech Life";
            case 91 -> "Bug Buzz";
            case 92 -> "Megahorn";
            case 93 -> "Quiver Dance";
            case 94 -> "Rock Throw";
            case 95 -> "Rock Slide";
            case 96 -> "Stone Edge";
            case 97 -> "Lick";
            case 98 -> "Shadow Sneak";
            case 99 -> "Shadow Ball";
            case 100 -> "Dragon Claw";
            case 101 -> "Dragon Pulse";
            case 102 -> "Dragon Dance";
            case 103 -> "Bite";
            case 104 -> "Crunch";
            case 105 -> "Dark Pulse";
            case 106 -> "Nasty Plot";
            case 107 -> "Flash Cannon";
            case 108 -> "Iron Head";
            case 109 -> "Iron Tail";
            case 110 -> "Iron Defense";
            case 111 -> "Metal Sound";
            case 112 -> "Dazzling Gleam";
            case 113 -> "Play Rough";
            case 114 -> "Moonblast";
            case 115 -> "NULL";
            default -> "Unknown PokemonPackage.Move";
        };
    }

    public int getType() {
        return type;
    }

    public String getTypeName(){
        return switch (type) {
            case 0 -> "NULL";
            case 1 -> "NORMAL";
            case 2 -> "FIRE";
            case 3 -> "WATER";
            case 4 -> "GRASS";
            case 5 -> "ELECTRIC";
            case 6 -> "ICE";
            case 7 -> "FIGHTING";
            case 8 -> "POISON";
            case 9 -> "GROUND";
            case 10 -> "FLYING";
            case 11 -> "PSYCHIC";
            case 12 -> "BUG";
            case 13 -> "ROCK";
            case 14 -> "GHOST";
            case 15 -> "DRAGON";
            case 16 -> "DARK";
            case 17 -> "STEEL";
            case 18 -> "FAIRY";
            default -> "ERROR";
        };
    }

    public int getBasePower() {
        return basePower;
    }

    public int getMaxPP() {
        return maxPP;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public int[] getChancesOfStatus() {
        return chancesOfStatus;
    }

    public int getCategory() {
        return category;
    }

    public int getPP() {
        return PP;
    }

    public int getCritRate() {
        return critRate;
    }

    public int[] getChancesOfStatsChanges() {
        return chancesOfStatsChanges;
    }

    public int getMovedexNumber() {
        return movedexNumber;
    }

    public int[] getOppStatsChanges() {
        return oppStatsChanges;
    }

    public int getPriority() {
        return priority;
    }

    public int[] getSelfStatsChanges() {
        return selfStatsChanges;
    }
}
