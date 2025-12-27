package project;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class AplicandoConceitos {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
			
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			
			
			LocalDateTime dta = LocalDateTime.now(ZoneId.of("Asia/Amman"));
			


			System.out.println(dta.format(formatter)); 
			
			LocalDateTime br = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
			
			
			System.out.println(br.format(formatter));
		
		sc.close();
		
		
	}
	
}
