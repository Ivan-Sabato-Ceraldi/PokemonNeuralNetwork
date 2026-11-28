package Pokemon.Exceptions;

public class BattleNotFoundException extends RuntimeException {
    public BattleNotFoundException(int ID) {
        super("PokemonPackage.Trainer '" + ID + "' cannot run if it hasn't joined a battle");
    }
}
