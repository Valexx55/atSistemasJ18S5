package edu.val.cle.atsistemas.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainCursos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Curso> listaCursos = new ArrayList<>();
		listaCursos.add(new Curso("JAVA 18", 1.5f, 22, 3));
		listaCursos.add(new Curso("ANGULAR", 35.5f, 65, 83));
		listaCursos.add(new Curso("SPRING", 120.5f, 36, 23));
		listaCursos.add(new Curso("KAFKA", 250.5f, 18, 33));
		listaCursos.add(new Curso("MAGNOLIA", 4.5f, 15, 54));
		
		
		//Obtener la cantidad de cursos con duración mayor a 5 horas
		System.out.println("La cantidad de cursos mayor a 5 horas es " +listaCursos.stream().filter(c-> c.getDuracion()>5).count());
		System.out.println("La cantidad de cursos menor a 2 horas es" + 
				listaCursos.stream()
							.filter(curso -> curso.getDuracion() < 2)
		 					.peek(curso -> System.out.println("" + curso.getTitulo()))
		 					.count());
	  //Listar el título de aquellos cursos con más de 50 videos
		System.out.println("Cursos con más de 50 videos");
	  listaCursos.stream().filter(t -> (t.getVideos()>50)).forEach(c -> System.out.println(c.getTitulo()));
	  System.out.println("Cursos con más de 50 videos version 2 Sergio");
	//Listar el título de aquellos cursos con más de 50 videos
		listaCursos.stream()
                .filter(curso -> curso.getVideos() > 50)
                .map(curso -> curso.getTitulo())//.map(Curso::getTitulo)
                .forEach(titulo-> System.out.println(titulo));
		//4 Mostrar el titulo de los 3 cursos con mayor duración
		
		System.out.println("Mostrar el titulo de los 3 cursos con mayor duración");
		listaCursos.stream()
		.sorted((c1, c2)-> (int)(c2.getDuracion()-c1.getDuracion()))//Comparator.comparing(Curso::getDuracion).reversed()
		.limit(3)
	    .forEach(curso->System.out.println(curso.getTitulo()));
	}

}
