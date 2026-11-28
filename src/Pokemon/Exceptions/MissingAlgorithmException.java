package Pokemon.Exceptions;

public class MissingAlgorithmException extends RuntimeException {
    public MissingAlgorithmException(int ID) {
        super("PokemonPackage.Trainer '" + ID + "' cannot run if it hasn't got an algorithm");
    }
}
