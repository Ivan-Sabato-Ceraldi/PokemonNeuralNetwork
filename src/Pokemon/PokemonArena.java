package Pokemon;

import Pokemon.Exceptions.IllegalBattleAction;
import Pokemon.Utility.Monitor;
import Pokemon.Utility.MyThread;
import Pokemon.Utility.RandomAlgorithm;

import java.util.function.Function;

public class PokemonArena implements Runnable{
    private final Trainer trainer0;
    private final Trainer trainer1;

    public PokemonArena(Trainer trainer0, Trainer trainer1) {
        this.trainer0 = trainer0;
        this.trainer1 = trainer1;
    }

    @Override
    public void run(){
        boolean error = false;
        Monitor monitor = new Monitor();
        Function<Battle, Integer> costantAlg = new Function<Battle, Integer>() {
            @Override
            public Integer apply(Battle battle) {
                return 1;
            }
        };
        RandomAlgorithm replaceAlg0 = new RandomAlgorithm(6);
        RandomAlgorithm replaceAlg1 = new RandomAlgorithm(6);
        trainer0.setAlgorithms(costantAlg, replaceAlg0);
        trainer1.setAlgorithms(costantAlg, replaceAlg1);
        Team team0 = trainer0.getTeam();
        Team team1 = trainer1.getTeam();
        Battle battle = new Battle(0, team0, team1, monitor);
        trainer0.join(battle);
        trainer1.join(battle);
        int alive0 = 6;
        int alive1 = 6;

        while (!battle.isEnded()) {
            System.out.println("--------------START LOOP-----------------------");
            MyThread threadTrainer0 = new MyThread(trainer0);
            MyThread threadTrainer1 = new MyThread(trainer1);
            MyThread threadBattle = new MyThread(battle, "BATTLE");
            threadTrainer0.start();
            threadTrainer1.start();
            threadBattle.start();
            try {
                threadTrainer0.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            battle.setMainChoiceTeam0(trainer0.getMainChoice());
            team0.doNotify();
            try {
                threadTrainer1.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            battle.setMainChoiceTeam1(trainer1.getMainChoice());
            team1.doNotify();
            try {
                monitor.doWait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }


            System.out.printf("PokemonPackage.Team 0 : [%b, %b, %b, %b, %b, %b]\n", team0.get(0).isKO(), team0.get(1).isKO(), team0.get(2).isKO(), team0.get(3).isKO(), team0.get(4).isKO(), team0.get(5).isKO());
            System.out.printf("PokemonPackage.Team 1 : [%b, %b, %b, %b, %b, %b]\n", team1.get(0).isKO(), team1.get(1).isKO(), team1.get(2).isKO(), team1.get(3).isKO(), team1.get(4).isKO(), team1.get(5).isKO());
            if(battle.isEnded()) return;
            do {
                MyThread replacementThreadTrainer0 = (battle.getRequests()[0] == 2) ? new MyThread(trainer0) : null;
                MyThread replacementThreadTrainer1 = (battle.getRequests()[1] == 2) ? new MyThread(trainer1) : null;
                if (replacementThreadTrainer0 != null) {
                    replacementThreadTrainer0.start();
                }
                if (replacementThreadTrainer1 != null) {
                    replacementThreadTrainer1.start();
                }
                if (battle.getRequests()[0] == 2) {
                    // System.out.println("REPLACEMENT IS NEEDED");
                    try {
                        replacementThreadTrainer0.join();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    // System.out.println("TRAINER 0 HAS FINISHED");
                    try {
                        battle.setReplacementChoiceTeam0(trainer0.getReplaceChoice());
                        error = false;
                    } catch (IllegalBattleAction e){
                        error = true;
                    }
                    // System.out.println("TEAM 0 REPLACEMENT CHOICE SET");
                    team0.doNotify();
                    // System.out.println("NOTIFIED ON TEAM 0");
                }
                if (battle.getRequests()[1] == 2) {
                    // System.out.println("REPLACEMENT IS NEEDED");
                    try {
                        replacementThreadTrainer1.join();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    // System.out.println("TRAINER 1 HAS FINISHED");
                    try {
                        battle.setReplacementChoiceTeam1(trainer1.getReplaceChoice());
                        error = false;
                    } catch (IllegalBattleAction e){
                        error = true;
                    }

                    // System.out.println("TEAM 1 REPLACEMENT CHOICE SET");
                    team1.doNotify();
                    // System.out.println("NOTIFIED ON TEAM 1");
                }
            } while (error);

            try {
                threadBattle.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            team0.reset();
            team1.reset();
            System.out.println("--------------END LOOP-----------------------");
        }
    }
}
