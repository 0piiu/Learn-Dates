package exercicios;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class UsoConversao {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); // formatando, a data para um padrao
		// DateTimeFormatter formatterInstant = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); // fazendo formato para INSTANT 
	

		Instant moment = Instant.now(); // atribuindo valor do metodo LocalDate 
		
		
		LocalDate r1 = LocalDate.ofInstant(moment, ZoneId.systemDefault()); 
		LocalDate r2 = LocalDate.ofInstant(moment, ZoneId.of("Asia/Tokyo")); 
		
		System.out.println(r1); 
		System.out.println(r2);
		
		
		r2  = r1;
		
		System.out.println(r2.getDayOfMonth());
		System.out.println(r2.getMonthValue());
		
		
		sc.close();
	
}
	
}