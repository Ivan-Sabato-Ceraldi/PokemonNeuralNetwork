package Pokemon;

import Pokemon.Database.Pokedex;
import Pokemon.Exceptions.PokedexOutOfBoundsException;

public abstract class Pokemon {
    private final int pokedexNumber;
    private final int[] baseStats;
    private final int[] movePool;
    private final int[] typing;

//STATIC UTILITY METHODS
    @SuppressWarnings("SpellCheckingInspection")
    public static String getPokemonName(int pokedexNumber) {
        return switch (pokedexNumber) {
            case 1 -> "Bulbasaur";
            case 2 -> "Ivysaur";
            case 3 -> "Venusaur";
            case 4 -> "Charmander";
            case 5 -> "Charmeleon";
            case 6 -> "Charizard";
            case 7 -> "Squirtle";
            case 8 -> "Wartortle";
            case 9 -> "Blastoise";
            case 10 -> "Caterpie";
            case 11 -> "Metapod";
            case 12 -> "Butterfree";
            case 13 -> "Weedle";
            case 14 -> "Kakuna";
            case 15 -> "Beedrill";
            case 16 -> "Pidgey";
            case 17 -> "Pidgeotto";
            case 18 -> "Pidgeot";
            case 19 -> "Rattata";
            case 20 -> "Raticate";
            case 21 -> "Spearow";
            case 22 -> "Fearow";
            case 23 -> "Ekans";
            case 24 -> "Arbok";
            case 25 -> "Pikachu";
            case 26 -> "Raichu";
            case 27 -> "Sandshrew";
            case 28 -> "Sandslash";
            case 29 -> "Nidoran♀";
            case 30 -> "Nidorina";
            case 31 -> "Nidoqueen";
            case 32 -> "Nidoran♂";
            case 33 -> "Nidorino";
            case 34 -> "Nidoking";
            case 35 -> "Clefairy";
            case 36 -> "Clefable";
            case 37 -> "Vulpix";
            case 38 -> "Ninetales";
            case 39 -> "Jigglypuff";
            case 40 -> "Wigglytuff";
            case 41 -> "Zubat";
            case 42 -> "Golbat";
            case 43 -> "Oddish";
            case 44 -> "Gloom";
            case 45 -> "Vileplume";
            case 46 -> "Paras";
            case 47 -> "Parasect";
            case 48 -> "Venonat";
            case 49 -> "Venomoth";
            case 50 -> "Diglett";
            case 51 -> "Dugtrio";
            case 52 -> "Meowth";
            case 53 -> "Persian";
            case 54 -> "Psyduck";
            case 55 -> "Golduck";
            case 56 -> "Mankey";
            case 57 -> "Primeape";
            case 58 -> "Growlithe";
            case 59 -> "Arcanine";
            case 60 -> "Poliwag";
            case 61 -> "Poliwhirl";
            case 62 -> "Poliwrath";
            case 63 -> "Abra";
            case 64 -> "Kadabra";
            case 65 -> "Alakazam";
            case 66 -> "Machop";
            case 67 -> "Machoke";
            case 68 -> "Machamp";
            case 69 -> "Bellsprout";
            case 70 -> "Weepinbell";
            case 71 -> "Victreebel";
            case 72 -> "Tentacool";
            case 73 -> "Tentacruel";
            case 74 -> "Geodude";
            case 75 -> "Graveler";
            case 76 -> "Golem";
            case 77 -> "Ponyta";
            case 78 -> "Rapidash";
            case 79 -> "Slowpoke";
            case 80 -> "Slowbro";
            case 81 -> "Magnemite";
            case 82 -> "Magneton";
            case 83 -> "Farfetch'd";
            case 84 -> "Doduo";
            case 85 -> "Dodrio";
            case 86 -> "Seel";
            case 87 -> "Dewgong";
            case 88 -> "Grimer";
            case 89 -> "Muk";
            case 90 -> "Shellder";
            case 91 -> "Cloyster";
            case 92 -> "Gastly";
            case 93 -> "Haunter";
            case 94 -> "Gengar";
            case 95 -> "Onix";
            case 96 -> "Drowzee";
            case 97 -> "Hypno";
            case 98 -> "Krabby";
            case 99 -> "Kingler";
            case 100 -> "Voltorb";
            case 101 -> "Electrode";
            case 102 -> "Exeggcute";
            case 103 -> "Exeggutor";
            case 104 -> "Cubone";
            case 105 -> "Marowak";
            case 106 -> "Hitmonlee";
            case 107 -> "Hitmonchan";
            case 108 -> "Lickitung";
            case 109 -> "Koffing";
            case 110 -> "Weezing";
            case 111 -> "Rhyhorn";
            case 112 -> "Rhydon";
            case 113 -> "Chansey";
            case 114 -> "Tangela";
            case 115 -> "Kangaskhan";
            case 116 -> "Horsea";
            case 117 -> "Seadra";
            case 118 -> "Goldeen";
            case 119 -> "Seaking";
            case 120 -> "Staryu";
            case 121 -> "Starmie";
            case 122 -> "Mr. Mime";
            case 123 -> "Scyther";
            case 124 -> "Jynx";
            case 125 -> "Electabuzz";
            case 126 -> "Magmar";
            case 127 -> "Pinsir";
            case 128 -> "Tauros";
            case 129 -> "Magikarp";
            case 130 -> "Gyarados";
            case 131 -> "Lapras";
            case 132 -> "Ditto";
            case 133 -> "Eevee";
            case 134 -> "Vaporeon";
            case 135 -> "Jolteon";
            case 136 -> "Flareon";
            case 137 -> "Porygon";
            case 138 -> "Omanyte";
            case 139 -> "Omastar";
            case 140 -> "Kabuto";
            case 141 -> "Kabutops";
            case 142 -> "Aerodactyl";
            case 143 -> "Snorlax";
            case 144 -> "Articuno";
            case 145 -> "Zapdos";
            case 146 -> "Moltres";
            case 147 -> "Dratini";
            case 148 -> "Dragonair";
            case 149 -> "Dragonite";
            case 150 -> "Mewtwo";
            case 151 -> "Mew";
            default -> "Unknown Pokémon";
        };
    }



//CONSTRUCTOR
    //official Pokémon
    public Pokemon(int pokedexNumber) throws PokedexOutOfBoundsException {
        try {
            this.pokedexNumber = pokedexNumber;
            this.baseStats = Pokedex.pokedex[pokedexNumber][0];
            this.typing = Pokedex.pokedex[pokedexNumber][1];
            this.movePool = Pokedex.pokedex[pokedexNumber][2];
        }
        catch (ArrayIndexOutOfBoundsException e){
            throw new PokedexOutOfBoundsException(pokedexNumber);
        }

    }

