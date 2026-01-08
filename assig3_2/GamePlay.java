//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_2;

public class GamePlay {
	private boolean coin_available=true;
	private int rounds_counter;
	
	public synchronized void makeCoinAvail(boolean val) {
		coin_available = val;
		if (coin_available) {
			notify();
			}
	}
		
	
	public synchronized boolean flipCoin() throws InterruptedException {
		while (!coin_available) {
			System.out.println(Thread.currentThread().getName() + "is waiting for coin");
			wait();}
		
		System.out.println(Thread.currentThread().getName() + "is fleeping coin");
		coin_available = false;
		rounds_counter++;
		int result = (int)(Math.random() * 2);
		coin_available = true;
		notify();
		return result ==1;	
		}
		
	public synchronized int getNumOfRounds() {
		return rounds_counter;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
