package edu.val.cle.atsistemas.java8;

import java.util.Arrays;
import java.util.Iterator;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class EstadisticosArrayEnteros {
	
	public static void main(String[] args) {
		
//		int [] array_enteros = { 42, 1, 2, 3, 4, 5, 8, 19};
		int [] array_enteros = {};
		
		//TODO: vamos a sacar los datos estadísticos de máximo, mínimo y media de este array
		//de 2 formas
		 	//clásica
			//java 8-9 streams
//		System.out.println(clasicMax(array_enteros));
//		System.out.println(clasicMin(array_enteros));
//		System.out.println(clasicAvg(array_enteros));
		
		//1 obtener un array de stream
		IntStream intStream = Arrays.stream(array_enteros);
		intStream.forEach(n -> System.out.println(n)); //NO PUEDO ACCEDER A UN STREAM UNA VEZ CERRADO
		IntStream intStream2 = Arrays.stream(array_enteros);
		OptionalInt omax = intStream2.max();
		if (omax.isPresent())
		{
			System.out.println("el maximo es " + omax.getAsInt());
		} else {
			System.out.println("no hay un máximo");
		}
		
		
		
	}
	
	private static int clasicMax (int [] array_enteros)
	{
		int max = array_enteros[0];
		
			for (int i : array_enteros)
			{
				if (i>max) {
					max = i;
				}
			}
		
		return max;
	}

	private static int clasicMin (int [] array_enteros)
	{
		int min = array_enteros[0];
		
			for (int i : array_enteros)
			{
				if (i<min) {
					min = i;
				}
			}
		
		return min;
	}
	
	private static int clasicAvg (int [] array_enteros)
	{
		int media = 0;
		int total = 0;
		
			for (int i : array_enteros)
			{
				total = total + i;
			}
		
			media = total/array_enteros.length;
		return media;
	}

}
