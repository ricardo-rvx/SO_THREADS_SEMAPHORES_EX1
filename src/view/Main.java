package view;

import java.util.concurrent.Semaphore;

import controller.threadCavalheiros;

public class Main {

	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(1);
		for (int i = 1; i < 5; i++) {
			Thread t = new threadCavalheiros(i, semaphore);
			t.start();
		}
	}

}
