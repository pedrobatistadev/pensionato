package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Aluguel;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many rooms will be rented? ");
		int n = sc.nextInt();
		System.out.println(" ");
		Aluguel[] quartos = new Aluguel[10];
		
		for (int i = 0; i < n; i++) {
			System.out.println("Rent #" + (i+1));
			System.out.print("Name: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Email: ");
			String email = sc.next();
			System.out.print("Room: ");
			int quarto = sc.nextInt();
			quartos[quarto] = new Aluguel(nome,email,quarto);
			System.out.println("");
					
		}
		
		System.out.println("Busy rooms");
		for (int i = 0; i < 10; i++) {
			if (quartos[i] != null) {
				System.out.printf("%d: %s, %s %n", quartos[i].getQuarto(), quartos[i].getNome(), quartos[i].getEmail());
			}
		}
		
		sc.close();
	}

}