    //custom Pokémon
    public Pokemon(int[] baseStats, int[] movePool, int[] typing) {
        this.pokedexNumber = -1;
        this.baseStats = baseStats;
        this.movePool = movePool;
        this.typing = typing;
    }

//GETTERS
    public int[] getBaseStats() {
        return baseStats;
    }

    public int[] getMovePool() {
        return movePool;
    }

    public int[] getTyping() {
        return typing;
    }

    public int getPokedexNumber() {
        return pokedexNumber;
    }

    @SuppressWarnings("StringConcatenationInLoop")
    public String getTypingName() {
        String ret = "";
        for (int type : typing) {
            ret += switch (type) {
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
            ret += " ";
        }
        return ret;
    }

    @SuppressWarnings("SpellCheckingInspection")
    public String getPokemonName() {
        return switch (pokedexNumber) {
            case 1 -> "Bulbasaur";
            case 2 -> "Ivysaur";
            case 3 -> "Venusaur";
            case 4 -> "Charmander";
            case 5 -> "Charmeleon";
            case 6 -> "Charizard";
            case 7 -> "Squirtle";
            case 8 -> "Wartortle";
            case 9 -> "Blastoise";
            case 10 -> "Caterpie";
            case 11 -> "Metapod";
            case 12 -> "Butterfree";
            case 13 -> "Weedle";
            case 14 -> "Kakuna";
            case 15 -> "Beedrill";
            case 16 -> "Pidgey";
            case 17 -> "Pidgeotto";
            case 18 -> "Pidgeot";
            case 19 -> "Rattata";
            case 20 -> "Raticate";
            case 21 -> "Spearow";
            case 22 -> "Fearow";
            case 23 -> "Ekans";
            case 24 -> "Arbok";
            case 25 -> "Pikachu";
            case 26 -> "Raichu";
            case 27 -> "Sandshrew";
            case 28 -> "Sandslash";
            case 29 -> "Nidoran♀";
            case 30 -> "Nidorina";
            case 31 -> "Nidoqueen";
            case 32 -> "Nidoran♂";
            case 33 -> "Nidorino";
            case 34 -> "Nidoking";
            case 35 -> "Clefairy";
            case 36 -> "Clefable";
            case 37 -> "Vulpix";
            case 38 -> "Ninetales";
            case 39 -> "Jigglypuff";
            case 40 -> "Wigglytuff";
            case 41 -> "Zubat";
            case 42 -> "Golbat";
            case 43 -> "Oddish";
            case 44 -> "Gloom";
            case 45 -> "Vileplume";
            case 46 -> "Paras";
            case 47 -> "Parasect";
            case 48 -> "Venonat";
            case 49 -> "Venomoth";
            case 50 -> "Diglett";
            case 51 -> "Dugtrio";
            case 52 -> "Meowth";
            case 53 -> "Persian";
            case 54 -> "Psyduck";
            case 55 -> "Golduck";
            case 56 -> "Mankey";
            case 57 -> "Primeape";
            case 58 -> "Growlithe";
            case 59 -> "Arcanine";
            case 60 -> "Poliwag";
            case 61 -> "Poliwhirl";
            case 62 -> "Poliwrath";
            case 63 -> "Abra";
            case 64 -> "Kadabra";
            case 65 -> "Alakazam";
            case 66 -> "Machop";
            case 67 -> "Machoke";
            case 68 -> "Machamp";
            case 69 -> "Bellsprout";
            case 70 -> "Weepinbell";
            case 71 -> "Victreebel";
            case 72 -> "Tentacool";
            case 73 -> "Tentacruel";
            case 74 -> "Geodude";
            case 75 -> "Graveler";
            case 76 -> "Golem";
            case 77 -> "Ponyta";
            case 78 -> "Rapidash";
            case 79 -> "Slowpoke";
            case 80 -> "Slowbro";
            case 81 -> "Magnemite";
            case 82 -> "Magneton";
            case 83 -> "Farfetch'd";
            case 84 -> "Doduo";
            case 85 -> "Dodrio";
            case 86 -> "Seel";
            case 87 -> "Dewgong";
            case 88 -> "Grimer";
            case 89 -> "Muk";
            case 90 -> "Shellder";
            case 91 -> "Cloyster";
            case 92 -> "Gastly";
            case 93 -> "Haunter";
            case 94 -> "Gengar";
            case 95 -> "Onix";
            case 96 -> "Drowzee";
            case 97 -> "Hypno";
            case 98 -> "Krabby";
            case 99 -> "Kingler";
            case 100 -> "Voltorb";
            case 101 -> "Electrode";
            case 102 -> "Exeggcute";
            case 103 -> "Exeggutor";
            case 104 -> "Cubone";
            case 105 -> "Marowak";
            case 106 -> "Hitmonlee";
            case 107 -> "Hitmonchan";
            case 108 -> "Lickitung";
            case 109 -> "Koffing";
            case 110 -> "Weezing";
            case 111 -> "Rhyhorn";
            case 112 -> "Rhydon";
            case 113 -> "Chansey";
            case 114 -> "Tangela";
            case 115 -> "Kangaskhan";
            case 116 -> "Horsea";
            case 117 -> "Seadra";
            case 118 -> "Goldeen";
            case 119 -> "Seaking";
            case 120 -> "Staryu";
            case 121 -> "Starmie";
            case 122 -> "Mr. Mime";
            case 123 -> "Scyther";
            case 124 -> "Jynx";
            case 125 -> "Electabuzz";
            case 126 -> "Magmar";
            case 127 -> "Pinsir";
            case 128 -> "Tauros";
            case 129 -> "Magikarp";
            case 130 -> "Gyarados";
            case 131 -> "Lapras";
            case 132 -> "Ditto";
            case 133 -> "Eevee";
            case 134 -> "Vaporeon";
            case 135 -> "Jolteon";
            case 136 -> "Flareon";
            case 137 -> "Porygon";
            case 138 -> "Omanyte";
            case 139 -> "Omastar";
            case 140 -> "Kabuto";
            case 141 -> "Kabutops";
            case 142 -> "Aerodactyl";
            case 143 -> "Snorlax";
            case 144 -> "Articuno";
            case 145 -> "Zapdos";
            case 146 -> "Moltres";
            case 147 -> "Dratini";
            case 148 -> "Dragonair";
            case 149 -> "Dragonite";
            case 150 -> "Mewtwo";
            case 151 -> "Mew";
            default -> "Unknown Pokémon";
        };
    }
}