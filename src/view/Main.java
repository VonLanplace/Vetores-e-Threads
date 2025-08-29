package view;

import controller.ThreadVetor;

public class Main {
	public static void main(String[] args) {
		int[] vec = new int[1000];
		for (int i = 0; i < vec.length; i++) {
			vec[i] = (int) ((Math.random() * 100) + 1);
		}

		for (int i = 0; i < 2; i++) {
			ThreadVetor t = new ThreadVetor(i, vec);
			t.start();
		}
	}
}
