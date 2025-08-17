package controller;

public class OpController {
	public OpController() {
		super();
	}
	public int fatDuplo(int n) {
		if(n<=1) {
			return 1;
		}else {
			return n * fatDuplo(n-2);
		}
	}
}
