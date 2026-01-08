//Shiraz turgeman and Tehila Dayan 208250662_212633507
package assig3_4;

public class q4 {
	static boolean tt1= false; 
	static boolean tt2= false; 
	static boolean tt3=false; 
	static boolean tt4=false; 
	static final Object lockObj= new Object(); 
	
	static class T1 implements Runnable{
		public void run() {
			while(true) {
				synchronized(lockObj) {
					if(!tt1) {
						for(int i=0; i<3;i++) {
							System.out.print("A");
						}
						tt1=true; 
						tt2=true; 
						lockObj.notifyAll();
					}else {
						try {
							lockObj.wait(); 
						}catch (InterruptedException e) {
							Thread.currentThread().interrupt(); 
						}
					}
				}
	          }
			}
	}
	static class T2 implements Runnable{
		public void run() {
			while(true) {
			synchronized(lockObj) {
				while(!tt2) {
					try {
						lockObj.wait(); 
					}catch (InterruptedException e ) {}
					
				}
				
				int temp= 1+ (int)(Math.random()*5); 
				for(int i=0; i<temp; i++) {
					System.out.print("B");
				}
				tt2=false; 
				tt3=true; 
				lockObj.notifyAll(); 
			}
			}
		}
	}
	static class T3 implements Runnable{
		public void run() {
			while(true) {
				synchronized (lockObj){
					while( !tt3) {
						try {
							lockObj.wait(); 
						}catch(InterruptedException e) {}
					}
					System.out.print("C");
					System.out.print("C");
					tt3=false; 
					tt4=true; 
					lockObj.notifyAll(); 
				}
			}
		}
	}
	static class T4 implements Runnable{
		public void run() {
			while(true) {
				synchronized(lockObj) {
					while(!tt4) {
						try {
							lockObj.wait(); 
						}catch(InterruptedException e) {}
					}
					int temp= 1+ (int)(Math.random()*5); 
					for(int i=0; i<temp; i++) {
						System.out.print("D");
					}
					tt4=false; 
					tt2=true; 
					lockObj.notifyAll(); 
				}
			}
		}
	}
	public static void main(String []args) {
		Thread t1= new Thread(new T1()); 
		Thread t2= new Thread(new T2()); 
		Thread t3= new Thread(new T3()); 
		Thread t4= new Thread(new T4()); 
		
		t1.start(); 
		t2.start(); 
		t3.start(); 
		t4.start(); 
	}
}

