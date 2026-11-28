package Pokemon.Database;

@SuppressWarnings("SpellCheckingInspection")
public class Pokedex {
    public static int[][][] pokedex ={
            // --- 000: NULL ---
            {{0, 0, 0, 0, 0, 0}, {0,0}, {0}},
            // --- 001: BULBASAUR ---
            {
                    {45, 49, 49, 65, 65, 45},
                    {5, 8},
                    {0, 3, 13, 18, 19, 24, 50, 52, 54, 71, 74} // Nota: Spore (53) e Stun Spore (55) non sono legali su di lui in SV, impara Sleep Powder (54).
            },

            // --- 002: IVYSAUR ---
            {
                    {60, 62, 63, 80, 80, 60},
                    {5, 8},
                    {0, 3, 13, 18, 19, 24, 50, 52, 54, 71, 74}
            },

            // --- 003: VENUSAUR ---
            {
                    {80, 82, 83, 100, 100, 80},
                    {5, 8},
                    {0, 3, 13, 18, 19, 24, 50, 52, 54, 71, 74, 75, 76} // Aggiunge Earth Power (75) e Earthquake (76)
            },

            // --- 004: CHARMANDER ---
            {
                    {39, 52, 43, 60, 50, 65},
                    {2, 0},
                    {0, 3, 13, 18, 19, 21, 24, 25, 27, 29, 30, 31, 32, 33, 34, 35, 100, 102, 104}
            },

            // --- 005: CHARMELEON ---
            {
                    {58, 64, 58, 80, 65, 80},
                    {2, 0},
                    {0, 3, 13, 18, 19, 21, 24, 25, 27, 29, 30, 31, 32, 33, 34, 35, 100, 102, 104}
            },

            // --- 006: CHARIZARD ---
            {
                    {78, 84, 78, 109, 85, 100},
                    {2, 10},
                    {0, 3, 13, 18, 19, 21, 24, 25, 27, 29, 30, 31, 32, 33, 34, 35, 76, 78, 80, 81, 100, 102, 104} // Aggiunge Earthquake (76) e mosse Volante (78, 80, 81)
            },

            // --- 007: SQUIRTLE ---
            {
                    {44, 48, 65, 50, 64, 43},
                    {3, 0},                   // Water
                    {0, 4, 13, 17, 18, 20, 36, 37, 38, 39, 40, 41, 56, 57, 58, 59, 83, 110}
                    // Include: Protect, Rain Dance, Tackle, Body Slam, Double-Edge, Shell Smash, Water Gun, Waterfall, Surf, Hydro Pump, Scald, Liquidation, Ice Punch, Ice Beam, Blizzard, Ice Spinner, Zen Headbutt, Iron Defense
            },

            // --- 008: WARTORTLE ---
            {
                    {59, 63, 80, 65, 80, 58},
                    {3, 0},                   // Water
                    {0, 4, 13, 17, 18, 20, 36, 37, 38, 39, 40, 41, 56, 57, 58, 59, 83, 110}
            },

            // --- 009: BLASTOISE ---
            {
                    {79, 83, 100, 85, 105, 78},
                    {3, 0},                   // Water
                    {0, 4, 13, 17, 18, 20, 36, 37, 38, 39, 40, 41, 56, 57, 58, 59, 66, 76, 83, 107, 110}
                    // Aggiunge rispetto a Wartortle: Aura Sphere (66), Earthquake (76), Flash Cannon (107)
            },

            // --- 010: CATERPIE (Dati: Smogon SS/BDSP) ---
            {
                    {45, 30, 35, 20, 20, 45},
                    {12, 0},                  // Bug
                    {13}                      // Impara solo Tackle (13) tra le nostre mosse legali
            },

            // --- 011: METAPOD (Dati: Smogon SS/BDSP) ---
            {
                    {50, 20, 55, 25, 25, 30},
                    {12, 0},                  // Bug
                    {13, 110}                 // Tackle (13), Iron Defense (110 - usato come placeholder di Rafforzatore)
            },

            // --- 012: BUTTERFREE (Dati: Smogon SS) ---
            {
                    {60, 45, 50, 90, 80, 70},
                    {12, 10},                 // Bug / Flying
                    {0, 3, 4, 12, 13, 52, 54, 55, 73, 78, 80, 84, 91, 93, 99, 112}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Tackle, Energy Ball, Sleep Powder, Stun Spore, Poison Powder, Air Slash, Hurricane, Psychic, Bug Buzz, Quiver Dance, Shadow Ball, Dazzling Gleam
            },

            // --- 013: WEEDLE (Dati: Smogon BDSP) ---
            {
                    {40, 35, 30, 20, 20, 50},
                    {12, 8},                  // Bug / Poison
                    {13, 68}                  // Tackle, Poison Sting
            },

            // --- 014: KAKUNA (Dati: Smogon BDSP) ---
            {
                    {45, 25, 50, 25, 25, 35},
                    {12, 8},                  // Bug / Poison
                    {13, 68, 110}             // Tackle, Poison Sting, Iron Defense
            },

            // --- 015: BEEDRILL (Dati: Smogon BDSP) ---
            {
                    {65, 90, 40, 45, 80, 75},
                    {12, 8},                  // Bug / Poison
                    {0, 13, 19, 68, 70, 71, 74, 86, 89, 90, 92}
                    // Include: Protect, Tackle, Swords Dance, Poison Sting, Poison Jab, Sludge Bomb, Toxic, Agility, Twineedle, Leech Life, Megahorn
            },

            // --- 016: PIDGEY (Dati: Smogon BDSP) ---
            {
                    {40, 45, 40, 35, 35, 56},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 13, 14, 18, 78, 80, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Tackle, Quick Attack, Double-Edge, Air Slash, Hurricane, Roost, Agility
            },

            // --- 017: PIDGEOTTO (Dati: Smogon BDSP) ---
            {
                    {63, 60, 55, 50, 50, 71},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 13, 14, 18, 78, 80, 81, 86}
            },

