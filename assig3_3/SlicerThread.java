//Shiraz turgeman and Tehila Dayan 208250662_212633507

package assig3_3;

public class SlicerThread extends Thread {
private SlicerMachine machine;
	
	public SlicerThread(SlicerMachine machine) {
		this.machine = machine;
	}
	
	@Override
	public void run() {
		try {
			while (!machine.isDone()) {
				machine.sliceVegetables();
			}
		} catch (InterruptedException e) {
		}
	}
}
