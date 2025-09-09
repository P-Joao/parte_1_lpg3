package br.com.ifsp.refl;

import br.com.ifsp.Filme;
import br.com.ifsp.FilmeDTO;
import br.com.ifsp.Serie;
import br.com.ifsp.refl.Transformator;
import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Assertions;
import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Test;




public class TransformatorTest {
	Filme filme = new Filme(1, "Childs Play", 120, 1988, "Terror" , 18);
	Serie serie = new Serie(1, "Breaking Bad", 5, "Drama");
	
	@Test
	public void shouldTransform() throws ClassNotFoundException, InvocationTargetException,
	NoSuchMethodException, InstantiationException, IllegalAccessException {
		Transformator transformator = new Transformator();
		FilmeDTO filmeDTO = transformator.transform(filme);
		
		Assertions.assertInstanceOf(FilmeDTO.class, filmeDTO);
		Assertions.assertEquals(filme.getTitulo(), filmeDTO.getTitulo());
		Assertions.assertEquals(filme.getDuracao(), filmeDTO.getDuracao());
		Assertions.assertEquals(filme.getAno(), filmeDTO.getAno());
		Assertions.assertEquals(filme.getGeneros(), filmeDTO.getGeneros());
		Assertions.assertEquals(filme.getIdade(), filmeDTO.getIdade());
	}
	
	@Test
	public void shouldThrowWhenDtoMissing() {
	Assertions.assertThrows(ClassNotFoundException.class, () -> {
	Transformator transformator = new Transformator();
	transformator.transform(serie);
	});
	}
}
