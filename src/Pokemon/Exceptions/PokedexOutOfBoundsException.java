package Pokemon.Exceptions;

public class PokedexOutOfBoundsException extends RuntimeException {
    public PokedexOutOfBoundsException(int pokedexNumber) {
        super(pokedexNumber + " is not a valid pokedex number, only numbers 1 - 151  are allowed");
    }
}
