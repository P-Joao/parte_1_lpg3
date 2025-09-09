package br.com.ifsp.refl;
import br.com.ifsp.Filme;


public class ObjectToJsonTester {
	
	public static void main(String[] x) {
		Filme filme = new Filme(1, "Nightmare on Elm Street", 120, 1981, "Terror", 18);
		ObjectToJson objectToJson = new ObjectToJson();
		System.out.println(objectToJson.transform(filme));
	}
	
}
