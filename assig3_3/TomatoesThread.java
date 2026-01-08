//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_3;

public class TomatoesThread extends Thread {
private SlicerMachine machine;
	
	public TomatoesThread(SlicerMachine machine) {
		this.machine = machine;
	}
	
	@Override
	public void run() {
		try {
			while (!machine.isDone()) {
				machine.addOneTomato();
				Thread.sleep(10);
			}
		} catch (InterruptedException e) {
		}
	}
}
