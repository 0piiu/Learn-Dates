package project;
  

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Locale;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class ConversaoInstanciacao {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // instanciaçao do DateTimeFormatter, seguindo com padrao dd/MM/yyyy
		DateTimeFormatter formatterHour = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");	// instanciaçao do DateTimeFormatter, seguindo com padrao dd/MM/yyyy HH:mm:ss
		DateTimeFormatter formatterZone = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault()); /*
		a instanciação feita dessa forma, faz com que eu 
		possa usar o a formatação customizada para DateTime do OBJ Instant
		vale apena ressaltar que, o ZoneId, pega o LocalZone, e o SystemDefault pega o horario do sistema
		onde o programa roda*/
		
		
			System.out.println();
			
			
			LocalDate  d01 = LocalDate.now(); 
			System.out.println("Data local " + d01); // Sem fuso horario

			System.out.println();
			
			LocalDateTime d02 = LocalDateTime.now();
			System.out.println("Data hora Local " + d02);  // sem fuso horario
		
			System.out.println();
			
			Instant d03 = Instant.parse("2025-11-16T01:30:26Z");
			System.out.println("Data hora global " + d03); // com fuso horario
			
			
			System.out.println();
		
			String d01Formatter = d01.format(formatter); // pego a data ñ formatada, e formato, usando meu obj formatter
			System.out.println(d01Formatter);
			
			System.out.println();
			
	
			String d02Formatter = d02.format(formatterHour); // pego a data-hora ñ formatada, e formato, usando meu obj formatterHour
			System.out.println(d02Formatter);
			
			System.out.println();
			
		  
			System.out.println(formatterZone.format(d03)); // como o OBJ instant ñ tem o metodo format, formatamos atraves do formatterZone, como feito.
			
		
		sc.close();
	}

}
