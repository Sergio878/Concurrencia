package es.upm.dit.aled.concurrencia;

import java.awt.Toolkit;

public class Pitiditos extends Thread {
	
	public void run() {
		while(true) {
			try {
				sleep(500);
				Toolkit.getDefaultToolkit().beep();
			} catch(InterruptedException e) {
				return;
			}
		}
	}
	
}
