package Pokemon.Exceptions;

import Pokemon.Move;
import Pokemon.Pokemon;

public class NoPPLeftException extends RuntimeException {
  private int trainerID;
  private int user;

  public NoPPLeftException(int movedexNumber) {
    super("the move '" + Move.getMoveName(movedexNumber) + "' has no more PP left");
  }
  public NoPPLeftException(int pokedexNumber, int moveSetIndex) {
    user = pokedexNumber;
    super("the" + moveSetIndex + "° move of " + Pokemon.getPokemonName(pokedexNumber) + "' has no more PP left");
  }
  public NoPPLeftException(int ID, int pokedexNumber, int moveSetIndex) {
    trainerID = ID;
    user = pokedexNumber;
    super("PokemonPackage.Trainer '" + ID + "' cannot use the" + moveSetIndex + "° move with " + Pokemon.getPokemonName(pokedexNumber) + "' since it has no more PP left");
  }
}
