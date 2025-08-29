package controller;

public class ThreadVetor extends Thread {
	int opc;
	int[] vec;
	Double time;

	public ThreadVetor(int opc, int[] vec) {
		this.vec = vec;
		this.opc = opc % 2;
	}

	@Override
	public void run() {
		if (opc == 0) {
			goPar();
		} else {
			goImpar();
		}
	}

	private void goPar() {
		long start = System.nanoTime();
		for (int i = 0; i < vec.length; i++)
			;
		long end = System.nanoTime();
		time = (start - end) / Math.pow(10, 9);
		print();
	}

	private void goImpar() {
		long start = System.nanoTime();
		for (@SuppressWarnings("unused")
		int i : vec)
			;
		long end = System.nanoTime();
		time = (start - end) / Math.pow(10, 9);
		print();
	}

	private void print() {
		StringBuffer text = new StringBuffer();
		text.append("\n");
		if (opc == 0) {
			text.append("Caso Par = ");
		} else {
			text.append("Caso Impar = ");
		}
		text.append(time);
		text.append("s.");
		System.out.print(text);
	}
}
