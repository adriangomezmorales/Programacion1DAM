package utiles;

public class Utiles {
	private static Integer totalDivisores(Integer num) {
		Integer dividir = num;
		Integer divisores = 0;
		while (dividir != 1) {
			if (num % dividir == 0) {
				divisores += 1;
			}
			dividir--;
		}
		return divisores;
	}
}
