package edu.val.cle.atsistemas.java8;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainCollectors {
	
	public static void main(String[] args) {
		List<Alumno> list;
		list = Stream.generate(()-> new Alumno("ALEX", new Random().nextInt(10))).limit(10).toList();
		//System.out.println("Lista alumnos generada = " + list);
		
		Map<Boolean, List<Alumno>> mapa_aprobados_suspenso =
		list.stream().collect(Collectors.partitioningBy(alumno-> alumno.getNota_media()>=5));
		
		System.out.println(mapa_aprobados_suspenso);
		
		//TODO Alumnos agrupados por su nota <Integer, List<Alumno>>
		//TODO mapa de alunos agrupados por cantidad de esa nota <Integer, Integer> (peJ 1, hay 2 alumnos, con 5, hay 5 alumnos)
		//TODO mapa de alunos agrupados por cantidad de aprobados y suspensos <Boolean, Integer>
	}

}
