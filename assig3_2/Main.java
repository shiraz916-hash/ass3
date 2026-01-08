//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_2;

public class Main {

	public static void main(String[] args)  throws InterruptedException {
		GamePlay game = new GamePlay();

        Gamer player1 = new Gamer("Player-1", game);
        Gamer player2 = new Gamer("Player-2", game);

        Judge judge = new Judge(player1, player2);

        player1.start();
        player2.start();
        judge.start();

        player1.join();
        player2.join();

        judge.interrupt();
        judge.join();

        int score1 = player1.getScore();
        int score2 = player2.getScore();

        System.out.println("\n=== results ===");
        System.out.println("Player-1 score: " + score1);
        System.out.println("Player-2 score: " + score2);

        if (score1 > score2) {
            System.out.println("player 1 wins");
        } else if (score2 > score1) {
            System.out.println("player 2 wins");
        } else {
            System.out.println("tie");
        }
	}
}


