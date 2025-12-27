package project;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class CalculoDataHora {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc  = new Scanner(System.in);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyy"); // criando formatação customizada
		 
		LocalDate dta = LocalDate.now(); // instanciando um valor a meu localDate
		
		
		
		
		/*
		 * fazendo opeções com base na data instanciada
		 */
		
		System.out.println(dta.minusDays(7).format(formatter)); // data - 7 dias 
		System.out.println(dta.plusDays(7).format(formatter));  // data + 7 dias
		System.out.println(dta.plusYears(7).format(formatter)); // data + 7 anos
		System.out.println(dta.minusYears(7).format(formatter)); // data - 7 anos
		

		
	
		
		sc.close();

	}

}
