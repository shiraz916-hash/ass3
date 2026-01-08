//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_2;

public class Gamer extends Thread {
    private int goodFlipsCounter;
    private GamePlay game;
    
    public Gamer(String name, GamePlay game) {
        super(name);
        this.game = game;
        this.goodFlipsCounter = 0;
    }
    @Override
    public void run() {
        play();  
    }
    
    public void play() {
        try {
            while (!Thread.currentThread().isInterrupted() && game.getNumOfRounds() <= 10) {
                boolean result = game.flipCoin();
                
                if (result) {
                    goodFlipsCounter++;
                }
                
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
        }
    }
    
    public int getScore() {
        return goodFlipsCounter;
    }


	}


