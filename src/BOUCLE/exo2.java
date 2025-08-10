package BOUCLE;

public class exo2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("Veuillez saisir un entier n : ");
        int n = scanner.nextInt();        
        int somme = 0;       
        for (int i = 1; i <= n; i++) {
            somme = somme + i;
        }
        System.out.println("La somme des nombres de 1 à " + n + " est : " + somme);
        System.out.println();       
        scanner.close();

	}

}
