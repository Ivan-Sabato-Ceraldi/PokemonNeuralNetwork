package Pokemon.Exceptions;

public class IllegalBattleAction extends RuntimeException {
    String action;
    public IllegalBattleAction(int ID, String action) {
        this.action = action;
        super("PokemonPackage.Trainer '" + ID + "' cannot" + action);
    }
    public IllegalBattleAction(String action){
        this.action = action;
        super(action);
    }

}
