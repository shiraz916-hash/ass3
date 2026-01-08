//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_2;

public class Judge extends Thread {
    private Gamer player1;
    private Gamer player2;
    
    public Judge(Gamer player1, Gamer player2) {
        this.player1 = player1;
        this.player2 = player2;
    }
    
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
        }
    }
}
  
