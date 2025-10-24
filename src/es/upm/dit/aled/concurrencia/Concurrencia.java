package es.upm.dit.aled.concurrencia;

public class Concurrencia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Reloj r= new Reloj();
		//r.start();//se crea un thread que ejecuta continuamente el método run
		r.run();
		Pitiditos p= new Pitiditos();
		p.run();
		//Solo se ejecutan a la vez tantos hilos como núcleos tenga
	}

}