            // --- 018: PIDGEOT (Dati: Smogon BDSP) ---
            {
                    {83, 80, 75, 70, 70, 101},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 13, 14, 18, 78, 80, 81, 86}
            },

            // --- 019: RATTATA (Dati: Smogon BDSP) ---
            {
                    {30, 56, 35, 25, 35, 72},
                    {1, 0},                   // Normal
                    {0, 3, 4, 13, 14, 17, 18, 44, 45, 49, 57, 58, 103, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Quick Attack, Body Slam, Double-Edge, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Bite, Crunch
            },

            // --- 020: RATICATE (Dati: Smogon BDSP) ---
            {
                    {55, 81, 60, 50, 70, 97},
                    {1, 0},                   // Normal
                    {0, 3, 4, 13, 14, 17, 18, 19, 44, 45, 49, 57, 58, 103, 104}
                    // Aggiunge rispetto a Rattata: Swords Dance (19)
            },

            // --- 021: SPEAROW (Dati: Smogon BDSP) ---
            {
                    {40, 60, 30, 31, 31, 70},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 13, 14, 18, 77, 79, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Tackle, Quick Attack, Double-Edge, Peck, Drill Peck, Roost, Agility
            },

            // --- 022: FEAROW (Dati: Smogon BDSP) ---
            {
                    {65, 90, 65, 61, 61, 100},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 13, 14, 18, 77, 79, 80, 81, 86}
                    // Aggiunge rispetto a Spearow: Hurricane (80)
            },

            // --- 023: EKANS ---
            {
                    {35, 60, 44, 40, 54, 55},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 18, 26, 27, 69, 70, 71, 72, 74, 76, 95, 103, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Double-Edge, Screech, Scary Face, Sludge, Poison Jab, Sludge Bomb, Gunk Shot, Toxic, Earthquake, Rock Slide, Bite, Crunch
            },

            // --- 024: ARBOK ---
            {
                    {60, 95, 69, 65, 79, 80},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 18, 19, 26, 27, 69, 70, 71, 72, 74, 76, 95, 103, 104}
                    // Aggiunge rispetto a Ekans: Swords Dance (19)
            },

            // --- 025: PIKACHU ---
            {
                    {35, 55, 40, 50, 50, 90},
                    {4, 0},                   // Electric
                    {0, 4, 14, 16, 17, 18, 38, 43, 44, 45, 46, 47, 48, 49, 86, 106, 109, 113}
                    // Include: Protect, Rain Dance, Quick Attack, Fake Out, Body Slam, Double-Edge, Surf, Thunder Punch, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Agility, Nasty Plot, Iron Tail, Play Rough
            },

            // --- 026: RAICHU ---
            {
                    {60, 90, 55, 90, 80, 110},
                    {4, 0},                   // Electric
                    {0, 4, 14, 16, 17, 18, 38, 43, 44, 45, 46, 47, 48, 49, 66, 86, 106, 109, 113}
                    // Aggiunge rispetto a Pikachu: Aura Sphere (66)
            },

            // --- 027: SANDSHREW ---
            {
                    {50, 75, 85, 20, 30, 40},
                    {9, 0},                   // Ground
                    {0, 3, 5, 17, 19, 70, 76, 86, 95, 96, 103}
                    // Include: Protect, Sunny Day, Sandstorm, Body Slam, Swords Dance, Poison Jab, Earthquake, Agility, Rock Slide, Stone Edge, Bite
            },

            // --- 028: SANDSLASH ---
            {
                    {75, 100, 110, 45, 55, 65},
                    {9, 0},                   // Ground
                    {0, 3, 5, 17, 19, 70, 76, 86, 95, 96, 103}
            },

            // --- 029: NIDORAN ♀ (Dati: Smogon BDSP) ---
            {
                    {55, 47, 52, 40, 40, 41},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 44, 45, 57, 58, 70, 71, 74, 103, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Thunderbolt, Thunder, Ice Beam, Blizzard, Poison Jab, Sludge Bomb, Toxic, Bite, Crunch
            },

            // --- 030: NIDORINA (Dati: Smogon BDSP) ---
            {
                    {70, 62, 67, 55, 55, 56},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 44, 45, 57, 58, 70, 71, 74, 103, 104}
            },

            // --- 031: NIDOQUEEN (Dati: Smogon BDSP) ---
            {
                    {90, 92, 87, 75, 85, 76},
                    {8, 9},                   // Poison / Ground
                    {0, 3, 4, 13, 31, 32, 38, 44, 45, 57, 58, 70, 71, 74, 75, 76, 95, 96, 99, 103, 104}
                    // Aggiunge rispetto a Nidorina: Flamethrower (31), Fire Blast (32), Surf (38), Earth Power (75), Earthquake (76), Rock Slide (95), Stone Edge (96), Shadow Ball (99)
            },

            // --- 032: NIDORAN ♂ (Dati: Smogon BDSP) ---
            {
                    {46, 57, 40, 40, 40, 50},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 44, 45, 57, 58, 70, 71, 74, 103, 104}
            },

            // --- 033: NIDORINO (Dati: Smogon BDSP) ---
            {
                    {61, 72, 57, 55, 55, 65},
                    {8, 0},                   // Poison
                    {0, 3, 4, 13, 44, 45, 57, 58, 70, 71, 74, 103, 104}
            },

            // --- 034: NIDOKING (Dati: Smogon BDSP) ---
            {
                    {81, 102, 77, 85, 75, 85},
                    {8, 9},                   // Poison / Ground
                    {0, 3, 4, 13, 31, 32, 38, 44, 45, 57, 58, 64, 70, 71, 74, 75, 76, 92, 95, 96, 99, 103, 104}
                    // Aggiunge rispetto a Nidorino: Copertura speciale/fisica estesa + Superpower (64) e Megahorn (92)
            },

            // --- 035: CLEFAIRY ---
            {
                    {70, 45, 48, 60, 65, 35},
                    {18, 0},                  // Fairy
                    {0, 1, 2, 3, 4, 6, 11, 17, 28, 31, 32, 44, 45, 49, 57, 58, 83, 84, 85, 87, 99, 112, 114}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Snowscape, Trick Room, Body Slam, Sing, Flamethrower, Fire Blast, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Zen Headbutt, Psychic, Calm Mind, Amnesia, Shadow Ball, Dazzling Gleam, Moonblast
            },

            // --- 036: CLEFABLE ---
            {
                    {95, 70, 73, 95, 90, 60},
                    {18, 0},                  // Fairy
                    {0, 1, 2, 3, 4, 6, 11, 17, 28, 31, 32, 44, 45, 49, 57, 58, 83, 84, 85, 87, 99, 112, 114}
            },

            // --- 037: VULPIX ---
            {
                    {38, 41, 40, 50, 65, 65},
                    {2, 0},                   // Fire
                    {0, 3, 14, 17, 29, 31, 32, 33, 34, 35, 52, 88, 105, 106}
                    // Include: Protect, Sunny Day, Quick Attack, Body Slam, Ember, Flamethrower, Fire Blast, Overheat, Flare Blitz, Will-O-Wisp, Energy Ball, Hypnosis, Dark Pulse, Nasty Plot
            },

            // --- 038: NINETALES ---
            {
                    {73, 76, 75, 81, 100, 100},
                    {2, 0},                   // Fire
                    {0, 3, 14, 17, 29, 31, 32, 33, 34, 35, 52, 85, 88, 105, 106}
                    // Aggiunge rispetto a Vulpix: Calm Mind (85)
            },

            // --- 039: JIGGLYPUFF ---
            {
                    {115, 45, 20, 45, 25, 20},
                    {1, 18},                  // Normal / Fairy
                    {0, 1, 2, 3, 4, 6, 13, 17, 18, 28, 31, 32, 44, 45, 48, 49, 57, 58, 84, 99, 112, 113}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Snowscape, Tackle, Body Slam, Double-Edge, Sing, Flamethrower, Fire Blast, Thunderbolt, Thunder, Wild Charge, Thunder Wave, Ice Beam, Blizzard, Psychic, Shadow Ball, Dazzling Gleam, Play Rough
            },

            // --- 040: WIGGLYTUFF ---
            {
                    {140, 70, 45, 85, 50, 45},
                    {1, 18},                  // Normal / Fairy
                    {0, 1, 2, 3, 4, 6, 13, 17, 18, 28, 31, 32, 44, 45, 48, 49, 57, 58, 84, 99, 112, 113}
            },

            // --- 041: ZUBAT (Dati: Smogon SS) ---
            {
                    {40, 45, 35, 30, 40, 55},
                    {8, 10},                  // Poison / Flying
                    {0, 3, 4, 14, 18, 71, 78, 80, 81, 83, 90, 103, 106}
                    // Include: Protect, Sunny Day, Rain Dance, Quick Attack, Double-Edge, Sludge Bomb, Air Slash, Hurricane, Roost, Zen Headbutt, Leech Life, Bite, Nasty Plot
            },

            // --- 042: GOLBAT (Dati: Smogon SS) ---
            {
                    {75, 80, 70, 65, 75, 90},
                    {8, 10},                  // Poison / Flying
                    {0, 3, 4, 14, 18, 64, 71, 78, 80, 81, 83, 90, 103, 104, 106}
                    // Aggiunge rispetto a Zubat: Superpower (64) e Crunch (104)
            },

            // --- 043: ODDISH ---
            {
                    {45, 50, 55, 75, 65, 30},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 8, 52, 54, 55, 71, 73, 74, 112, 114}
                    // Include: Protect, Sunny Day, Grassy Terrain, Energy Ball, Sleep Powder, Stun Spore, Sludge Bomb, Poison Powder, Toxic, Dazzling Gleam, Moonblast
            },

            // --- 044: GLOOM ---
            {
                    {60, 65, 70, 85, 75, 40},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 8, 52, 54, 55, 71, 73, 74, 112, 114}
            },

            // --- 045: VILEPLUME ---
            {
                    {75, 80, 85, 110, 90, 50},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 8, 52, 54, 55, 71, 73, 74, 112, 114}
            },

            // --- 046: PARAS (Dati: Smogon BDSP) ---
            {
                    {35, 70, 55, 45, 55, 25},
                    {12, 5},                  // Bug / Grass
                    {0, 3, 8, 19, 26, 52, 53, 55, 71, 73, 90}
                    // Include: Protect, Sunny Day, Grassy Terrain, Swords Dance, Screech, Energy Ball, Spore, Stun Spore, Sludge Bomb, Poison Powder, Leech Life
            },

            // --- 047: PARASECT (Dati: Smogon BDSP) ---
            {
                    {60, 95, 80, 60, 80, 30},
                    {12, 5},                  // Bug / Grass
                    {0, 3, 8, 19, 26, 52, 53, 55, 71, 73, 90}
            },

            // --- 048: VENONAT ---
            {
                    {60, 55, 50, 40, 55, 45},
                    {12, 8},                  // Bug / Poison
                    {0, 3, 4, 13, 26, 54, 55, 71, 73, 74, 84, 86, 90, 91}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Screech, Sleep Powder, Stun Spore, Sludge Bomb, Poison Powder, Toxic, Psychic, Agility, Leech Life, Bug Buzz
            },

            // --- 049: VENOMOTH ---
            {
                    {70, 65, 60, 90, 75, 90},
                    {12, 8},                  // Bug / Poison
                    {0, 3, 4, 12, 13, 14, 18, 26, 54, 55, 71, 73, 74, 78, 80, 81, 84, 86, 90, 91, 93, 112}
                    // Aggiunge rispetto a Venonat: Tailwind (12), Quick Attack (14), Double-Edge (18), Air Slash (78), Hurricane (80), Roost (81), Quiver Dance (93), Dazzling Gleam (112)
            },

            // --- 050: DIGLETT ---
            {
                    {10, 55, 25, 35, 45, 95},
                    {9, 0},                   // Ground
                    {0, 3, 5, 26, 71, 75, 76, 86, 95, 96}
                    // Include: Protect, Sunny Day, Sandstorm, Screech, Sludge Bomb, Earth Power, Earthquake, Agility, Rock Slide, Stone Edge
            },

            // --- 051: DUGTRIO ---
            {
                    {35, 100, 50, 50, 70, 120},
                    {9, 0},                   // Ground
                    {0, 3, 5, 19, 26, 71, 75, 76, 86, 95, 96}
                    // Aggiunge rispetto a Diglett: Swords Dance (19)
            },

            // --- 052: MEOWTH ---
            {
                    {40, 45, 35, 40, 40, 90},
                    {1, 0},                   // Normal
                    {0, 3, 4, 16, 17, 18, 26, 44, 45, 103, 104, 105, 106, 113}
                    // Include: Protect, Sunny Day, Rain Dance, Fake Out, Body Slam, Double-Edge, Screech, Thunderbolt, Thunder, Bite, Crunch, Dark Pulse, Nasty Plot, Play Rough
            },

            // --- 053: PERSIAN ---
            {
                    {65, 70, 60, 65, 65, 115},
                    {1, 0},                   // Normal
                    {0, 3, 4, 16, 17, 18, 26, 44, 45, 88, 103, 104, 105, 106, 113}
                    // Aggiunge rispetto a Meowth: Hypnosis (88)
            },

            // --- 054: PSYDUCK ---
            {
                    {50, 52, 48, 65, 50, 55},
                    {3, 0},                   // Water
                    {0, 4, 38, 39, 40, 41, 57, 58, 84, 85, 87, 88}
                    // Include: Protect, Rain Dance, Surf, Hydro Pump, Scald, Liquidation, Ice Beam, Blizzard, Psychic, Calm Mind, Amnesia, Hypnosis
            },

            // --- 055: GOLDUCK ---
            {
                    {80, 82, 78, 95, 80, 85},
                    {3, 0},                   // Water
                    {0, 4, 38, 39, 40, 41, 57, 58, 84, 85, 87, 88, 106}
                    // Aggiunge rispetto a Psyduck: Nasty Plot (106)
            },

            // --- 056: MANKEY ---
            {
                    {40, 80, 35, 35, 45, 70},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 13, 30, 43, 56, 63, 64, 65, 67, 70, 72, 76, 95, 96}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Fire Punch, Thunder Punch, Ice Punch, Cross Chop, Superpower, Close Combat, Bulk Up, Poison Jab, Gunk Shot, Earthquake, Rock Slide, Stone Edge
            },

            // --- 057: PRIMEAPE ---
            {
                    {65, 105, 60, 60, 70, 95},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 13, 30, 43, 56, 63, 64, 65, 67, 70, 72, 76, 95, 96}
            },

            // --- 058: GROWLITHE ---
            {
                    {55, 70, 45, 70, 50, 60},
                    {2, 0},                   // Fire
                    {0, 3, 29, 31, 32, 33, 34, 35, 48, 86, 104, 113}
                    // Include: Protect, Sunny Day, Ember, Flamethrower, Fire Blast, Overheat, Flare Blitz, Will-O-Wisp, Wild Charge, Agility, Crunch, Play Rough
            },

            // --- 059: ARCANINE ---
            {
                    {90, 110, 80, 100, 80, 95},
                    {2, 0},                   // Fire
                    {0, 3, 15, 29, 31, 32, 33, 34, 35, 48, 86, 104, 113}
                    // Aggiunge rispetto a Growlithe: Extreme Speed (15)
            },

            // --- 060: POLIWAG ---
            {
                    {40, 50, 40, 40, 40, 90},
                    {3, 0},                   // Water
                    {0, 4, 36, 38, 39, 40, 57, 58, 75, 84, 88}
                    // Include: Protect, Rain Dance, Water Gun, Surf, Hydro Pump, Scald, Ice Beam, Blizzard, Earth Power, Psychic, Hypnosis
            },

            // --- 061: POLIWHIRL ---
            {
                    {65, 65, 65, 50, 50, 90},
                    {3, 0},                   // Water
                    {0, 4, 21, 36, 38, 39, 40, 56, 57, 58, 75, 84, 88}
                    // Aggiunge rispetto a Poliwag: Belly Drum (21) e Ice Punch (56)
            },

            // --- 062: POLIWRATH ---
            {
                    {90, 95, 95, 70, 90, 70},
                    {3, 7},                   // Water / Fighting
                    {0, 4, 21, 36, 37, 38, 39, 40, 41, 56, 57, 58, 62, 65, 67, 70, 75, 76, 84, 88, 95}
                    // Aggiunge rispetto a Poliwhirl: Waterfall (37), Liquidation (41), Submission (62), Close Combat (65), Bulk Up (67), Poison Jab (70), Earthquake (76), Rock Slide (95)
            },

            // --- 063: ABRA (Dati: Smogon BDSP) ---
            {
                    {25, 20, 15, 105, 55, 90},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 11, 22, 30, 43, 49, 56, 82, 84, 85, 87, 88, 99, 112}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Trick Room, Recover, Fire Punch, Thunder Punch, Thunder Wave, Ice Punch, Confusion, Psychic, Calm Mind, Agility, Amnesia, Hypnosis, Shadow Ball, Dazzling Gleam
            },

            // --- 064: KADABRA (Dati: Smogon BDSP) ---
            {
                    {40, 35, 30, 120, 70, 105},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 11, 22, 30, 43, 49, 56, 82, 84, 85, 87, 88, 99, 112}
            },

            // --- 065: ALAKAZAM (Dati: Smogon BDSP/SV) ---
            {
                    {55, 50, 45, 135, 95, 120},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 11, 22, 30, 43, 49, 56, 66, 82, 84, 85, 87, 88, 99, 112}
                    // Aggiunge rispetto a Kadabra: Aura Sphere (66)
            },

            // --- 066: MACHOP (Dati: Smogon BDSP) ---
            {
                    {70, 80, 50, 35, 35, 35},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 13, 17, 18, 30, 43, 56, 62, 63, 64, 65, 67, 70, 76, 95, 96}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Body Slam, Double-Edge, Fire Punch, Thunder Punch, Ice Punch, Submission, Cross Chop, Superpower, Close Combat, Bulk Up, Poison Jab, Earthquake, Rock Slide, Stone Edge
            },

            // --- 067: MACHOKE (Dati: Smogon BDSP) ---
            {
                    {80, 100, 70, 50, 50, 45},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 13, 17, 18, 30, 43, 56, 62, 63, 64, 65, 67, 70, 76, 95, 96}
            },

            // --- 068: MACHAMP (Dati: Smogon BDSP) ---
            {
                    {90, 130, 80, 65, 85, 55},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 13, 17, 18, 30, 43, 56, 62, 63, 64, 65, 67, 70, 76, 95, 96}
            },

            // --- 069: BELLSPROUT ---
            {
                    {50, 75, 35, 70, 30, 40},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 13, 19, 50, 51, 52, 54, 55, 68, 70, 71, 73, 74}
                    // Include: Protect, Sunny Day, Tackle, Swords Dance, Vine Whip, Razor Leaf, Energy Ball, Sleep Powder, Stun Spore, Poison Sting, Poison Jab, Sludge Bomb, Poison Powder, Toxic
            },

            // --- 070: WEEPINBELL ---
            {
                    {65, 90, 50, 85, 45, 55},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 13, 19, 50, 51, 52, 54, 55, 68, 70, 71, 73, 74}
            },

            // --- 071: VICTREEBEL ---
            {
                    {80, 105, 65, 100, 70, 70},
                    {5, 8},                   // Grass / Poison
                    {0, 3, 13, 19, 50, 51, 52, 54, 55, 68, 70, 71, 72, 73, 74, 90, 104}
                    // Aggiunge rispetto a Weepinbell: Gunk Shot (72), Leech Life (90), Crunch (104)
            },

            // --- 072: TENTACOOL ---
            {
                    {40, 45, 35, 50, 100, 70},
                    {3, 8},                   // Water / Poison
                    {0, 4, 36, 37, 38, 39, 40, 41, 57, 58, 69, 71, 72, 74, 112}
                    // Include: Protect, Rain Dance, Water Gun, Waterfall, Surf, Hydro Pump, Scald, Liquidation, Ice Beam, Blizzard, Sludge, Sludge Bomb, Gunk Shot, Toxic, Dazzling Gleam
            },

            // --- 073: TENTACRUEL ---
            {
                    {80, 70, 65, 80, 120, 100},
                    {3, 8},                   // Water / Poison
                    {0, 4, 19, 36, 37, 38, 39, 40, 41, 57, 58, 69, 71, 72, 74, 112}
                    // Aggiunge rispetto a Tentacool: Swords Dance (19)
            },

            // --- 074: GEODUDE ---
            {
                    {40, 80, 100, 30, 30, 20},
                    {13, 9},                  // Rock / Ground
                    {0, 3, 5, 13, 17, 18, 30, 43, 76, 94, 95, 96, 110}
                    // Include: Protect, Sunny Day, Sandstorm, Tackle, Body Slam, Double-Edge, Fire Punch, Thunder Punch, Earthquake, Rock Throw, Rock Slide, Stone Edge, Iron Defense
            },

            // --- 075: GRAVELER ---
            {
                    {55, 95, 115, 45, 45, 35},
                    {13, 9},                  // Rock / Ground
                    {0, 3, 5, 13, 17, 18, 30, 43, 76, 94, 95, 96, 110}
            },

            // --- 076: GOLEM ---
            {
                    {80, 120, 130, 55, 65, 45},
                    {13, 9},                  // Rock / Ground
                    {0, 3, 5, 13, 17, 18, 30, 43, 64, 76, 94, 95, 96, 110}
                    // Aggiunge rispetto a Graveler: Superpower (64)
            },

            // --- 077: PONYTA (Dati: Smogon SS) ---
            {
                    {50, 85, 55, 65, 65, 90},
                    {2, 0},                   // Fire
                    {0, 3, 13, 14, 18, 27, 29, 31, 32, 33, 34, 35, 48, 49, 86}
                    // Include: Protect, Sunny Day, Tackle, Quick Attack, Double-Edge, Scary Face, Ember, Flamethrower, Fire Blast, Overheat, Flare Blitz, Will-O-Wisp, Wild Charge, Thunder Wave, Agility
            },

            // --- 078: RAPIDASH (Dati: Smogon SS) ---
            {
                    {65, 100, 70, 80, 80, 105},
                    {2, 0},                   // Fire
                    {0, 3, 13, 14, 18, 27, 29, 31, 32, 33, 34, 35, 48, 49, 86, 92}
                    // Aggiunge rispetto a Ponyta: Megahorn (92)
            },

            // --- 079: SLOWPOKE ---
            {
                    {90, 65, 65, 40, 40, 15},
                    {3, 11},                  // Water / Psychic
                    {0, 4, 6, 11, 13, 17, 21, 36, 38, 39, 40, 41, 49, 57, 58, 76, 82, 83, 84, 85, 87, 88, 99, 112}
                    // Include: Protect, Rain Dance, Snowscape, Trick Room, Tackle, Body Slam, Belly Drum, Water Gun, Surf, Hydro Pump, Scald, Liquidation, Thunder Wave, Ice Beam, Blizzard, Earthquake, Confusion, Zen Headbutt, Psychic, Calm Mind, Agility, Amnesia, Hypnosis, Shadow Ball, Dazzling Gleam
            },

            // --- 080: SLOWBRO ---
            {
                    {95, 75, 110, 100, 80, 30},
                    {3, 11},                  // Water / Psychic
                    {0, 1, 2, 4, 6, 11, 13, 17, 21, 36, 38, 39, 40, 41, 49, 57, 58, 66, 76, 82, 83, 84, 85, 87, 88, 99, 112, 113}
                    // Aggiunge rispetto a Slowpoke: Reflect (1), Light Screen (2), Aura Sphere (66), Play Rough (113)
            },

            // --- 081: MAGNEMITE ---
            {
                    {25, 35, 70, 95, 55, 45},
                    {4, 17},                  // Electric / Steel
                    {0, 1, 2, 3, 4, 5, 7, 13, 26, 44, 45, 46, 47, 48, 49, 107, 110, 111}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Sandstorm, Electric Terrain, Tackle, Screech, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Flash Cannon, Iron Defense, Metal Sound
            },

            // --- 082: MAGNETON ---
            {
                    {50, 60, 95, 120, 70, 70},
                    {4, 17},                  // Electric / Steel
                    {0, 1, 2, 3, 4, 5, 7, 13, 26, 44, 45, 46, 47, 48, 49, 107, 110, 111}
            },

            // --- 083: FARFETCH'D (Dati: Smogon SS) ---
            {
                    {52, 90, 55, 58, 62, 60},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 14, 17, 18, 19, 23, 70, 77, 78, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Quick Attack, Body Slam, Double-Edge, Swords Dance, Focus Energy, Poison Jab, Peck, Air Slash, Roost, Agility
            },

            // --- 084: DODUO ---
            {
                    {35, 85, 45, 35, 35, 75},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 14, 17, 18, 19, 24, 77, 79, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Quick Attack, Body Slam, Double-Edge, Swords Dance, Growl, Peck, Drill Peck, Roost, Agility
            },

            // --- 085: DODRIO ---
            {
                    {60, 110, 70, 60, 60, 110},
                    {1, 10},                  // Normal / Flying
                    {0, 3, 4, 12, 14, 17, 18, 19, 24, 77, 79, 81, 86}
            },

            // --- 086: SEEL ---
            {
                    {65, 45, 55, 45, 70, 45},
                    {3, 0},                   // Water
                    {0, 4, 6, 13, 17, 18, 36, 37, 38, 39, 57, 58, 59}
                    // Include: Protect, Rain Dance, Snowscape, Tackle, Body Slam, Double-Edge, Water Gun, Waterfall, Surf, Hydro Pump, Ice Beam, Blizzard, Ice Spinner
            },

            // --- 087: DEWGONG ---
            {
                    {90, 70, 80, 70, 95, 70},
                    {3, 6},                   // Water / Ice
                    {0, 4, 6, 13, 17, 18, 36, 37, 38, 39, 57, 58, 59}
            },

            // --- 088: GRIMER ---
            {
                    {80, 80, 50, 40, 50, 25},
                    {8, 0},                   // Poison
                    {0, 3, 4, 26, 27, 30, 31, 32, 43, 44, 49, 56, 69, 71, 72, 74, 99, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Screech, Scary Face, Fire Punch, Flamethrower, Fire Blast, Thunder Punch, Thunderbolt, Thunder Wave, Ice Punch, Sludge, Sludge Bomb, Gunk Shot, Toxic, Shadow Ball, Crunch
            },

            // --- 089: MUK ---
            {
                    {105, 105, 75, 65, 100, 50},
                    {8, 0},                   // Poison
                    {0, 3, 4, 26, 27, 30, 31, 32, 43, 44, 49, 56, 69, 71, 72, 74, 99, 104}
            },

            // --- 090: SHELLDER ---
            {
                    {30, 65, 100, 45, 25, 40},
                    {3, 0},                   // Water
                    {0, 4, 6, 13, 20, 36, 38, 39, 41, 57, 58, 110}
                    // Include: Protect, Rain Dance, Snowscape, Tackle, Shell Smash, Water Gun, Surf, Hydro Pump, Liquidation, Ice Beam, Blizzard, Iron Defense
            },

            // --- 091: CLOYSTER ---
            {
                    {50, 95, 180, 85, 45, 70},
                    {3, 6},                   // Water / Ice
                    {0, 4, 6, 13, 20, 36, 38, 39, 41, 57, 58, 110}
            },

            // --- 092: GASTLY ---
            {
                    {30, 35, 30, 100, 35, 80},
                    {14, 8},                  // Ghost / Poison
                    {0, 1, 2, 3, 4, 11, 30, 35, 43, 44, 45, 56, 71, 74, 84, 88, 97, 99, 105, 106, 112}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Trick Room, Fire Punch, Will-O-Wisp, Thunder Punch, Thunderbolt, Thunder, Ice Punch, Sludge Bomb, Toxic, Psychic, Hypnosis, Lick, Shadow Ball, Dark Pulse, Nasty Plot, Dazzling Gleam
            },

            // --- 093: HAUNTER ---
            {
                    {45, 50, 45, 115, 55, 95},
                    {14, 8},                  // Ghost / Poison
                    {0, 1, 2, 3, 4, 11, 30, 35, 43, 44, 45, 56, 71, 74, 84, 88, 97, 99, 105, 106, 112}
            },

            // --- 094: GENGAR ---
            {
                    {60, 65, 60, 130, 75, 110},
                    {14, 8},                  // Ghost / Poison
                    {0, 1, 2, 3, 4, 11, 13, 30, 35, 43, 44, 45, 56, 71, 74, 84, 88, 97, 99, 105, 106, 112}
                    // Aggiunge rispetto a Haunter: Tackle (13)
            },

            // --- 095: ONIX (Dati: Smogon SS) ---
            {
                    {35, 45, 160, 30, 45, 70},
                    {13, 9},                  // Rock / Ground
                    {0, 3, 5, 13, 18, 26, 27, 76, 94, 95, 96, 102, 109, 110}
                    // Include: Protect, Sunny Day, Sandstorm, Tackle, Double-Edge, Screech, Scary Face, Earthquake, Rock Throw, Rock Slide, Stone Edge, Dragon Dance, Iron Tail, Iron Defense
            },

            // --- 096: DROWZEE ---
            {
                    {60, 48, 45, 43, 90, 42},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 11, 30, 43, 49, 56, 82, 83, 84, 85, 88, 99, 112, 106}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Rain Dance, Trick Room, Fire Punch, Thunder Punch, Thunder Wave, Ice Punch, Confusion, Zen Headbutt, Psychic, Calm Mind, Hypnosis, Shadow Ball, Dazzling Gleam, Nasty Plot
            },

            // --- 097: HYPNO ---
            {
                    {85, 73, 70, 73, 115, 67},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 11, 30, 43, 49, 56, 67, 82, 83, 84, 85, 88, 99, 112, 106}
                    // Aggiunge rispetto a Drowzee: Bulk Up (67)
            },

            // --- 098: KRABBY (Dati: Smogon SS) ---
            {
                    {30, 105, 90, 25, 25, 50},
                    {3, 0},                   // Water
                    {0, 4, 17, 18, 19, 36, 38, 39, 41, 57, 58, 86, 95, 104, 110}
                    // Include: Protect, Rain Dance, Body Slam, Double-Edge, Swords Dance, Water Gun, Surf, Hydro Pump, Liquidation, Ice Beam, Blizzard, Agility, Rock Slide, Crunch, Iron Defense
            },

            // --- 099: KINGLER (Dati: Smogon SS) ---
            {
                    {55, 130, 115, 50, 50, 75},
                    {3, 0},                   // Water
                    {0, 4, 17, 18, 19, 36, 38, 39, 41, 57, 58, 86, 95, 104, 110}
            },

            // --- 100: VOLTORB ---
            {
                    {40, 30, 50, 55, 55, 100},
                    {4, 0},                   // Electric
                    {0, 2, 4, 7, 13, 14, 44, 45, 46, 47, 48, 49, 86}
                    // Include: Protect, Light Screen, Rain Dance, Electric Terrain, Tackle, Quick Attack, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Agility
            },

            // --- 101: ELECTRODE ---
            {
                    {60, 50, 70, 80, 80, 150},
                    {4, 0},                   // Electric
                    {0, 2, 4, 7, 13, 14, 44, 45, 46, 47, 48, 49, 86}
                    // Include: Protect, Light Screen, Rain Dance, Electric Terrain, Tackle, Quick Attack, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Agility
            },

            // --- 102: EXEGGCUTE ---
            {
                    {60, 40, 80, 60, 45, 40},
                    {5, 11},                  // Grass / Psychic
                    {0, 1, 2, 3, 8, 10, 52, 54, 55, 73, 82, 84, 85, 88, 99, 112}
                    // Include: Protect, Reflect, Light Screen, Sunny Day, Grassy Terrain, Psychic Terrain, Energy Ball, Sleep Powder, Stun Spore, Poison Powder, Confusion, Psychic, Calm Mind, Hypnosis, Shadow Ball, Dazzling Gleam
            },

            // --- 103: EXEGGUTOR ---
            {
                    {95, 95, 85, 125, 75, 55},
                    {5, 11},                  // Grass / Psychic
                    {0, 1, 2, 3, 8, 10, 52, 54, 55, 73, 76, 82, 83, 84, 85, 88, 99, 112}
                    // Aggiunge rispetto a Exeggcute: Earthquake (76), Zen Headbutt (83)
            },

            // --- 104: CUBONE (Dati: Smogon SS) ---
            {
                    {50, 50, 95, 40, 50, 35},
                    {9, 0},                   // Ground
                    {0, 3, 4, 5, 17, 18, 21, 30, 43, 56, 76, 83, 94, 95, 96, 110}
                    // Include: Protect, Sunny Day, Rain Dance, Sandstorm, Body Slam, Double-Edge, Belly Drum, Fire Punch, Thunder Punch, Ice Punch, Earthquake, Zen Headbutt, Rock Throw, Rock Slide, Stone Edge, Iron Defense
            },

            // --- 105: MAROWAK (Dati: Smogon SS) ---
            {
                    {60, 80, 110, 50, 80, 45},
                    {9, 0},                   // Ground
                    {0, 3, 4, 5, 17, 18, 19, 21, 30, 43, 56, 76, 83, 94, 95, 96, 110}
                    // Aggiunge rispetto a Cubone: Swords Dance (19)
            },

            // --- 106: HITMONLEE ---
            {
                    {50, 120, 53, 35, 110, 87},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 16, 18, 60, 64, 65, 67, 70, 76, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Fake Out, Double-Edge, Mach Punch, Superpower, Close Combat, Bulk Up, Poison Jab, Earthquake, Agility
            },

            // --- 107: HITMONCHAN ---
            {
                    {50, 105, 79, 35, 110, 76},
                    {7, 0},                   // Fighting
                    {0, 3, 4, 16, 30, 43, 56, 60, 65, 67, 86, 95, 96}
                    // Include: Protect, Sunny Day, Rain Dance, Fake Out, Fire Punch, Thunder Punch, Ice Punch, Mach Punch, Close Combat, Bulk Up, Agility, Rock Slide, Stone Edge
            },

            // --- 108: LICKITUNG ---
            {
                    {90, 55, 75, 60, 75, 30},
                    {1, 0},                   // Normal
                    {0, 3, 4, 5, 6, 17, 18, 19, 21, 30, 31, 32, 38, 39, 43, 44, 45, 56, 57, 58, 76, 83, 97, 99, 104}
                    // Include un'enorme copertura: Elementali fisici/speciali, Surf, Hydro Pump, Earthquake, Swords Dance, Belly Drum, Lick, Shadow Ball, Crunch
            },

            // --- 109: KOFFING ---
            {
                    {40, 65, 95, 60, 45, 35},
                    {8, 0},                   // Poison
                    {0, 3, 4, 31, 32, 33, 35, 44, 45, 69, 71, 74, 105}
                    // Include: Protect, Sunny Day, Rain Dance, Flamethrower, Fire Blast, Overheat, Will-O-Wisp, Thunderbolt, Thunder, Sludge, Sludge Bomb, Toxic, Dark Pulse
            },

            // --- 110: WEEZING ---
            {
                    {65, 90, 120, 85, 70, 60},
                    {8, 0},                   // Poison
                    {0, 3, 4, 31, 32, 33, 35, 44, 45, 69, 71, 74, 105, 107}
                    // Aggiunge rispetto a Koffing: Flash Cannon (107)
            },

            // --- 111: RHYHORN ---
            {
                    {80, 85, 95, 30, 30, 25},
                    {9, 13},                  // Ground / Rock
                    {0, 3, 4, 5, 19, 27, 31, 32, 44, 45, 57, 58, 76, 94, 95, 96, 104, 109, 110}
                    // Include: Protect, Sunny Day, Rain Dance, Sandstorm, Swords Dance, Scary Face, Flamethrower, Fire Blast, Thunderbolt, Thunder, Ice Beam, Blizzard, Earthquake, Rock Throw, Rock Slide, Stone Edge, Crunch, Iron Tail, Iron Defense
            },

            // --- 112: RHYDON ---
            {
                    {105, 130, 120, 45, 45, 40},
                    {9, 13},                  // Ground / Rock
                    {0, 3, 4, 5, 19, 27, 30, 31, 32, 38, 39, 43, 44, 45, 56, 57, 58, 64, 76, 94, 95, 96, 104, 109, 110}
                    // Aggiunge rispetto a Rhyhorn: Fire/Thunder/Ice Punch (30, 43, 56), Surf (38), Hydro Pump (39), Superpower (64)
            },

            // --- 113: CHANSEY ---
            {
                    {250, 5, 5, 35, 105, 50},
                    {1, 0},                   // Normal
                    {0, 2, 3, 4, 6, 22, 28, 31, 32, 44, 45, 49, 57, 58, 85, 99, 112}
                    // Nota: Covauova ha lo stesso effetto di Cura/Recover (22). Include Sing (28) e un'ampia copertura speciale.
            },

            // --- 114: TANGELA (Dati: Smogon SS) ---
            {
                    {65, 55, 115, 100, 40, 60},
                    {5, 0},                   // Grass
                    {0, 1, 3, 8, 19, 50, 51, 52, 54, 55, 71, 73}
                    // Include: Protect, Reflect, Sunny Day, Grassy Terrain, Swords Dance, Vine Whip, Razor Leaf, Energy Ball, Sleep Powder, Stun Spore, Sludge Bomb, Poison Powder
            },

            // --- 115: KANGASKHAN (Dati: Smogon SS) ---
            {
                    {105, 95, 80, 40, 80, 90},
                    {1, 0},                   // Normal
                    {0, 3, 4, 16, 17, 18, 30, 31, 32, 38, 39, 43, 44, 45, 56, 57, 58, 76, 95, 99, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Fake Out, Body Slam, Double-Edge, Pugni Elementali, Surf, Hydro Pump, Thunderbolt, Thunder, Ice Beam, Blizzard, Earthquake, Rock Slide, Shadow Ball, Crunch
            },

            // --- 116: HORSEA ---
            {
                    {30, 40, 70, 70, 25, 60},
                    {3, 0},                   // Water
                    {0, 4, 36, 38, 39, 40, 57, 58, 86, 101}
                    // Include: Protect, Rain Dance, Water Gun, Surf, Hydro Pump, Scald, Ice Beam, Blizzard, Agility, Dragon Pulse
            },

            // --- 117: SEADRA ---
            {
                    {55, 65, 95, 95, 45, 85},
                    {3, 0},                   // Water
                    {0, 4, 36, 38, 39, 40, 57, 58, 86, 101, 107}
                    // Aggiunge rispetto a Horsea: Flash Cannon (107)
            },

            // --- 118: GOLDEEN (Dati: Smogon SS) ---
            {
                    {45, 67, 60, 35, 50, 63},
                    {3, 0},                   // Water
                    {0, 4, 12, 36, 37, 38, 39, 40, 57, 58, 70, 86}
                    // Include: Protect, Rain Dance, Tailwind, Water Gun, Waterfall, Surf, Hydro Pump, Scald, Ice Beam, Blizzard, Poison Jab, Agility
            },

            // --- 119: SEAKING (Dati: Smogon SS) ---
            {
                    {80, 92, 65, 65, 80, 68},
                    {3, 0},                   // Water
                    {0, 4, 12, 19, 36, 37, 38, 39, 40, 57, 58, 70, 86, 92}
                    // Aggiunge rispetto a Goldeen: Swords Dance (19) e Megahorn (92)
            },

            // --- 120: STARYU (Dati: Smogon SS) ---
            {
                    {30, 45, 55, 70, 55, 85},
                    {3, 0},                   // Water
                    {0, 1, 2, 4, 6, 22, 36, 38, 39, 40, 44, 45, 49, 57, 58, 84, 86, 107, 112}
                    // Include: Protect, Reflect, Light Screen, Rain Dance, Snowscape, Recover, Idromosse, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Psychic, Agility, Flash Cannon, Dazzling Gleam
            },

            // --- 121: STARMIE ---
            {
                    {60, 75, 85, 100, 85, 115},
                    {3, 11},                  // Water / Psychic
                    {0, 1, 2, 4, 6, 22, 36, 38, 39, 40, 44, 45, 49, 57, 58, 66, 84, 85, 86, 107, 112}
                    // Include: Protect, Reflect, Light Screen, Rain Dance, Snowscape, Recover, Idromosse, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Aura Sphere, Psychic, Calm Mind, Agility, Flash Cannon, Dazzling Gleam
            },

            // --- 122: MR. MIME ---
            {
                    {40, 45, 65, 100, 120, 90},
                    {11, 18},                 // Psychic / Fairy
                    {0, 1, 2, 3, 4, 6, 11, 16, 44, 45, 49, 82, 83, 84, 85, 87, 88, 99, 106, 112, 113}
                    // Include: Protect, Screen, Setup, Trick Room, Fake Out, Thunderbolt, Thunder Wave, Confusion, Zen Headbutt, Psychic, Calm Mind, Hypnosis, Shadow Ball, Nasty Plot, Dazzling Gleam, Play Rough
            },

            // --- 123: SCYTHER ---
            {
                    {70, 110, 80, 55, 55, 105},
                    {12, 10},                 // Bug / Flying
                    {0, 3, 4, 12, 14, 18, 19, 26, 27, 78, 81, 86, 90, 103, 104}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Quick Attack, Double-Edge, Swords Dance, Screech, Scary Face, Air Slash, Roost, Agility, Leech Life, Bite, Crunch
            },

            // --- 124: JYNX (Dati: Smogon SS) ---
            {
                    {65, 50, 35, 115, 95, 95},
                    {6, 11},                  // Ice / Psychic
                    {0, 1, 2, 4, 6, 17, 18, 28, 56, 57, 58, 82, 83, 84, 85, 87, 99, 105, 106, 112}
                    // Include: Protect, Reflect, Light Screen, Rain Dance, Snowscape, Body Slam, Double-Edge, Sing, Ice Punch, Ice Beam, Blizzard, Confusion, Zen Headbutt, Psychic, Calm Mind, Amnesia, Shadow Ball, Dark Pulse, Nasty Plot, Dazzling Gleam
            },

            // --- 125: ELECTABUZZ ---
            {
                    {65, 83, 57, 85, 85, 105},
                    {4, 0},                   // Electric
                    {0, 4, 7, 14, 30, 43, 44, 45, 46, 47, 48, 49, 56, 67, 83, 84, 104, 108}
                    // Include: Protect, Rain Dance, Electric Terrain, Quick Attack, Fire Punch, Thunder Punch, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Ice Punch, Bulk Up, Zen Headbutt, Psychic, Crunch, Iron Head
            },

            // --- 126: MAGMAR ---
            {
                    {65, 95, 57, 100, 85, 93},
                    {2, 0},                   // Fire
                    {0, 3, 29, 30, 31, 32, 33, 34, 35, 43, 71, 95}
                    // Include: Protect, Sunny Day, Ember, Fire Punch, Flamethrower, Fire Blast, Overheat, Flare Blitz, Will-O-Wisp, Thunder Punch, Sludge Bomb, Rock Slide
            },

            // --- 127: PINSIR (Dati: Smogon SS) ---
            {
                    {65, 125, 100, 55, 70, 85},
                    {12, 0},                  // Bug
                    {0, 3, 4, 13, 18, 19, 23, 64, 65, 67, 76, 90, 95, 96, 104, 110}
                    // Include: Protect, Sunny Day, Rain Dance, Tackle, Double-Edge, Swords Dance, Focus Energy, Superpower, Close Combat, Bulk Up, Earthquake, Leech Life, Rock Slide, Stone Edge, Crunch, Iron Defense
            },

            // --- 128: TAUROS ---
            {
                    {75, 100, 95, 40, 70, 110},
                    {1, 0},                   // Normal
                    {0, 3, 4, 5, 13, 17, 18, 27, 31, 32, 44, 45, 49, 57, 58, 65, 76, 83, 95, 96, 104, 108}
                    // Copertura eccezionale per Tauros, incluse Close Combat (65), Earthquake (76), e Iron Head (108).
            },

            // --- 129: MAGIKARP ---
            {
                    {20, 10, 55, 15, 20, 80},
                    {3, 0},                   // Water
                    {13}                      // Legalmente tra le nostre mosse impara solo Tackle (13)
            },

            // --- 130: GYARADOS ---
            {
                    {95, 125, 79, 60, 100, 81},
                    {3, 10},                  // Water / Flying
                    {0, 3, 4, 6, 13, 17, 18, 24, 25, 27, 31, 32, 37, 38, 39, 40, 44, 45, 57, 58, 80, 102, 103, 104, 105, 108}
                    // Include: Protect, Metei, Normalità, Growl, Leer, Scary Face, Flamethrower, Fire Blast, Waterfall, Surf, Hydro Pump, Scald, Elettro/Ghiaccio base, Hurricane, Dragon Dance, Bite, Crunch, Dark Pulse, Iron Head
            },

            // --- 131: LAPRAS ---
            {
                    {130, 85, 80, 85, 95, 60},
                    {3, 6},                   // Water / Ice
                    {0, 4, 6, 13, 17, 18, 28, 36, 37, 38, 39, 40, 41, 44, 45, 49, 57, 58, 59, 84, 112}
                    // Include: Protect, Rain/Snow, Normalità, Sing, Idromosse totali, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Ice Spinner, Psychic, Dazzling Gleam
            },

            // --- 132: DITTO ---
            {
                    {48, 48, 48, 48, 48, 48},
                    {1, 0},                   // Normal
                    {}                        // Non impara nessuna delle nostre mosse (usa solo Trasformazione)
            },

            // --- 133: EEVEE ---
            {
                    {55, 55, 50, 45, 65, 55},
                    {1, 0},                   // Normal
                    {0, 3, 4, 6, 13, 14, 17, 18, 24, 103}
                    // Include: Protect, Sunny Day, Rain Dance, Snowscape, Tackle, Quick Attack, Body Slam, Double-Edge, Growl, Bite
            },

            // --- 134: VAPOREON ---
            {
                    {130, 65, 60, 110, 95, 65},
                    {3, 0},                   // Water
                    {0, 4, 6, 13, 14, 17, 18, 24, 36, 37, 38, 39, 40, 41, 57, 58, 103, 110}
                    // Aggiunge rispetto a Eevee: Idromosse (36-41), Ice Beam (57), Blizzard (58), Iron Defense (110)
            },

            // --- 135: JOLTEON ---
            {
                    {65, 65, 60, 110, 95, 130},
                    {4, 0},                   // Electric
                    {0, 4, 13, 14, 17, 18, 24, 44, 45, 46, 47, 48, 49, 86, 103}
                    // Aggiunge rispetto a Eevee: Elettromosse (44-49), Agility (86)
            },

            // --- 136: FLAREON ---
            {
                    {65, 130, 60, 95, 110, 65},
                    {2, 0},                   // Fire
                    {0, 3, 13, 14, 17, 18, 24, 29, 31, 32, 33, 34, 35, 103}
                    // Aggiunge rispetto a Eevee: Fuogomosse (29-35)
            },

            // --- 137: PORYGON ---
            {
                    {65, 60, 70, 85, 75, 40},
                    {1, 0},                   // Normal
                    {0, 4, 6, 13, 14, 17, 18, 22, 44, 45, 49, 57, 58, 84, 86, 99, 105, 112}
                    // Include: Protect, Metei, Normalità, Recover (22), Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Psychic, Agility, Shadow Ball, Dark Pulse, Dazzling Gleam
            },

            // --- 138: OMANYTE (Dati: Smogon SS) ---
            {
                    {35, 40, 100, 90, 55, 35},
                    {13, 3},                  // Rock / Water
                    {0, 4, 5, 6, 13, 17, 20, 36, 38, 39, 40, 57, 58, 75, 95, 107, 110}
                    // Include: Protect, Rain/Sand/Snow, Tackle, Body Slam, Shell Smash (20), Idromosse, Ice Beam, Blizzard, Earth Power (75), Rock Slide, Flash Cannon, Iron Defense
            },

            // --- 139: OMASTAR (Dati: Smogon SS) ---
            {
                    {70, 60, 125, 115, 70, 55},
                    {13, 3},                  // Rock / Water
                    {0, 4, 5, 6, 13, 17, 20, 36, 38, 39, 40, 41, 57, 58, 75, 95, 96, 107, 110}
                    // Aggiunge rispetto a Omanyte: Liquidation (41), Stone Edge (96)
            },

            // --- 140: KABUTO (Dati: Smogon SS) ---
            {
                    {30, 80, 90, 55, 45, 55},
                    {13, 3},                  // Rock / Water
                    {0, 4, 5, 13, 18, 19, 36, 37, 38, 41, 57, 58, 75, 90, 95, 110}
                    // Include: Protect, Rain/Sand, Tackle, Double-Edge, Swords Dance (19), Water Gun, Waterfall, Surf, Liquidation, Ice Beam, Blizzard, Earth Power, Leech Life, Rock Slide, Iron Defense
            },

            // --- 141: KABUTOPS (Dati: Smogon SS) ---
            {
                    {60, 115, 105, 65, 70, 80},
                    {13, 3},                  // Rock / Water
                    {0, 4, 5, 13, 14, 17, 18, 19, 37, 38, 41, 75, 78, 90, 95, 96, 110}
                    // Include: Protect, Rain Dance, Sandstorm, Tackle, Quick Attack, Body Slam, Double-Edge, Swords Dance, Waterfall, Surf, Liquidation, Earth Power, Air Slash, Leech Life, Rock Slide, Stone Edge, Iron Defense
            },

            // --- 142: AERODACTYL (Dati: Smogon SS) ---
            {
                    {80, 105, 65, 60, 75, 130},
                    {13, 10},                 // Rock / Flying
                    {0, 3, 4, 5, 12, 13, 18, 76, 78, 80, 81, 86, 94, 95, 96, 102, 103, 104, 108}
                    // Include: Protect, Setup meteo, Tailwind, Normalità, Earthquake, Air Slash, Hurricane, Roost, Agility, Rock Throw, Rock Slide, Stone Edge, Dragon Dance, Bite, Crunch, Iron Head
            },

            // --- 143: SNORLAX ---
            {
                    {160, 110, 65, 65, 110, 30},
                    {1, 0},                   // Normal
                    {0, 3, 4, 5, 6, 13, 17, 18, 19, 21, 30, 31, 32, 38, 39, 43, 44, 45, 48, 49, 56, 57, 58, 64, 72, 75, 76, 83, 84, 87, 95, 96, 97, 99, 103, 104, 105, 108, 109, 110, 113}
                    // Movepool colossale. Include: Setup offensivi (19, 21), Pugni Elementali, Surf, Hydro Pump, coperture speciali pesanti, Earthquake, Crunch e utility.
            },

            // --- 144: ARTICUNO ---
            {
                    {90, 85, 100, 95, 125, 85},
                    {6, 10},                  // Ice / Flying
                    {0, 3, 4, 6, 12, 57, 58, 78, 80, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Snowscape, Tailwind, Ice Beam, Blizzard, Air Slash, Hurricane, Roost, Agility
            },

            // --- 145: ZAPDOS ---
            {
                    {90, 90, 85, 125, 90, 100},
                    {4, 10},                  // Electric / Flying
                    {0, 3, 4, 12, 44, 45, 46, 47, 48, 49, 78, 80, 81, 86}
                    // Include: Protect, Sunny Day, Rain Dance, Tailwind, Thunderbolt, Thunder, Discharge, Volt Switch, Wild Charge, Thunder Wave, Air Slash, Hurricane, Roost, Agility
            },

            // --- 146: MOLTRES ---
            {
                    {90, 100, 90, 125, 85, 90},
                    {2, 10},                  // Fire / Flying
                    {0, 3, 4, 12, 29, 31, 32, 33, 34, 35, 78, 80, 81, 86}
                    // Include: Protect, Meteo, Tailwind, Ember, Flamethrower, Fire Blast, Overheat, Flare Blitz, Will-O-Wisp, Air Slash, Hurricane, Roost, Agility
            },

            // --- 147: DRATINI ---
            {
                    {41, 64, 45, 50, 50, 50},
                    {15, 0},                  // Dragon
                    {0, 3, 4, 15, 17, 18, 37, 38, 39, 44, 45, 49, 57, 58, 86, 100, 101, 102}
                    // Include: Protect, Setup meteo, Extreme Speed (15), Body Slam, Double-Edge, Waterfall, Surf, Hydro Pump, Thunderbolt, Thunder, Thunder Wave, Ice Beam, Blizzard, Agility, Dragon Claw, Dragon Pulse, Dragon Dance
            },

            // --- 148: DRAGONAIR ---
            {
                    {61, 84, 65, 70, 70, 70},
                    {15, 0},                  // Dragon
                    {0, 3, 4, 15, 17, 18, 37, 38, 39, 44, 45, 49, 57, 58, 86, 100, 101, 102}
            },

            // --- 149: DRAGONITE ---
            {
                    {91, 134, 95, 100, 105, 80},
                    {15, 10},                 // Dragon / Flying
                    {0, 3, 4, 12, 13, 15, 17, 18, 30, 31, 32, 37, 38, 39, 43, 44, 45, 49, 56, 57, 58, 64, 78, 80, 81, 86, 100, 101, 102, 104, 108}
                    // Aggiunge rispetto a Dragonair: Tailwind (12), Tackle (13), Pugni Elementali (30, 43, 56), Superpower (64), Air Slash (78), Hurricane (80), Roost (81), Crunch (104), Iron Head (108)
            },

            // --- 150: MEWTWO ---
            {
                    {106, 110, 90, 154, 90, 130},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 5, 6, 11, 17, 18, 31, 32, 33, 35, 44, 45, 49, 57, 58, 66, 67, 75, 76, 82, 83, 84, 85, 86, 87, 95, 96, 99, 105, 106, 107}
                    // Arsenale devastante: Schermi, Campo meteo, Trick Room, Lanciafiamme, Fuocobomba, Vampata, Fuoco fatuo, Fulmine, Tuono, Tuononda, Geloraggio, Bora, Flesfera, Granfisico, Geoforza, Terremoto, Confusione, Cozzata Zen, Psichico, Calmente, Agilità, Amnesia, Frana, Pietrataglio, Palla Ombra, Neropulsar, Congiura, Cannonflash.
            },

            // --- 151: MEW ---
            {
                    {100, 100, 100, 100, 100, 100},
                    {11, 0},                  // Psychic
                    {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 17, 18, 19, 23, 24, 25, 26, 27, 30, 31, 32, 33, 35, 36, 37, 38, 39, 40, 41, 43, 44, 45, 46, 47, 48, 49, 51, 52, 55, 56, 57, 58, 59, 63, 64, 65, 66, 67, 69, 70, 71, 72, 74, 75, 76, 78, 80, 81, 82, 83, 84, 85, 86, 87, 88, 90, 91, 95, 96, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113}
                    // Il DNA primordiale: impara praticamente qualunque mossa della nostra lista compatibile con le MT/Insegnamosse universali (escluse solo le mosse esclusive dedicate come Spora 53 o Doppioago 89).
            }
    };
}
