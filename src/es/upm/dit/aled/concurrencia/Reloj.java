package es.upm.dit.aled.concurrencia;

import java.time.LocalDateTime;

//Nuestra clase ha de extender la case Thread y
public class Reloj extends Thread {
	
	//Ha de implementar el método run()
	@Override
	public void run() { //de la clase Thread
		try {
			while(true) {
				sleep(1000);//le paso el numero de milisegundos que quiero que se espere a hacer algo
				System.out.println(LocalDateTime.now().toString());
			}
		} catch(InterruptedException e) {//se le interrumpe mientras duerme
			
		}
		
	}
}
