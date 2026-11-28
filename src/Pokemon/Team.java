package Pokemon;

import Pokemon.Exceptions.InsufficientTeamMembersException;
import Pokemon.Utility.MyThread;

public class Team {
    private final int trainerID;
    private final Battler[] array = new Battler[6];
    private boolean isTrainerReady = false;
    private boolean isTrainerWaiting = false;
    private boolean isBattleRequestReady = false;
    private boolean isBattleWaiting = false;



//WAIT AND NOTIFY AND RESET
    public synchronized void doWait() throws InterruptedException{
        Thread user = Thread.currentThread();
        // System.out.println(user.getName());
        if(user.getClass().equals(MyThread.class)) {
            Class<? extends Runnable> runnableClass = ((MyThread) user).getTarget().getClass();
            if (runnableClass.equals(Battle.class)) {
                if (isTrainerReady) {
                    // System.out.println("PokemonPackage.Battle : PokemonPackage.Trainer "+ trainerID +" already ready");
                    isTrainerReady = false;
                    return;
                }
                // System.out.println("PokemonPackage.Battle : PokemonPackage.Trainer "+ trainerID +" is not yet ready");
                isBattleWaiting = true;
                this.wait();
                // System.out.println("PokemonPackage.Battle : PokemonPackage.Trainer "+ trainerID +" finally ready");
            } else if (runnableClass.equals(Trainer.class)) {
                if (isBattleRequestReady) {
                    // System.out.println("PokemonPackage.Trainer "+ ((PokemonPackage.Trainer) ((PokemonPackage.Utility.MyThread) user).getTarget()).getID() + " : PokemonPackage.Battle request already ready");
                    isBattleRequestReady = false;
                    return;
                }
                // System.out.println("PokemonPackage.Trainer "+ ((PokemonPackage.Trainer) ((PokemonPackage.Utility.MyThread) user).getTarget()).getID() + " : PokemonPackage.Battle request is not yet ready");
                isTrainerWaiting = true;
                this.wait();
                // System.out.println("PokemonPackage.Trainer "+ ((PokemonPackage.Trainer) ((PokemonPackage.Utility.MyThread) user).getTarget()).getID() + " : PokemonPackage.Battle request finally ready");
            } else {
                this.wait();
            }
        } else {
            this.wait();
        }
    }

    public synchronized void doNotify(){
        Thread user = Thread.currentThread();
        if(user.getClass().equals(MyThread.class)) {
            Class<? extends Runnable> runnableClass = ((MyThread) user).getTarget().getClass();
            if(runnableClass.equals(Battle.class)) {
                if (!isTrainerWaiting) {
                    // System.out.println("No PokemonPackage.Trainer waiting");
                    isBattleRequestReady = true;
                    return;
                }
                // System.out.println("PokemonPackage.Trainer waiting");
                this.notify();
                // System.out.println("PokemonPackage.Trainer notified");
            } else if(runnableClass.equals(PokemonArena.class)) {
                if (!isBattleWaiting){
                    // System.out.println("No PokemonPackage.Battle waiting");
                    isTrainerReady = true;
                    return;
                }
                // System.out.println("PokemonPackage.Battle waiting");
                this.notify();
                // System.out.println("PokemonPackage.Battle notified");
            } else {
                this.notify();
            }
        } else {
            this.notify();
        }
    }

    public synchronized void reset(){
        isBattleWaiting = isTrainerWaiting = isBattleRequestReady = isTrainerReady = false;
    }

// CONSTRUCTOR
    public Team(Battler[] array, int trainerID){
        try {
            System.arraycopy(array, 0, this.array, 0, 6);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new InsufficientTeamMembersException(array.length + " is not a sufficient number of Pokémon, you need 6 to form a team");
        }
        this.trainerID = trainerID;
    }

//GET IS TEAM K.O.
    public boolean isKO() {
        return array[0].isKO() & array[1].isKO() & array[2].isKO() & array[3].isKO() & array[4].isKO() & array[5].isKO();
    }

// GET AND SET ARRAY[i]
    public Battler get(int index) {
        return array[index];
    }

    public void set(int index, Battler newBattler){
        array[index] = newBattler;
    }

    public int find(Battler battler){
        for (int i = 0; i < 6; i++) {
            if(array[i].equals(battler)) return i;
        }
        return -1;
    }
}
