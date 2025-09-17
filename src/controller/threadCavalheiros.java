package controller;

import java.util.concurrent.Semaphore;

public class threadCavalheiros extends Thread{
	private int distanciaTotal = 2000;
	private int idCavalheiro;
	private Semaphore semaforo;
	private static int tocha = 0;
	private static int pedra = 0;
	private int portas[] = {0,0,0,0};
	private static int portaCerta = (int) (Math.random()*4)+1;
	
	public threadCavalheiros(int idCavalheiro, Semaphore semaforo) {
		this.idCavalheiro = idCavalheiro;
		this.semaforo = semaforo;
	}
	
	@Override
	public void run() {
		caminhar();
		try {
			semaforo.acquire();
			portas();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			semaforo.release();
		}
	}
	private void caminhar(){
		int distanciaAtual = 0;
		int distanciaAndada = 0;
		try {
			while (distanciaAtual < distanciaTotal) {
				if(distanciaAtual >= 500 && tocha == 0) {
					tocha = idCavalheiro;
					System.out.println("#"+idCavalheiro+" pegou a tocha");
				}else if(distanciaAtual >= 1500 && pedra == 0 && tocha!=idCavalheiro) {
					pedra = idCavalheiro;
					System.out.println("#"+idCavalheiro+" pegou a pedra");
				}
				if(idCavalheiro == tocha || idCavalheiro == pedra) {
					distanciaAndada = (int) ((Math.random()*3)+2)+2;
				}else {
					distanciaAndada = (int) (Math.random()*3)+2;
				}
				sleep(50);
				System.out.println("#"+idCavalheiro+" andou "+distanciaAndada+"m. E andou um total de "+distanciaAtual);
				distanciaAtual += distanciaAndada;
			}
			System.out.println("#"+idCavalheiro+" chegou às portas.");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	private void portas() {
		boolean nEntrou = true;
		int portaEscolhida = 0;
		while(nEntrou) {
			portaEscolhida = (int) (Math.random()*4)+1;
			if(portas[portaEscolhida-1] == 0) {
				portas[portaEscolhida-1] = idCavalheiro;
				System.out.println("Cavalheiro #"+idCavalheiro+" entrou na porta "+portaEscolhida);
				nEntrou = false;
			}
		}
		if(portaEscolhida == portaCerta) {
			System.out.println("Cavalheiro #"+idCavalheiro+" conseguiu escapar do corredor.");
		}else{
			System.out.println("Cavalheiro #"+idCavalheiro+" foi atacado por monstros");
		}
	}


}
